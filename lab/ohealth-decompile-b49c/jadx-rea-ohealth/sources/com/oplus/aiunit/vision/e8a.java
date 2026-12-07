package com.oplus.aiunit.vision;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0004J\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/e8a;", "Lcom/oplus/aiunit/vision/em0;", "", TtmlNode.TAG_P, "()Z", "n4", "y1", "w2", "", "version", "x", "(I)Z", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInsightAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightAbility.kt\ncom/heytap/health/insight/device/InsightAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,45:1\n38#2,5:46\n38#2,5:51\n38#2,5:56\n*S KotlinDebug\n*F\n+ 1 InsightAbility.kt\ncom/heytap/health/insight/device/InsightAbility\n*L\n15#1:46,5\n21#1:51,5\n40#1:56,5\n*E\n"})
/* loaded from: classes10.dex */
public interface e8a extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean n4() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.R7() || uv5Var.T7() || uv5Var.getWatch3() || uv5Var.F7() || uv5Var.j8() || uv5Var.I7() || uv5Var.J7() || uv5Var.getRealMe();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean p() {
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        if (uv5Var.p8() || uv5Var.e8() || uv5Var.getWatchStar() || uv5Var.o8()) {
            return true;
        }
        return uv5Var.N7() && uv5Var.C8(es5.BaseDevice.a.c.c);
    }

    default boolean w2() {
        return x(77);
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean x(int version) {
        if (this instanceof uv5) {
            return false;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    default boolean y1() {
        return x(72);
    }
}
