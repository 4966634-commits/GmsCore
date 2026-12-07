package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbcu extends zzbdz {
    private int zza;
    private String zzb;
    private String zzc;
    private byte zzd;

    @Override // com.google.android.gms.internal.wear_companion.zzbdz
    public final zzbdz zza(int i) {
        this.zza = i;
        this.zzd = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdz
    public final zzbdz zzb(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdz
    public final zzbdz zzc(String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbdz
    public final zzbea zzd() {
        if (this.zzd == 1) {
            return new zzbcv(this.zza, this.zzb, this.zzc, null);
        }
        throw new IllegalStateException("Missing required properties: emailType");
    }
}
