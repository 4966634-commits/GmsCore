package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjwe implements zzjth {
    final zzjth zza;
    final zzjua zzb;

    public zzjwe(zzjth zzjthVar, zzjua zzjuaVar) {
        this.zza = zzjthVar;
        this.zzb = zzjuaVar;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zza(zzjtj zzjtjVar) {
        this.zza.zza(zzjtjVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zzb(Object obj) {
        try {
            Object objZza = this.zzb.zza(obj);
            zzjuv.zza(objZza, "The mapper function returned a null value.");
            this.zza.zzb(objZza);
        } catch (Throwable th) {
            zzjtp.zza(th);
            zzc(th);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjth
    public final void zzc(Throwable th) {
        this.zza.zzc(th);
    }
}
