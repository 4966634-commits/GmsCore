package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdg extends zzbel {
    private int zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private byte zze;

    @Override // com.google.android.gms.internal.wear_companion.zzbel
    public final zzbel zza(int i) {
        this.zza = i;
        this.zze = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbel
    public final zzbel zzb(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbel
    public final zzbel zzc(String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbel
    public final zzbel zzd(String str) {
        this.zzd = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzbel
    public final zzbem zze() {
        if (this.zze == 1) {
            return new zzbdh(this.zza, this.zzb, this.zzc, this.zzd, null);
        }
        throw new IllegalStateException("Missing required properties: phoneType");
    }
}
