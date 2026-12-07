package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
final class zzf extends zzk {
    private String zza;
    private byte zzb;
    private int zzc;
    private int zzd;

    public final zzk zza(String str) {
        this.zza = "";
        return this;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzk
    public final zzk zzb(boolean z) {
        this.zzb = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzk
    public final zzl zzc() {
        if (this.zzb == 1 && this.zza != null && this.zzc != 0 && this.zzd != 0) {
            return new zzg(this.zza, false, this.zzc, null, null, this.zzd, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" fileOwner");
        }
        if (this.zzb == 0) {
            sb.append(" hasDifferentDmaOwner");
        }
        if (this.zzc == 0) {
            sb.append(" fileChecks");
        }
        if (this.zzd == 0) {
            sb.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzk
    public final zzk zzd(int i) {
        this.zzc = i;
        return this;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzk
    public final zzk zze(int i) {
        this.zzd = 1;
        return this;
    }
}
