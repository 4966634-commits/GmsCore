package com.oplus.aiunit.vision;

import androidx.exifinterface.media.ExifInterface;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u0004¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/sck;", "Lcom/oplus/aiunit/vision/em0;", "", "J5", "()Z", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "c", "j5", "D0", "j2", "c3", "l3", "W0", "r", "device_settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportHealthMenuAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportHealthMenuAbility.kt\ncom/heytap/health/device_settings/ability/SportHealthMenuAbility$Info\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,78:1\n38#2,5:79\n38#2,5:84\n38#2,5:89\n38#2,5:94\n38#2,5:99\n38#2,5:104\n38#2,5:109\n38#2,5:114\n38#2,5:119\n*S KotlinDebug\n*F\n+ 1 SportHealthMenuAbility.kt\ncom/heytap/health/device_settings/ability/SportHealthMenuAbility$Info\n*L\n17#1:79,5\n23#1:84,5\n30#1:89,5\n36#1:94,5\n41#1:99,5\n46#1:104,5\n52#1:109,5\n57#1:114,5\n63#1:119,5\n*E\n"})
/* loaded from: classes10.dex */
public interface sck extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean D0() {
        if (this instanceof uv5) {
            return !((uv5) this).R7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean J5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean V() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.J7() || uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean W0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean c() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean c3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.F7() || uv5Var.j8() || uv5Var.J7() || uv5Var.I7();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean j2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.j8() || uv5Var.I7() || uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean j5() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.b8() || uv5Var.i8()) {
                return true;
            }
            return uv5Var.e8() && uv5Var.f9(216);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean l3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.u8() || uv5Var.o8() || uv5Var.p8() || uv5Var.e8() || uv5Var.i8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    default boolean r() {
        return c3() || l3() || j2() || D0();
    }
}
