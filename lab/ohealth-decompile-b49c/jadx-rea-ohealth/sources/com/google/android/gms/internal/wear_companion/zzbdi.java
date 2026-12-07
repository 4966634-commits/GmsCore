package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzbdi extends zzben {
    private byte[] zza;
    private long zzb;
    private byte zzc;

    @Override // com.google.android.gms.internal.wear_companion.zzben
    public final zzben zza(byte[] bArr) {
        this.zza = bArr;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzben
    public final zzben zzb(long j) {
        this.zzb = j;
        this.zzc = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzben
    public final zzbeo zzc() {
        if (this.zzc == 1) {
            return new zzbdj(this.zza, this.zzb, null);
        }
        throw new IllegalStateException("Missing required properties: displayPhotoId");
    }
}
