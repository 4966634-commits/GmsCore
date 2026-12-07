package com.google.android.gms.internal.wearable_oem;

/* loaded from: classes3.dex */
final class zzbv extends zzbw {
    private int zzb;
    private int zzc;
    private int zzd;

    public /* synthetic */ zzbv(byte[] bArr, int i, int i2, boolean z, byte[] bArr2) {
        super(null);
        this.zzd = Integer.MAX_VALUE;
        this.zzb = 0;
    }

    public final int zza(int i) throws zzdd {
        int i2 = this.zzd;
        this.zzd = 0;
        int i3 = this.zzb + this.zzc;
        this.zzb = i3;
        if (i3 <= 0) {
            this.zzc = 0;
            return i2;
        }
        this.zzc = i3;
        this.zzb = 0;
        return i2;
    }
}
