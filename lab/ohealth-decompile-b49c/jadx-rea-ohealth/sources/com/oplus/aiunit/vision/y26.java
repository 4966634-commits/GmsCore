package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0004¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/y26;", "Lcom/oplus/aiunit/vision/fm0;", "", "v2", "()Z", "s3", "i6", "b", "w1", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceSettingAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceSettingAbility.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ability/DeviceSettingAbility$Model\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,87:1\n31#2,5:88\n31#2,5:93\n31#2,5:98\n31#2,5:103\n31#2,5:108\n*S KotlinDebug\n*F\n+ 1 DeviceSettingAbility.kt\ncom/heytap/health/settings/watch/sporthealthsettings2/ability/DeviceSettingAbility$Model\n*L\n31#1:88,5\n39#1:93,5\n45#1:98,5\n52#1:103,5\n59#1:108,5\n*E\n"})
/* loaded from: classes11.dex */
public interface y26 extends fm0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean b() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.u8() || deviceModel.o8() || deviceModel.e8() || deviceModel.p8();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean i6() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.b8() || deviceModel.u8() || deviceModel.e8() || deviceModel.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean s3() {
        if (this instanceof DeviceModel) {
            return ((DeviceModel) this).C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean v2() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.n8() || deviceModel.d8();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean w1() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.N7() && deviceModel.C8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }
}
