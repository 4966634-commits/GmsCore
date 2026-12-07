package com.google.android.gms.internal.fitness;

import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.fcr;
import com.oplus.aiunit.vision.kcr;
import com.oplus.aiunit.vision.nlm;

/* loaded from: classes3.dex */
public final class zzei extends zzcm {
    private final ea1<Status> zzpa;

    public zzei(ea1<Status> ea1Var) {
        this.zzpa = ea1Var;
    }

    public static zzei zza(nlm<Void> nlmVar) {
        return new zzei(new kcr(nlmVar));
    }

    public static zzei zzb(nlm<Boolean> nlmVar) {
        return new zzei(new fcr(nlmVar));
    }

    @Override // com.google.android.gms.internal.fitness.zzcn
    public final void onResult(Status status) {
        this.zzpa.setResult(status);
    }
}
