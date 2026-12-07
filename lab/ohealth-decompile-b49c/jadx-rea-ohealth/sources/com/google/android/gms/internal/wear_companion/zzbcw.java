package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbcw extends zzbeb {
    private String zza;
    private int zzb;
    private String zzc;
    private byte zzd;

    @Override // com.google.android.gms.internal.wear_companion.zzbeb
    public final zzbeb zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeb
    public final zzbeb zzb(int i) {
        this.zzb = i;
        this.zzd = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeb
    public final zzbeb zzc(String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbeb
    public final zzbec zzd() {
        if (this.zzd == 1) {
            return new zzbcx(this.zza, this.zzb, this.zzc, null);
        }
        throw new IllegalStateException("Missing required properties: type");
    }
}
