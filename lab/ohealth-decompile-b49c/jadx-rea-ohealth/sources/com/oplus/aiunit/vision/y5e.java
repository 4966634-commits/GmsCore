package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/y5e;", "Lcom/oplus/aiunit/vision/fm0;", "", "W1", "()Z", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPairAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PairAbility.kt\ncom/heytap/health/devicemanager/deviceability/ability/PairAbility$Model\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,72:1\n31#2,5:73\n31#2,5:78\n31#2,5:83\n*S KotlinDebug\n*F\n+ 1 PairAbility.kt\ncom/heytap/health/devicemanager/deviceability/ability/PairAbility$Model\n*L\n36#1:73,5\n44#1:78,5\n54#1:83,5\n*E\n"})
/* loaded from: classes10.dex */
public interface y5e extends fm0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean W1() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            if (deviceModel.getWatch3() || deviceModel.getWatchSE() || deviceModel.S5()) {
                return true;
            }
            return (deviceModel.N7() && deviceModel.C8(es5.BaseDevice.a.b.c)) || deviceModel.M();
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }
}
