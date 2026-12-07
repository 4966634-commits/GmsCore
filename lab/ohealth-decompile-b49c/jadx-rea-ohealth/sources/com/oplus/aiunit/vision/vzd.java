package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.device.entity.DeviceParam;
import com.heytap.health.devicelog.DeviceFeedBackActivity;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watch.notification.NotificationListenerUtil;
import com.heytap.health.watch.notification.PermissionAgreeStatus;
import com.heytap.health.watchpair.parentalcontrol.ParentalControlActivity;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0015J\u001d\u0010\u0019\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0015J\u001d\u0010\u001b\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u0015J\u001d\u0010\u001c\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0015J\u001d\u0010\u001d\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0015J\u001d\u0010\u001e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u0015J\u001d\u0010\u001f\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010\u0015J\u001d\u0010 \u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b \u0010\u0015J\u001d\u0010\"\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\u0015J\r\u0010#\u001a\u00020\b¢\u0006\u0004\b#\u0010\u0003J\u0015\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010(\u001a\u00020\b2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b(\u0010'J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010\u0003J\u001d\u0010*\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b*\u0010\u0015J\u0015\u0010+\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020\b¢\u0006\u0004\b-\u0010\u0003J%\u00100\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.¢\u0006\u0004\b0\u00101J-\u00104\u001a\u00020\b2\u0006\u0010%\u001a\u0002022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.2\u0006\u00103\u001a\u00020\u0006¢\u0006\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/oplus/aiunit/vision/vzd;", "", "<init>", "()V", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "deviceInfo", "", "pageType", "", "B", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;I)V", "Lcom/heytap/health/device/entity/DeviceParam;", "I", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Lcom/heytap/health/device/entity/DeviceParam;", "Landroid/content/Context;", "context", "H", "(Landroid/content/Context;)V", "e", "v", "D", "(Landroid/content/Context;Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", CmcdData.STREAM_TYPE_LIVE, "o", "n", "g", "x", "f", TtmlNode.TAG_P, "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "k", "j", "userDeviceInfo", CmcdData.STREAMING_FORMAT_HLS, "y", "Landroid/app/Activity;", "activity", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/app/Activity;)V", "C", "w", ExifInterface.LONGITUDE_EAST, CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "r", "Landroid/os/Bundle;", "bundle", "t", "(Landroid/content/Context;Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentActivity;", "requestCode", "q", "(Landroidx/fragment/app/FragmentActivity;Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;Landroid/os/Bundle;I)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class vzd {

    @NotNull
    public static final vzd a = new vzd();

    public static final boolean F(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.F7();
    }

    public static final boolean G(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.j8() || applyMode.I7() || applyMode.S5() || applyMode.D8(es5.BaseDevice.a.b.c);
    }

    public static final boolean i(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.S5();
    }

    public static final boolean u(DeviceModel applyMode) {
        Intrinsics.checkNotNullParameter(applyMode, "$this$applyMode");
        return applyMode.F7();
    }

    public final void A(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        B(deviceInfo, 8);
    }

    public final void B(UserDeviceInfo deviceInfo, int pageType) {
        u1.c().a("/settings/sporthealth/SHSettingMainActivity").withParcelable("setting_device_params", I(deviceInfo)).withString("settingsDeviceMac", deviceInfo.getMac()).withInt("SHSettingMainUI_page_type", pageType).navigation();
    }

    public final void C(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DeviceFeedBackActivity.INSTANCE.a(activity, true, null);
    }

    public final void D(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        u1.c().a("/settings/watch/TileSettingActivity").withParcelable("setting_device_params", I(deviceInfo)).navigation();
    }

    public final void E(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        String mac = deviceInfo.getMac();
        String model = deviceInfo.getModel();
        if (((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.rzd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(vzd.F((DeviceModel) obj));
            }
        })).booleanValue()) {
            u1.c().a("/band/BandWatchFaceOverViewActivity").withString("currentMac", mac).withInt("WatchFaceManagerContract.CONNECT_STATUS", deviceInfo.getConnectionState()).navigation();
        } else if (((Boolean) ur5.e(model).a(new Function1() { // from class: com.oplus.aiunit.vision.szd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(vzd.G((DeviceModel) obj));
            }
        })).booleanValue()) {
            u1.c().a("/watch_face/main/WatchFaceHomeActivity").withString("currentMac", mac).withString("WatchFaceManagerContract.OPERATE_BLE_MAC_ADDRESS", deviceInfo.getBleMac()).addFlags(268435456).navigation();
        } else {
            u1.c().a("/watch_face_oplus/main/WatchFaceOverViewActivity").withString("currentMac", mac).withString("WatchFaceManagerContract.OPERATE_BLE_MAC_ADDRESS", deviceInfo.getBleMac()).addFlags(268435456).navigation();
        }
    }

    public final void H(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        hnh.l().D("is_paring_act", true);
        k56.a.g(context);
    }

    public final DeviceParam I(UserDeviceInfo deviceInfo) {
        DeviceParam deviceParam = new DeviceParam();
        deviceParam.deviceMac = deviceInfo.getMac();
        deviceParam.deviceBleMac = deviceInfo.getBleMac();
        deviceParam.deviceModel = deviceInfo.getModel();
        deviceParam.deviceVersion = deviceInfo.getFirmwareVersion();
        return deviceParam;
    }

    public final void e(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        al0.f(context);
    }

    public final void f(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        B(deviceInfo, 5);
    }

    public final void g(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        B(deviceInfo, 4);
    }

    public final void h(@NotNull Context context, @NotNull UserDeviceInfo userDeviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userDeviceInfo, "userDeviceInfo");
        if (((Boolean) ur5.b(userDeviceInfo).a(new Function1() { // from class: com.oplus.aiunit.vision.tzd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(vzd.i((uv5) obj));
            }
        })).booleanValue()) {
            u1.c().a("/settings/device/CalendarSyncActivity").withString("settingsDeviceMac", userDeviceInfo.getMac()).navigation();
        } else {
            u1.c().a("/calendar/CalendarManagementActivity").navigation();
        }
    }

    public final void j(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        u1.c().a("/main/cardPackageList").withString("currentMac", deviceInfo.getMac()).withBoolean("isConnected", deviceInfo.isConnect()).navigation();
    }

    public final void k(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Bundle bundle = new Bundle();
        bundle.putString("settingsDeviceMac", deviceInfo.getMac());
        bundle.putString("settingsDeviceMacType", deviceInfo.getModel());
        bundle.putInt("band_device_bt_status", deviceInfo.getConnectionState());
        u1.c().a("/band/settings/AlarmClockActivity").withBundle("settingsDeviceMacBundle", bundle).navigation();
    }

    public final void l(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        B(deviceInfo, 1);
    }

    public final void m(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        jk7.a.e(activity);
    }

    public final void n(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        u1.c().a("/settings/sporthealth/FallDownSettingActivity").withParcelable("setting_device_params", I(deviceInfo)).withString("settingsDeviceMac", deviceInfo.getMac()).navigation();
    }

    public final void o(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        B(deviceInfo, 3);
    }

    public final void p(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        B(deviceInfo, 6);
    }

    public final void q(@NotNull FragmentActivity activity, @NotNull UserDeviceInfo deviceInfo, @NotNull Bundle bundle, int requestCode) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        u1.c().a("/settings/watch/MoreSettingsActivity").withBundle("settingsDeviceMacBundle", bundle).navigation();
    }

    public final void r() {
        PermissionAgreeStatus permissionAgreeStatusE = NotificationListenerUtil.INSTANCE.e();
        if (permissionAgreeStatusE.getAllAgree()) {
            u1.c().a(permissionAgreeStatusE.getIsIWatch() ? "/ntf/NTFSwitchSettingActivity" : permissionAgreeStatusE.getIsWuyi() ? "/ntf/NotificationWuyiSyncActivity" : "/ntf/NotificationSyncActivity").addFlags(335544320).navigation();
        } else {
            u1.c().a("/ntf/NotificationGuideActivity").addFlags(335544320).navigation();
        }
    }

    public final void s(@NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        u1.c().a("/watch_face/main/WatchFaceStoreDetailActivity").withString("currentMac", deviceInfo.getMac()).withString("store_url", oi.b.d() + "official-dial/index.html").navigation();
    }

    public final void t(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo, @NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (!((Boolean) ur5.e(deviceInfo.getModel()).a(new Function1() { // from class: com.oplus.aiunit.vision.uzd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(vzd.u((DeviceModel) obj));
            }
        })).booleanValue()) {
            u1.c().a("/deviceota/DeviceUpdateActivity").withBundle("settingsDeviceMacBundle", bundle).navigation();
        } else if (deviceInfo.isConnect()) {
            u1.c().a("/band/DeviceUpdateActivity").withBundle("settingsDeviceMacBundle", bundle).addFlags(335544320).navigation();
        } else {
            iin.e(context.getString(com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later));
        }
    }

    public final void v(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ParentalControlActivity.INSTANCE.b(context, "type_setting");
    }

    public final void w() {
        qmd.c().a(Uri.parse("healthap://app/path=113?jumpUrl=play-devices/index.html"), null);
    }

    public final void x(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        B(deviceInfo, 4);
    }

    public final void y() {
        u1.c().a("/records/RecordFileManagerActivity").navigation();
    }

    public final void z(@NotNull Context context, @NotNull UserDeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        B(deviceInfo, 7);
    }
}
