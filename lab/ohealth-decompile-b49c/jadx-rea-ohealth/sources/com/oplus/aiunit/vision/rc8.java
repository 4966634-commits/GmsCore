package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.device_manager_base.ScreenType;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.watch.watchface.proto.Proto;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/rc8;", "", "<init>", "()V", "", "d", "()Ljava/lang/String;", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "c", "()Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "b", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "activeDevice", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class rc8 {

    @NotNull
    public static final rc8 a = new rc8();

    public final Proto.DeviceInfo a(UserDeviceInfo activeDevice) {
        ExtraInfo extraInfo = activeDevice.getExtraInfo();
        if (extraInfo == null) {
            return null;
        }
        Proto.DeviceInfo.Builder deviceUniqueId = Proto.DeviceInfo.newBuilder().setScreenType(extraInfo.getScreenType() == ScreenType.SCREEN_TYPE_ROUND ? Proto.ScreenType.SCREEN_TYPE_OVAL : Proto.ScreenType.SCREEN_TYPE_SQUARE).setDeviceMac(activeDevice.getMac()).setDeviceUniqueId(activeDevice.getDeviceUniqueId());
        String skuCode = activeDevice.getSkuCode();
        if (skuCode == null) {
            skuCode = "";
        }
        return deviceUniqueId.setSku(skuCode).setFirmwareVersion(activeDevice.getOtaVersion()).setModel(activeDevice.getModel()).setSecretKey("key").setDeviceCategory(extraInfo.getH5DeviceType()).setScreenHeight(extraInfo.getHeightPixel()).setScreenRadius(extraInfo.getScreenRadius()).setScreenWidth(extraInfo.getWidthPixel()).build();
    }

    @Nullable
    public final Proto.DeviceInfo b() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH != null) {
            return a(userDeviceInfoH);
        }
        hnp.d("GenerateAdaptUtil", "getCurrentDeviceInfo failed， device not connect");
        return null;
    }

    @Nullable
    public final Proto.DeviceInfo c() {
        Proto.DeviceInfo deviceInfoH;
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH == null) {
            return null;
        }
        u51 u51VarK = onp.l().k(userDeviceInfoH.getMac());
        return (u51VarK == null || (deviceInfoH = u51VarK.h()) == null) ? a(userDeviceInfoH) : deviceInfoH;
    }

    @Nullable
    public final String d() {
        UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
        if (userDeviceInfoH != null) {
            return userDeviceInfoH.getMac();
        }
        return null;
    }
}
