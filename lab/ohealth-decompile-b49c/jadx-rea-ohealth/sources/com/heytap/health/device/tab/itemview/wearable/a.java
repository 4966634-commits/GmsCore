package com.heytap.health.device.tab.itemview.wearable;

import androidx.annotation.CallSuper;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.device.tab.controller.DeviceTabAdapterController;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.w07;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0015¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/device/tab/itemview/wearable/a;", "D", "Lcom/oplus/aiunit/vision/k61;", "", "tag", "Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;", "controller", "<init>", "(Ljava/lang/String;Lcom/heytap/health/device/tab/controller/DeviceTabAdapterController;)V", "Lcom/oplus/aiunit/vision/w07;", "type", "", "K", "(Lcom/oplus/aiunit/vision/w07;)Z", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class a<D> extends k61<D> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(@NotNull String tag, @NotNull DeviceTabAdapterController controller) {
        super(tag, controller);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    @Override // com.oplus.aiunit.vision.ow7
    @CallSuper
    public boolean K(@NotNull w07 type) {
        d61<?> d61VarM0;
        Intrinsics.checkNotNullParameter(type, "type");
        if (super.K(type) || (d61VarM0 = m0()) == null) {
            return true;
        }
        return !d61VarM0.e();
    }
}
