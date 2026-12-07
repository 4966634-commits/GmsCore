package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdq extends zzbev {
    private String zza;
    private int zzb;
    private String zzc;
    private byte zzd;

    @Override // com.google.android.gms.internal.wear_companion.zzbev
    public final zzbev zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbev
    public final zzbev zzb(int i) {
        this.zzb = i;
        this.zzd = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbev
    public final zzbev zzc(String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbev
    public final zzbew zzd() {
        if (this.zzd == 1) {
            return new zzbdr(this.zza, this.zzb, this.zzc, null);
        }
        throw new IllegalStateException("Missing required properties: sipAddressType");
    }
}
