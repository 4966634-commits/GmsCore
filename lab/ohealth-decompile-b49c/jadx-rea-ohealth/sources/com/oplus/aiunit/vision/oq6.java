package com.oplus.aiunit.vision;

import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.devicemanager.deviceability.DeviceModel;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/oq6;", "Lcom/oplus/aiunit/vision/fm0;", "", "d", "()Z", UserInfo.SEX_OTHER, "device_settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEcgDeviceAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgDeviceAbility.kt\ncom/heytap/health/device_settings/ability/EcgDeviceAbility$Model\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,63:1\n31#2,5:64\n31#2,5:69\n*S KotlinDebug\n*F\n+ 1 EcgDeviceAbility.kt\ncom/heytap/health/device_settings/ability/EcgDeviceAbility$Model\n*L\n31#1:64,5\n38#1:69,5\n*E\n"})
/* loaded from: classes10.dex */
public interface oq6 extends fm0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean O() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            if (deviceModel.getWatch4()) {
                return true;
            }
            return (deviceModel.o8() && !deviceModel.b8()) || deviceModel.e8() || deviceModel.p8() || deviceModel.s8();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean d() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.e8() || deviceModel.s8();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }
}
