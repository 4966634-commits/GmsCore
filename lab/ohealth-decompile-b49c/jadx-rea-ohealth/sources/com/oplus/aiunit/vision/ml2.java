package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ml2;", "Lcom/oplus/aiunit/vision/em0;", "Lcom/oplus/aiunit/vision/pq5;", "", "Q0", "()Z", "i2", "p6", "h4", "", "m3", "()I", "calendar_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCalendarAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CalendarAbility.kt\ncom/heytap/health/watch/calendar/ability/CalendarAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,67:1\n38#2,5:68\n38#2,5:73\n38#2,5:78\n38#2,5:83\n38#2,5:88\n38#2,5:93\n38#2,5:98\n38#2,5:103\n*S KotlinDebug\n*F\n+ 1 CalendarAbility.kt\ncom/heytap/health/watch/calendar/ability/CalendarAbility\n*L\n25#1:68,5\n30#1:73,5\n35#1:78,5\n39#1:83,5\n44#1:88,5\n48#1:93,5\n52#1:98,5\n60#1:103,5\n*E\n"})
/* loaded from: classes2.dex */
public interface ml2 extends em0, pq5 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean Q0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.e8() || uv5Var.D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean h4() {
        if (this instanceof uv5) {
            return ((uv5) this).k9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean i2() {
        if (this instanceof uv5) {
            return r3(5);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default int m3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.e8() || uv5Var.D8(es5.BaseDevice.a.c.c)) ? 5120 : 32768;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean p6() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.e8() || uv5Var.D8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
