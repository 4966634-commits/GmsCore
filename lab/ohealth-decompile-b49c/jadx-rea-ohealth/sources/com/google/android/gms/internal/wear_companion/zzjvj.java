package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;

/* loaded from: classes3.dex */
public final class zzjvj extends zzjtc {
    final zzjte zzc;
    final zzjta zzd;

    public zzjvj(zzjte zzjteVar, zzjta zzjtaVar) {
        this.zzc = zzjteVar;
        this.zzd = zzjtaVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtc
    public final void zzc(itl itlVar) {
        int i = zzjvb.zza[this.zzd.ordinal()];
        zzjvc zzjvdVar = i != 1 ? i != 2 ? i != 3 ? i != 4 ? new zzjvd(itlVar, zzjtc.zzaT()) : new zzjvg(itlVar) : new zzjve(itlVar) : new zzjvf(itlVar) : new zzjvh(itlVar);
        itlVar.onSubscribe(zzjvdVar);
        try {
            this.zzc.zza(zzjvdVar);
        } catch (Throwable th) {
            zzjtp.zza(th);
            zzjvdVar.zzd(th);
        }
    }
}
