package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
final class zzdp implements zzej {
    private static final zzdv zzb = new zzdn();
    private final zzdv zza;

    public zzdp() {
        zzcm zzcmVarZza = zzcm.zza();
        int i = zzbj.zza;
        zzdo zzdoVar = new zzdo(zzcmVarZza, zzb);
        byte[] bArr = zzdb.zzb;
        this.zza = zzdoVar;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzej
    public final zzei zza(Class cls) {
        int i = zzek.zza;
        if (!zzcr.class.isAssignableFrom(cls)) {
            int i2 = zzbj.zza;
        }
        zzdu zzduVarZzc = this.zza.zzc(cls);
        if (zzduVarZzc.zza()) {
            int i3 = zzbj.zza;
            return zzeb.zzg(zzek.zzB(), zzch.zza(), zzduVarZzc.zzb());
        }
        int i4 = zzbj.zza;
        return zzea.zzl(cls, zzduVarZzc, zzed.zza(), zzdl.zza(), zzek.zzB(), zzduVarZzc.zzc() + (-1) != 1 ? zzch.zza() : null, zzdt.zza());
    }
}
