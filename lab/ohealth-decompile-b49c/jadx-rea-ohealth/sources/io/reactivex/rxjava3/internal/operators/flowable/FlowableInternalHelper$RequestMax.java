package io.reactivex.rxjava3.internal.operators.flowable;

import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.ktl;

/* loaded from: classes12.dex */
public enum FlowableInternalHelper$RequestMax implements a04<ktl> {
    INSTANCE;

    @Override // com.oplus.aiunit.vision.a04
    public void accept(ktl ktlVar) {
        ktlVar.request(Long.MAX_VALUE);
    }
}
