package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;

/* loaded from: classes3.dex */
public final class zzjvn extends zzjva {
    final zzjua zzd;

    public zzjvn(zzjtc zzjtcVar, zzjua zzjuaVar) {
        super(zzjtcVar);
        this.zzd = zzjuaVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjtc
    public final void zzc(itl itlVar) {
        if (itlVar instanceof zzjuw) {
            this.zzc.zzb(new zzjvl((zzjuw) itlVar, this.zzd));
        } else {
            this.zzc.zzb(new zzjvm(itlVar, this.zzd));
        }
    }
}
