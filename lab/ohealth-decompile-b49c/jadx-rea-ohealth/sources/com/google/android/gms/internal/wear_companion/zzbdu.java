package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdu extends zzbez {
    private String zza;
    private int zzb;
    private String zzc;
    private byte zzd;

    @Override // com.google.android.gms.internal.wear_companion.zzbez
    public final zzbez zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbez
    public final zzbez zzb(int i) {
        this.zzb = i;
        this.zzd = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbez
    public final zzbez zzc(String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbez
    public final zzbfa zzd() {
        if (this.zzd == 1) {
            return new zzbdv(this.zza, this.zzb, this.zzc, null);
        }
        throw new IllegalStateException("Missing required properties: websiteType");
    }
}
