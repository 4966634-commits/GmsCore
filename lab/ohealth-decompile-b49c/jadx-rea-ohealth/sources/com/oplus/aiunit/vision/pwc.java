package com.oplus.aiunit.vision;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0004¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/pwc;", "Lcom/oplus/aiunit/vision/em0;", "", "t6", "()Z", "T1", "P4", "D1", "U1", "S", "Y3", "z3", "", "C0", "()I", "R2", "e", "device_notification2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNotificationBaseAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationBaseAbility.kt\ncom/heytap/health/watch/notification/NotificationBaseAbility$Info\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,95:1\n38#2,5:96\n38#2,5:101\n38#2,5:106\n38#2,5:111\n38#2,5:116\n38#2,5:121\n38#2,5:126\n38#2,5:131\n38#2,5:136\n38#2,5:141\n38#2,5:146\n*S KotlinDebug\n*F\n+ 1 NotificationBaseAbility.kt\ncom/heytap/health/watch/notification/NotificationBaseAbility$Info\n*L\n23#1:96,5\n30#1:101,5\n35#1:106,5\n40#1:111,5\n46#1:116,5\n52#1:121,5\n58#1:126,5\n63#1:131,5\n69#1:136,5\n84#1:141,5\n91#1:146,5\n*E\n"})
/* loaded from: classes2.dex */
public interface pwc extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default int C0() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        int i = (uv5Var.p8() || (uv5Var.o8() && uv5Var.f9(FitnessProto$FitnessCmdId.CMD_BLOOD_SUGAR_DEVICE_STATE_BIG_CORE_VALUE)) || uv5Var.s8()) ? 2 : uv5Var.i8() ? 1 : 0;
        f2b.o("NTF_Ability", "isDeviceSupportFluid: " + i);
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean D1() {
        if (this instanceof uv5) {
            return false;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean P4() {
        if (this instanceof uv5) {
            return ((uv5) this).S5();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean R2() {
        if (this instanceof uv5) {
            return ((uv5) this).g9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean S() {
        if (this instanceof uv5) {
            return false;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean T1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.S5() && !uv5Var.a9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean U1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.a9() && uv5Var.R7()) ? false : true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean Y3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.j8() || uv5Var.I7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean e() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.e8() && uv5Var.f9(FitnessProto$FitnessCmdId.CMD_MCU_SLEEP_REM_VALUE)) || uv5Var.D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean t6() {
        if (this instanceof uv5) {
            return ((uv5) this).M();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean z3() {
        if (this instanceof uv5) {
            return false;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
