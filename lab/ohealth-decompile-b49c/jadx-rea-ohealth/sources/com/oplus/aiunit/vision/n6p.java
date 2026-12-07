package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/n6p;", "Lcom/oplus/aiunit/vision/d61;", "Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;", "data", "<init>", "(Lcom/heytap/health/devicemanager/processor/bean/UserDeviceInfo;)V", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class n6p extends d61<UserDeviceInfo> {
    /* JADX WARN: Illegal instructions before constructor call */
    public n6p(@NotNull UserDeviceInfo data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String mac = data.getMac();
        Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
        super(data, mac, null);
        String mac2 = data.getMac();
        Intrinsics.checkNotNullExpressionValue(mac2, "getMac(...)");
        f(mac2);
    }
}
