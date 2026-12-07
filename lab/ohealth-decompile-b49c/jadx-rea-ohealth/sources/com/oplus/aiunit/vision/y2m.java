package com.oplus.aiunit.vision;

import com.heytap.health.devicemanager.deviceability.DeviceModel;
import com.oplus.aiunit.vision.es5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/y2m;", "Lcom/oplus/aiunit/vision/fm0;", "", "q2", "()Z", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncDataWithMcuAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncDataWithMcuAbility.kt\ncom/heytap/health/devicemanager/deviceability/ability/SyncDataWithMcuAbility$Model\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,18:1\n31#2,5:19\n*S KotlinDebug\n*F\n+ 1 SyncDataWithMcuAbility.kt\ncom/heytap/health/devicemanager/deviceability/ability/SyncDataWithMcuAbility$Model\n*L\n14#1:19,5\n*E\n"})
/* loaded from: classes10.dex */
public interface y2m extends fm0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean q2() {
        if (this instanceof DeviceModel) {
            DeviceModel deviceModel = (DeviceModel) this;
            return deviceModel.N7() && deviceModel.C8(es5.BaseDevice.a.c.c);
        }
        throw new RuntimeException(this + " not is " + DeviceModel.class.getCanonicalName());
    }
}
