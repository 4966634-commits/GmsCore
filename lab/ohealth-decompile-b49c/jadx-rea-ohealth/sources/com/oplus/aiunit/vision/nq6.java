package com.oplus.aiunit.vision;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/nq6;", "Lcom/oplus/aiunit/vision/em0;", "", "d", "()Z", "device_settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEcgDeviceAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EcgDeviceAbility.kt\ncom/heytap/health/device_settings/ability/EcgDeviceAbility$Info\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,63:1\n38#2,5:64\n38#2,5:69\n*S KotlinDebug\n*F\n+ 1 EcgDeviceAbility.kt\ncom/heytap/health/device_settings/ability/EcgDeviceAbility$Info\n*L\n50#1:64,5\n57#1:69,5\n*E\n"})
/* loaded from: classes10.dex */
public interface nq6 extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean d() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return uv5Var.e8() || uv5Var.s8();
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }
}
