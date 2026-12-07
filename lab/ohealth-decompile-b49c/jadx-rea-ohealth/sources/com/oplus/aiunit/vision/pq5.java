package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00022\n\u0010\u0007\u001a\u00020\u0005\"\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/pq5;", "Lcom/oplus/aiunit/vision/em0;", "", "G3", "()Z", "", "", "appIds", "r3", "([I)Z", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceAppUninstallAbility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceAppUninstallAbility.kt\ncom/heytap/health/devicemanager/deviceability/ability/DeviceAppUninstallAbility$Info\n+ 2 DeviceUtils.kt\ncom/heytap/health/devicemanager/util/DeviceUtilsKt\n*L\n1#1,41:1\n38#2,5:42\n38#2,5:47\n*S KotlinDebug\n*F\n+ 1 DeviceAppUninstallAbility.kt\ncom/heytap/health/devicemanager/deviceability/ability/DeviceAppUninstallAbility$Info\n*L\n26#1:42,5\n30#1:47,5\n*E\n"})
/* loaded from: classes10.dex */
public interface pq5 extends em0 {
    /* JADX WARN: Multi-variable type inference failed */
    default boolean G3() {
        if (this instanceof uv5) {
            uv5 uv5Var = (uv5) this;
            return (!uv5Var.P7() || uv5Var.R7() || uv5Var.T7() || uv5Var.getWatch3()) ? false : true;
        }
        throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    default boolean r3(@NotNull int... appIds) {
        Intrinsics.checkNotNullParameter(appIds, "appIds");
        if (!(this instanceof uv5)) {
            throw new RuntimeException(this + " not is " + uv5.class.getCanonicalName());
        }
        uv5 uv5Var = (uv5) this;
        if (!G3()) {
            return true;
        }
        nq5 nq5VarFindDeviceAppStatusByMacAndAppIds = lo4.businessApi.findDeviceAppStatusByMacAndAppIds(uv5Var.Y8(), Arrays.copyOf(appIds, appIds.length));
        if (nq5VarFindDeviceAppStatusByMacAndAppIds != null) {
            return nq5VarFindDeviceAppStatusByMacAndAppIds.b();
        }
        return false;
    }
}
