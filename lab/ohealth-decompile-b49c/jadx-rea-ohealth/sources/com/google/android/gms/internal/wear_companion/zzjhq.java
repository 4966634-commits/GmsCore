package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
final class zzjhq extends zzjhu {
    private final int zzc;
    private final int zzd;

    public zzjhq(byte[] bArr, int i, int i2) {
        super(bArr);
        zzjhx.zzw(i, i + i2, bArr.length);
        this.zzc = i;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhu, com.google.android.gms.internal.wear_companion.zzjhx
    public final byte zza(int i) {
        zzjhx.zzv(i, this.zzd);
        return ((zzjhu) this).zza[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhu, com.google.android.gms.internal.wear_companion.zzjhx
    public final byte zzb(int i) {
        return ((zzjhu) this).zza[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhu, com.google.android.gms.internal.wear_companion.zzjhx
    public final int zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhu
    public final int zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjhu, com.google.android.gms.internal.wear_companion.zzjhx
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(((zzjhu) this).zza, this.zzc + i, bArr, i2, i3);
    }
}
