package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/nll;", "Lcom/oplus/aiunit/vision/fm0;", "", "x0", "()Z", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressDeviceAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressDeviceAbility.kt\ncom/heytap/health/stress/util/StressDeviceAbility$Model\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,32:1\n31#2,5:33\n*S KotlinDebug\n*F\n+ 1 StressDeviceAbility.kt\ncom/heytap/health/stress/util/StressDeviceAbility$Model\n*L\n27#1:33,5\n*E\n"})
/* loaded from: classes11.dex */
public interface nll extends fm0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean x0() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            if (deviceModel.P7() && deviceModel.C8(es5.BaseDevice.b.C0528d.c)) {
                return true;
            }
            return deviceModel.N7() && deviceModel.C8(es5.BaseDevice.a.b.c);
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }
}
