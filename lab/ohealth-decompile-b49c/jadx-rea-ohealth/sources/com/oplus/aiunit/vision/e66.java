package com.oplus.aiunit.vision;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/e66;", "Lcom/oplus/aiunit/vision/em0;", "", "E0", "()Z", "commonsync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceUserEventAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceUserEventAbility.kt\ncom/heytap/health/watch/commonsync/ability/DeviceUserEventAbility\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,21:1\n38#2,5:22\n*S KotlinDebug\n*F\n+ 1 DeviceUserEventAbility.kt\ncom/heytap/health/watch/commonsync/ability/DeviceUserEventAbility\n*L\n10#1:22,5\n*E\n"})
/* loaded from: classes2.dex */
public interface e66 extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean E0() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (uv5Var.G7() || uv5Var.Q7() || uv5Var.J7() || uv5Var.getRealMe() || uv5Var.R7() || uv5Var.T7() || uv5Var.getWatch3() || uv5Var.getWatch4() || uv5Var.getWatchStar() || uv5Var.c8() || uv5Var.n8()) ? false : true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
