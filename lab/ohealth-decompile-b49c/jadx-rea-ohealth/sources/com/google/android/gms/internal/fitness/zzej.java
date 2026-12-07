package com.google.android.gms.internal.fitness;

import com.google.android.gms.fitness.result.SessionStopResult;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.war;

/* loaded from: classes3.dex */
final class zzej extends zzcl {
    private final ea1<SessionStopResult> zzpa;

    private zzej(ea1<SessionStopResult> ea1Var) {
        this.zzpa = ea1Var;
    }

    @Override // com.google.android.gms.internal.fitness.zzci
    public final void zza(SessionStopResult sessionStopResult) {
        this.zzpa.setResult(sessionStopResult);
    }

    public /* synthetic */ zzej(ea1 ea1Var, war warVar) {
        this(ea1Var);
    }
}
