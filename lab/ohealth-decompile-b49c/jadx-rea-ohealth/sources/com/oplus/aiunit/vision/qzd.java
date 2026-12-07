package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.deviceability.DeviceModel;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0004¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/qzd;", "Lcom/oplus/aiunit/vision/fm0;", "", "n6", "()Z", "B4", "S5", "f1", "j4", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOverseasAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OverseasAbility.kt\ncom/heytap/health/devicemanager/deviceability/ability/OverseasAbility$Model\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,45:1\n31#2,5:46\n31#2,5:51\n31#2,5:56\n31#2,5:61\n31#2,5:66\n*S KotlinDebug\n*F\n+ 1 OverseasAbility.kt\ncom/heytap/health/devicemanager/deviceability/ability/OverseasAbility$Model\n*L\n25#1:46,5\n27#1:51,5\n29#1:56,5\n36#1:61,5\n43#1:66,5\n*E\n"})
/* loaded from: classes10.dex */
public interface qzd extends fm0 {
    default boolean B4() {
        if (this instanceof DeviceModel) {
            return ((DeviceModel) this).R7();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    default boolean S5() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.u8() || deviceModel.o8() || deviceModel.b8() || deviceModel.p8();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    default boolean f1() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.t8() || deviceModel.n8() || deviceModel.a8() || deviceModel.g8() || deviceModel.r8() || deviceModel.i8() || deviceModel.s8();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    default boolean j4() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.h8() || deviceModel.c8() || deviceModel.d8() || deviceModel.k8() || deviceModel.J7() || deviceModel.f8() || deviceModel.q8();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    default boolean n6() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.B4() || deviceModel.S5();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }
}
