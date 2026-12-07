package com.google.android.gms.internal.wear_companion;

import com.oplus.aiunit.vision.itl;

/* loaded from: classes3.dex */
final class zzjvm extends zzjwk {
    final zzjua zza;

    public zzjvm(itl itlVar, zzjua zzjuaVar) {
        super(itlVar);
        this.zza = zzjuaVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjwk, com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
    public final void onNext(Object obj) {
        if (this.zze) {
            return;
        }
        try {
            Object objZza = this.zza.zza(obj);
            zzjuv.zza(objZza, "The mapper function returned a null value.");
            this.zzb.onNext(objZza);
        } catch (Throwable th) {
            zzjtp.zza(th);
            this.zzc.cancel();
            onError(th);
        }
    }
}
