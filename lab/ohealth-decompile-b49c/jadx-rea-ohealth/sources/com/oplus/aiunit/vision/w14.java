package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u0004¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/w14;", "Lcom/oplus/aiunit/vision/em0;", "", "f0", "()Z", "M2", "U0", "x1", "", "t", "()I", "R5", "c6", "C2", "L5", "contactsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nContactAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContactAbility.kt\ncom/heytap/health/watch/contactsync/ability/ContactAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,94:1\n31#2,5:95\n38#2,5:100\n38#2,5:105\n31#2,5:110\n38#2,5:115\n38#2,5:120\n38#2,5:125\n38#2,5:130\n*S KotlinDebug\n*F\n+ 1 ContactAbility.kt\ncom/heytap/health/watch/contactsync/ability/ContactAbility\n*L\n33#1:95,5\n40#1:100,5\n47#1:105,5\n56#1:110,5\n66#1:115,5\n72#1:120,5\n79#1:125,5\n91#1:130,5\n*E\n"})
/* loaded from: classes2.dex */
public interface w14 extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default int C2() {
        if (this instanceof uv5) {
            return ((uv5) this).i8() ? 16384 : 4096;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean L5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.i8()) {
                return true;
            }
            return uv5Var.e8() && uv5Var.f9(94);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean M2() {
        if (!zde.j(9, "android.permission.READ_CALL_LOG")) {
            return false;
        }
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.u8() || uv5Var.o8()) {
                return false;
            }
            return uv5Var.D8(es5.BaseDevice.a.b.c) || uv5Var.j9() || uv5Var.J7() || uv5Var.getRealMe();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean R5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.u8() || uv5Var.o8() || !uv5Var.j9()) ? false : true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean U0() {
        if (!zde.j(9, "android.permission.READ_CONTACTS")) {
            return false;
        }
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.u8() || uv5Var.o8()) {
                return false;
            }
            return uv5Var.D8(es5.BaseDevice.a.b.c) || uv5Var.j9() || uv5Var.J7() || uv5Var.getRealMe();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean c6() {
        if (!zde.j(9, "android.permission.READ_CONTACTS")) {
            return false;
        }
        if (this instanceof uv5) {
            return ((uv5) this).D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean f0() {
        if (!zde.j(9, "android.permission.READ_CONTACTS")) {
            return false;
        }
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.J7() || deviceModel.getRealMe();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int t() {
        if (this instanceof DeviceModel) {
            return ((DeviceModel) this).J7() ? 30 : -1;
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }

    default boolean x1() {
        return false;
    }
}
