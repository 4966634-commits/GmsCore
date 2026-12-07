package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdm extends zzber {
    private String zza;
    private int zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private String zzi;
    private String zzj;
    private byte zzk;

    @Override // com.google.android.gms.internal.wear_companion.zzber
    public final zzber zza(String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzber
    public final zzber zzb(int i) {
        this.zzb = i;
        this.zzk = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzber
    public final zzber zzc(String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzber
    public final zzber zzd(String str) {
        this.zzd = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzber
    public final zzber zze(String str) {
        this.zze = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzber
    public final zzber zzf(String str) {
        this.zzf = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzber
    public final zzber zzg(String str) {
        this.zzg = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzber
    public final zzber zzh(String str) {
        this.zzh = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzber
    public final zzber zzi(String str) {
        this.zzi = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzber
    public final zzber zzj(String str) {
        this.zzj = str;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzber
    public final zzbes zzk() {
        if (this.zzk == 1) {
            return new zzbdn(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi, this.zzj, null);
        }
        throw new IllegalStateException("Missing required properties: postalAddressType");
    }
}
