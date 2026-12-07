package com.heytap.health.device.ota;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.y6a;
import kotlin.Metadata;

@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/heytap/health/device/ota/OTATransportInitializer;", "Lcom/oplus/aiunit/vision/y6a;", "<init>", "()V", "", "configProcess", "()I", "", "init", "deviceota_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class OTATransportInitializer extends y6a {
    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
        lo4.devicePrimary.messageApi.c(27, "/ota/msg");
    }
}
