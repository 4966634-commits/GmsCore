package com.google.android.gms.internal.fitness;

import com.google.android.gms.fitness.result.ListSubscriptionsResult;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.h8r;

/* loaded from: classes3.dex */
final class zzdu extends zzcf {
    private final ea1<ListSubscriptionsResult> zzpa;

    private zzdu(ea1<ListSubscriptionsResult> ea1Var) {
        this.zzpa = ea1Var;
    }

    @Override // com.google.android.gms.internal.fitness.zzcc
    public final void zza(ListSubscriptionsResult listSubscriptionsResult) {
        this.zzpa.setResult(listSubscriptionsResult);
    }

    public /* synthetic */ zzdu(ea1 ea1Var, h8r h8rVar) {
        this(ea1Var);
    }
}
