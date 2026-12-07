package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/rmm;", "Lcom/oplus/aiunit/vision/em0;", "", "S2", "()Z", "k1", "Landroid/content/Context;", "context", "", "state", "T2", "(Landroid/content/Context;I)Z", "u5", "telecom_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTelecomAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TelecomAbility.kt\ncom/heytap/health/telecom/TelecomAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,83:1\n38#2,5:84\n38#2,5:89\n38#2,5:94\n38#2,5:99\n38#2,5:104\n38#2,5:109\n*S KotlinDebug\n*F\n+ 1 TelecomAbility.kt\ncom/heytap/health/telecom/TelecomAbility\n*L\n28#1:84,5\n35#1:89,5\n49#1:94,5\n56#1:99,5\n71#1:104,5\n80#1:109,5\n*E\n"})
/* loaded from: classes11.dex */
public interface rmm extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean S2() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.j9() || uv5Var.J7() || uv5Var.getRealMe() || uv5Var.D8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean T2(@NotNull Context context, int state) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        if (!uv5Var.u8() && !uv5Var.o8() && uv5Var.j9() && mxl.b()) {
            return true;
        }
        if (!mxl.c() || uv5Var.j9()) {
            return !uv5Var.u8() && !uv5Var.o8() && mxl.c() && state == 0;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean k1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return ((uv5Var.u8() || uv5Var.o8()) && uv5Var.j9() && !uv5Var.D8(es5.BaseDevice.a.b.c)) ? false : true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean u5() {
        if (!zde.j(9, "android.permission.READ_CONTACTS")) {
            return false;
        }
        if (this instanceof uv5) {
            return !((uv5) this).j9();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
