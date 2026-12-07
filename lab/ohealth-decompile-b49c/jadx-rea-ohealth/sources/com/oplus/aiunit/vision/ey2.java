package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\n\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\u0005J\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\u0005¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ey2;", "Lcom/oplus/aiunit/vision/em0;", "Lcom/oplus/aiunit/vision/pq5;", "", "M0", "()Z", "Q4", "o", "z", "u", "t0", "r4", "t3", "cardiovascular_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardiovascularAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardiovascularAbility.kt\ncom/heytap/health/cardiovascular/ability/CardiovascularAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,92:1\n38#2,5:93\n38#2,5:98\n38#2,5:103\n38#2,5:108\n38#2,5:113\n38#2,5:118\n38#2,5:123\n38#2,5:128\n*S KotlinDebug\n*F\n+ 1 CardiovascularAbility.kt\ncom/heytap/health/cardiovascular/ability/CardiovascularAbility\n*L\n26#1:93,5\n31#1:98,5\n39#1:103,5\n44#1:108,5\n70#1:113,5\n77#1:118,5\n84#1:123,5\n89#1:128,5\n*E\n"})
/* loaded from: classes8.dex */
public interface ey2 extends em0, pq5 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean M0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (o()) {
                return true;
            }
            return uv5Var.o8() && !uv5Var.b8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean Q4() {
        if (this instanceof uv5) {
            return ((uv5) this).m9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean o() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.e8() || uv5Var.p8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean r4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.g8() || uv5Var.p8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean t0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.g8() || uv5Var.p8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean t3() {
        if (this instanceof uv5) {
            return r3(15);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean u() {
        if (this instanceof uv5) {
            return ((uv5) this).e8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean z() {
        UserDeviceInfo deviceInfo;
        String firmwareVersion;
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        if (!M0() && !o()) {
            return false;
        }
        if (uv5Var.o8() && !uv5Var.b8() && (deviceInfo = uv5Var.getDeviceInfo()) != null && (firmwareVersion = deviceInfo.getFirmwareVersion()) != null) {
            if (StringsKt.contains$default((CharSequence) firmwareVersion, (CharSequence) "_A.", false, 2, (Object) null)) {
                UserDeviceInfo deviceInfo2 = uv5Var.getDeviceInfo();
                return u3p.b(deviceInfo2 != null ? deviceInfo2.getFirmwareVersion() : null) > 94;
            }
        }
        return true;
    }
}
