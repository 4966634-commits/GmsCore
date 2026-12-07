package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbde extends zzbej {
    private String zza;
    private int zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private byte zzg;

    @Override // com.google.android.gms.internal.wear_companion.zzbej
    public final zzbej zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbej
    public final zzbej zzb(int i) {
        this.zzb = i;
        this.zzg = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbej
    public final zzbej zzc(String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbej
    public final zzbej zzd(String str) {
        this.zzd = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbej
    public final zzbej zze(String str) {
        this.zze = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbej
    public final zzbej zzf(String str) {
        this.zzf = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbej
    public final zzbek zzg() {
        if (this.zzg == 1) {
            return new zzbdf(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null);
        }
        throw new IllegalStateException("Missing required properties: type");
    }
}
