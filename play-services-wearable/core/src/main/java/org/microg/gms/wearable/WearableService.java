/*
 * Copyright (C) 2013-2017 microG Project Team
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.microg.gms.wearable;

import android.Manifest;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.ServiceInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.RemoteException;
import android.util.Log;

import androidx.annotation.RequiresPermission;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.common.internal.ConnectionInfo;
import com.google.android.gms.common.internal.GetServiceRequest;
import com.google.android.gms.common.internal.IGmsCallbacks;
import com.google.android.gms.wearable.internal.NodeParcelable;

import org.microg.gms.BaseService;
import org.microg.gms.common.GmsService;
import org.microg.gms.common.PackageUtils;
import org.microg.gms.wearable.diag.WearDiagnostics;
import org.microg.gms.wearable.diag.WearableServiceInitStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

public class WearableService extends BaseService {

    private static volatile WearableImpl activeWearable;

    private WearableImpl wearable;

    public static final Feature[] FEATURES = new Feature[]{
            new Feature("app_client", 4L),
            new Feature("carrier_auth", 1L),
            new Feature("wear3_oem_companion", 1L),
            new Feature("wear_await_data_sync_complete", 1L),
            new Feature("wear_backup_restore", 8L),
            new Feature("wear_consent", 2L),
            new Feature("wear_consent_recordoptin", 1L),
            new Feature("wear_consent_recordoptin_swaadl", 1L),
            new Feature("wear_consent_supervised", 2L),
            new Feature("wear_get_phone_switching_feature_status", 1L),
            new Feature("wear_fast_pair_account_key_sync", 1L),
            new Feature("wear_fast_pair_get_account_keys", 1L),
            new Feature("wear_fast_pair_get_account_key_by_account", 1L),
            new Feature("wear_flush_batched_data", 1L),
            new Feature("wear_get_related_configs", 1L),
            new Feature("wear_get_node_id", 1L),
            new Feature("wear_logging_service", 2L),
            new Feature("wear_retry_connection", 1L),
            new Feature("wear_set_cloud_sync_setting_by_node", 1L),
            new Feature("wear_first_party_consents", 2L),
            new Feature("wear_update_config", 1L),
            new Feature("wear_update_connection_retry_strategy", 1L),
            new Feature("wear_update_delay_config", 1L),
            new Feature("wearable_services", 1L),
            new Feature("wear_cancel_migration", 1L),
            new Feature("wear_customizable_screens", 2L),
            new Feature("wear_wifi_immediate_connect", 1L),
            new Feature("wear_get_node_active_network_metered", 1L),
            new Feature("wear_consents_per_watch", 3L),
            new Feature("wear_material3_experience", 1L),
            new Feature("wear_offload_connection", 1L),
            new Feature("wear_get_local_capabilities", 1L),
            new Feature("wear_notify_channel_flushed", 1L)
    };

    private static final long INIT_TIMEOUT_SECONDS = 10;

    private final CountDownLatch ready = new CountDownLatch(1);
    private HandlerThread initThread;
    private Handler initHandler;

    private static final String CHANNEL_ID = "wearable_service";
    private static final int FOREGROUND_NOTIFICATION_ID = 9426;

    public WearableService() {
        super("GmsWearSvc", GmsService.WEAR);
    }

    /**
     * Starts {@link WearableService} if needed and waits for {@link WearableImpl} init (e.g. diagnostics export).
     */
    public static WearableImpl ensureInitialized(Context context, long timeoutMs) {
        WearDiagnostics.ensureInitialized(context);
        Context app = context.getApplicationContext();
        WearableImpl existing = activeWearable;
        if (existing != null) return existing;

        Intent intent = new Intent(app, WearableService.class);
        intent.setComponent(new ComponentName(app, WearableService.class));
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                ContextCompat.startForegroundService(app, intent);
            } else {
                app.startService(intent);
            }
            WearableServiceInitStatus.noteWarmupStep("startForegroundService_ok");
        } catch (Exception e) {
            WearableServiceInitStatus.setLastError("startService: " + e.getMessage());
        }

        final CountDownLatch bound = new CountDownLatch(1);
        ServiceConnection connection = new ServiceConnection() {
            @Override
            public void onServiceConnected(ComponentName name, IBinder service) {
                WearableServiceInitStatus.noteWarmupStep("bind_connected");
                bound.countDown();
            }

            @Override
            public void onServiceDisconnected(ComponentName name) {
            }
        };
        try {
            boolean boundOk = app.bindService(intent, connection, Context.BIND_AUTO_CREATE);
            WearableServiceInitStatus.noteWarmupStep("bindService=" + boundOk);
            if (boundOk) {
                try {
                    bound.await(Math.min(3000, Math.max(500, timeoutMs / 4)),
                            TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                try {
                    app.unbindService(connection);
                } catch (Exception ignored) {
                }
            }
        } catch (Exception e) {
            WearableServiceInitStatus.setLastError("bindService: " + e.getMessage());
        }

        long deadline = System.currentTimeMillis() + Math.max(500, timeoutMs);
        while (System.currentTimeMillis() < deadline) {
            existing = activeWearable;
            if (existing != null) return existing;
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        if (activeWearable == null) {
            WearableServiceInitStatus.setLastError("timeout_ms=" + timeoutMs + " status="
                    + WearableServiceInitStatus.describe());
        }
        return activeWearable;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        WearDiagnostics.info("wear_service_onStartCommand");
        return START_STICKY;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        WearableServiceInitStatus.ensureInitialized(this);
        WearableServiceInitStatus.onServiceCreateBegin();
        WearDiagnostics.ensureInitialized(this);
        createNotificationChannel();
        startWearableForeground();
        initThread = new HandlerThread("WearableServiceInit");
        initThread.start();
        initHandler = new Handler(initThread.getLooper());
        initHandler.post(() -> {
            try {
                Context ctx = getApplicationContext();
                wearable = new WearableImpl(ctx,
                        new NodeDatabaseHelper(ctx),
                        new ConfigurationDatabaseHelper(ctx));
                activeWearable = wearable;
                WearableServiceInitStatus.onServiceInitSuccess();
            } catch (Throwable t) {
                Log.e("GmsWearSvc", "Wearable service init failed", t);
                WearableServiceInitStatus.onServiceInitFailure(t);
            } finally {
                ready.countDown();
            }
        });
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Wearable Connection",
                    NotificationManager.IMPORTANCE_LOW
            );
            channel.setShowBadge(false);
            NotificationManager nm = getSystemService(NotificationManager.class);
            nm.createNotificationChannel(channel);
        }
    }

    private void startWearableForeground() {
        Notification notification = new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("microG Wearable")
                .setContentText("Watch connection active")
                .setSmallIcon(android.R.drawable.stat_sys_data_bluetooth)
                .setOngoing(true)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setCategory(NotificationCompat.CATEGORY_SERVICE)
                .build();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(FOREGROUND_NOTIFICATION_ID, notification,
                    ServiceInfo.FOREGROUND_SERVICE_TYPE_CONNECTED_DEVICE);
        } else {
            startForeground(FOREGROUND_NOTIFICATION_ID, notification);
        }
        WearDiagnostics.info("wear_service_foreground_started");
    }

    @RequiresPermission(Manifest.permission.BLUETOOTH_SCAN)
    @Override
    public void onDestroy() {
        super.onDestroy();
        initHandler.post(() -> {
            WearableImpl impl = wearable;
            if (impl != null) impl.stop();
            if (activeWearable == impl) activeWearable = null;
            initThread.quitSafely();
        });
    }

    public static List<String> getConnectedNodeNames() {
        WearableImpl impl = activeWearable;
        if (impl == null) return Collections.emptyList();
        List<String> names = new ArrayList<>();
        for (NodeParcelable node : impl.getConnectedNodesParcelableList()) {
            names.add(node.getDisplayName());
        }
        return names;
    }

    public static WearableImpl getActiveWearableOrNull() {
        return activeWearable;
    }

    @Override
    public void handleServiceRequest(IGmsCallbacks callback, GetServiceRequest request, GmsService service) throws RemoteException {
        PackageUtils.getAndCheckCallingPackage(this, request.packageName);

        boolean done;
        try {
            done = ready.await(INIT_TIMEOUT_SECONDS, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            callback.onPostInitComplete(CommonStatusCodes.INTERNAL_ERROR, null, null);
            return;
        }
        WearableImpl impl = wearable;
        if (!done || impl == null) {
            callback.onPostInitComplete(CommonStatusCodes.INTERNAL_ERROR, null, null);
            return;
        }

        ConnectionInfo connectionInfo = new ConnectionInfo();
        connectionInfo.features = FEATURES;
        callback.onPostInitCompleteWithConnectionInfo(CommonStatusCodes.SUCCESS,
                new WearableServiceImpl(this, impl, request.packageName), connectionInfo);
    }
}
