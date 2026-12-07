package com.google.android.gms.internal.fitness;

import com.google.android.gms.fitness.result.DataTypeResult;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.g4r;

/* loaded from: classes3.dex */
final class zzda extends zzbl {
    private final ea1<DataTypeResult> zzpa;

    private zzda(ea1<DataTypeResult> ea1Var) {
        this.zzpa = ea1Var;
    }

    @Override // com.google.android.gms.internal.fitness.zzbi
    public final void zzc(DataTypeResult dataTypeResult) {
        this.zzpa.setResult(dataTypeResult);
    }

    public /* synthetic */ zzda(ea1 ea1Var, g4r g4rVar) {
        this(ea1Var);
    }
}
