package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjvl extends zzjwj {
    final zzjua zza;

    public zzjvl(zzjuw zzjuwVar, zzjua zzjuaVar) {
        super(zzjuwVar);
        this.zza = zzjuaVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjwj, com.google.android.gms.internal.wear_companion.zzjuw, com.google.android.gms.internal.wear_companion.zzjtf, com.oplus.aiunit.vision.itl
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
