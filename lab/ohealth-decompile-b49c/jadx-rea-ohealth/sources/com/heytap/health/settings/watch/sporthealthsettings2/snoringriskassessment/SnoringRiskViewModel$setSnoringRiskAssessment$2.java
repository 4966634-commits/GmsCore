package com.heytap.health.settings.watch.sporthealthsettings2.snoringriskassessment;

import com.oplus.aiunit.vision.SnoringRisk;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* synthetic */ class SnoringRiskViewModel$setSnoringRiskAssessment$2 extends AdaptedFunctionReference implements Function1<Continuation<? super SnoringRisk>, Object>, SuspendFunction {
    public SnoringRiskViewModel$setSnoringRiskAssessment$2(Object obj) {
        super(1, obj, SnoringRiskViewModel.class, "snoringRisk", "snoringRisk()Lcom/heytap/health/settings/watch/sporthealthsettings2/snoringriskassessment/SnoringRisk;", 4);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super SnoringRisk> continuation) {
        return SnoringRiskViewModel.Q0((SnoringRiskViewModel) this.receiver, continuation);
    }
}
