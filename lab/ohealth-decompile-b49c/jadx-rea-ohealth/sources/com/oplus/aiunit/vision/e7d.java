package com.oplus.aiunit.vision;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;
import com.heytap.health.base.R$mipmap;
import com.heytap.health.device.ota.OTAUpdateActivity;
import com.heytap.health.device.ota.bean.OTAVersion;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.protocol.dm.DMProto$ConnectDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0007¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u0003¨\u0006\u000e"}, d2 = {"Lcom/oplus/aiunit/vision/e7d;", "", "<init>", "()V", "Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;", "deviceInfo", "Lcom/heytap/health/device/ota/bean/OTAVersion;", "otaVersion", "", "d", "(Lcom/heytap/health/protocol/dm/DMProto$ConnectDeviceInfo;Lcom/heytap/health/device/ota/bean/OTAVersion;)V", "e", "b", "c", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class e7d {

    @NotNull
    public static final e7d a = new e7d();

    @JvmStatic
    public static final void b() {
        Object systemService = jf8.a().getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        notificationManager.cancel(101816);
        notificationManager.cancel(101815);
    }

    @JvmStatic
    public static final void d(@NotNull DMProto$ConnectDeviceInfo deviceInfo, @NotNull OTAVersion otaVersion) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(otaVersion, "otaVersion");
        f2b.o("OTANotificationHelper", "pushDownloadNotification()");
        a.c();
        Context contextA = jf8.a();
        Intent intent = new Intent(contextA, (Class<?>) OTAUpdateActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        Bundle bundle = new Bundle();
        bundle.putBoolean("force_update", otaVersion.forceUpdate);
        bundle.putBoolean("auto_start", true);
        bundle.putString("settingsDeviceMac", deviceInfo.getDeviceBtMac());
        bundle.putString("settingsDeviceBleMac", deviceInfo.getDeviceBleMac());
        bundle.putString("settingsDeviceMacType", deviceInfo.getDeviceModel());
        intent.putExtra("settingsDeviceMacBundle", bundle);
        String string = contextA.getString(com.heytap.health.device.ota.R$string.device_ota_auto_download_success);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        PendingIntent activity = PendingIntent.getActivity(contextA, 0, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(contextA, "com.heytap.health.device.ota.update");
        builder.setSmallIcon(R$mipmap.lib_base_ic_launcher).setContentTitle(string).setContentText(contextA.getString(com.heytap.health.device.ota.R$string.device_ota_go_more)).setAutoCancel(true).setContentIntent(activity);
        Object systemService = contextA.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(101815, builder.build());
    }

    @JvmStatic
    public static final void e(@NotNull DMProto$ConnectDeviceInfo deviceInfo, @NotNull OTAVersion otaVersion) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(otaVersion, "otaVersion");
        f2b.o("OTANotificationHelper", "pushNewVersionNotification()");
        a.c();
        Context contextA = jf8.a();
        Intent intent = new Intent(contextA, (Class<?>) OTAUpdateActivity.class);
        intent.addFlags(268435456);
        intent.addFlags(67108864);
        Bundle bundle = new Bundle();
        bundle.putBoolean("force_update", otaVersion.forceUpdate);
        bundle.putBoolean("auto_start", true);
        bundle.putString("settingsDeviceMac", deviceInfo.getDeviceBtMac());
        bundle.putString("settingsDeviceBleMac", deviceInfo.getDeviceBleMac());
        bundle.putString("settingsDeviceMacType", deviceInfo.getDeviceModel());
        intent.putExtra("settingsDeviceMacBundle", bundle);
        String string = contextA.getString(com.heytap.health.device.ota.R$string.device_ota_newer);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (((Boolean) ur5.e(deviceInfo.getDeviceModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.d7d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(e7d.f((DeviceModel) obj));
            }
        })).booleanValue()) {
            string = contextA.getString(com.heytap.health.device.ota.R$string.device_ota_newer_watch);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        PendingIntent activity = PendingIntent.getActivity(contextA, 0, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        NotificationCompat.Builder builder = new NotificationCompat.Builder(contextA, "com.heytap.health.device.ota.update");
        builder.setSmallIcon(R$mipmap.lib_base_ic_launcher).setContentTitle(string).setContentText(contextA.getString(com.heytap.health.device.ota.R$string.device_ota_go_more)).setAutoCancel(true).setContentIntent(activity);
        Object systemService = contextA.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(101816, builder.build());
    }

    public static final boolean f(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.P7();
    }

    public final void c() {
        Object systemService = jf8.a().getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        if (notificationManager.getNotificationChannel("com.heytap.health.device.ota.update") != null) {
            return;
        }
        String string = jf8.a().getString(com.heytap.health.device.ota.R$string.device_ota_notification_channel_name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        NotificationChannel notificationChannel = new NotificationChannel("com.heytap.health.device.ota.update", string, 4);
        notificationChannel.setLockscreenVisibility(1);
        notificationManager.createNotificationChannel(notificationChannel);
    }
}
