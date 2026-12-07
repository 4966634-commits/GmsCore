package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/ok9;", "Lcom/oplus/aiunit/vision/em0;", "", "K0", "()Z", "hrv_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHrvStateAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HrvStateAbility.kt\ncom/heytap/health/hrv/ability/HrvStateAbility$Info\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,46:1\n38#2,5:47\n*S KotlinDebug\n*F\n+ 1 HrvStateAbility.kt\ncom/heytap/health/hrv/ability/HrvStateAbility$Info\n*L\n42#1:47,5\n*E\n"})
/* loaded from: classes10.dex */
public interface ok9 extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean K0() {
        if (this instanceof uv5) {
            return ((uv5) this).C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
