package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.clockwork.companion.partnerapi.AppNotificationConfig;
import com.google.android.clockwork.companion.partnerapi.BatchSetAppNotificationConfigsCallback;
import com.google.android.clockwork.companion.partnerapi.DeviceRemovalCallback;
import com.google.android.clockwork.companion.partnerapi.PartnerApi;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes5.dex */
public class u9e {
    @WorkerThread
    public static void a(@NonNull Context context, @NonNull List<AppNotificationConfig> list, @NonNull BatchSetAppNotificationConfigsCallback batchSetAppNotificationConfigsCallback) {
        y6b.a("PartnerApiHelper", "[getAppNotificationConfigs]");
        b();
        PartnerApi partnerApiH = com.google.android.clockwork.companion.partnerapi.a.g().h(context);
        if (partnerApiH != null) {
            try {
                partnerApiH.batchSetAppNotificationConfigs(list, batchSetAppNotificationConfigsCallback);
            } catch (RemoteException e) {
                y6b.b("PartnerApiHelper", "[removeDeviceByNodeId] RemoteException:" + e.getMessage());
            }
        }
    }

    public static void b() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalThreadStateException("not allow run in UI thread");
        }
    }

    @WorkerThread
    public static List<AppNotificationConfig> c(@NonNull Context context) {
        y6b.a("PartnerApiHelper", "[getAppNotificationConfigs]");
        b();
        PartnerApi partnerApiH = com.google.android.clockwork.companion.partnerapi.a.g().h(context);
        if (partnerApiH != null) {
            try {
                return partnerApiH.getAppNotificationConfigs();
            } catch (RemoteException e) {
                y6b.b("PartnerApiHelper", "[removeDeviceByNodeId] RemoteException:" + e.getMessage());
            }
        }
        return new ArrayList();
    }

    @WorkerThread
    public static boolean d(@NonNull Context context, String str) {
        y6b.a("PartnerApiHelper", "[reconnectByNodeId]");
        b();
        PartnerApi partnerApiH = com.google.android.clockwork.companion.partnerapi.a.g().h(context);
        if (partnerApiH == null) {
            return false;
        }
        try {
            return partnerApiH.reconnectByNodeId(str);
        } catch (RemoteException e) {
            y6b.b("PartnerApiHelper", "[reconnectByNodeId] RemoteException:" + e.getMessage());
            return false;
        }
    }

    @WorkerThread
    public static boolean e(@NonNull Context context, String str, @NonNull DeviceRemovalCallback deviceRemovalCallback) {
        y6b.a("PartnerApiHelper", "[removeDeviceByNodeId]");
        b();
        PartnerApi partnerApiH = com.google.android.clockwork.companion.partnerapi.a.g().h(context);
        if (partnerApiH == null) {
            return false;
        }
        try {
            return partnerApiH.removeDeviceByNodeId(str, deviceRemovalCallback);
        } catch (RemoteException e) {
            y6b.b("PartnerApiHelper", "[removeDeviceByNodeId] RemoteException:" + e.getMessage());
            return false;
        }
    }

    @WorkerThread
    public static int f(@NonNull Context context, @NonNull AppNotificationConfig appNotificationConfig) {
        y6b.a("PartnerApiHelper", "[setAppNotificationConfig]");
        b();
        PartnerApi partnerApiH = com.google.android.clockwork.companion.partnerapi.a.g().h(context);
        if (partnerApiH == null) {
            return -1;
        }
        try {
            return partnerApiH.setAppNotificationConfig(appNotificationConfig);
        } catch (RemoteException e) {
            y6b.b("PartnerApiHelper", "[removeDeviceByNodeId] RemoteException:" + e.getMessage());
            return -1;
        }
    }
}
