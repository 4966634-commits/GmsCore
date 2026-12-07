package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/byj;", "Lcom/oplus/aiunit/vision/em0;", "", "Z0", "()Z", "E1", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSportAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SportAbility.kt\ncom/heytap/sports/ability/SportAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,69:1\n38#2,5:70\n38#2,5:75\n38#2,5:80\n38#2,5:85\n38#2,5:90\n*S KotlinDebug\n*F\n+ 1 SportAbility.kt\ncom/heytap/sports/ability/SportAbility\n*L\n25#1:70,5\n31#1:75,5\n46#1:80,5\n53#1:85,5\n64#1:90,5\n*E\n"})
/* loaded from: classes11.dex */
public interface byj extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean E1() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean Z0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            if (uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c)) {
                return true;
            }
            return uv5Var.e8() && uv5Var.f9(210);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
