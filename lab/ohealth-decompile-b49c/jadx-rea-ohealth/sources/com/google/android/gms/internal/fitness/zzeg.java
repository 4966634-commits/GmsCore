package com.google.android.gms.internal.fitness;

import com.google.android.gms.fitness.result.SessionReadResult;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.war;

/* loaded from: classes3.dex */
final class zzeg extends zzcg {
    private final ea1<SessionReadResult> zzpa;

    private zzeg(ea1<SessionReadResult> ea1Var) {
        this.zzpa = ea1Var;
    }

    @Override // com.google.android.gms.internal.fitness.zzch
    public final void zza(SessionReadResult sessionReadResult) {
        this.zzpa.setResult(sessionReadResult);
    }

    public /* synthetic */ zzeg(ea1 ea1Var, war warVar) {
        this(ea1Var);
    }
}
