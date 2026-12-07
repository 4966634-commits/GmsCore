package com.heytap.health.insight.initializer;

import androidx.annotation.Keep;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.health.insight.service.InsightBroadcast;
import com.oplus.aiunit.vision.y6a;
import kotlin.Metadata;

@StabilityInferred(parameters = 0)
@Keep
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/heytap/health/insight/initializer/InsightTransInitializer;", "Lcom/oplus/aiunit/vision/y6a;", "<init>", "()V", "", "configProcess", "()I", "", "init", "initAfterPrivacyAgreed", "configPriority", "health_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class InsightTransInitializer extends y6a {
    public static final int $stable = 8;

    @Override // com.oplus.aiunit.vision.y6a
    public int configPriority() {
        return 100;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public int configProcess() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void init() {
    }

    @Override // com.oplus.aiunit.vision.y6a
    public void initAfterPrivacyAgreed() {
        new InsightBroadcast().i();
    }
}
