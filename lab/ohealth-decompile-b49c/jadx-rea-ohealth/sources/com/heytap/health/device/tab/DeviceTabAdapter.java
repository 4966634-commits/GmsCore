package com.heytap.health.device.tab;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.device.flexadapter.FlexAdapter;
import com.oplus.aiunit.vision.k61;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/health/device/tab/DeviceTabAdapter;", "Lcom/heytap/health/device/flexadapter/FlexAdapter;", "Lcom/oplus/aiunit/vision/k61;", "", "tag", "", "dataList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class DeviceTabAdapter extends FlexAdapter<k61<?>> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceTabAdapter(@NotNull String tag, @NotNull List<k61<?>> dataList) {
        super(tag, dataList);
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }
}
