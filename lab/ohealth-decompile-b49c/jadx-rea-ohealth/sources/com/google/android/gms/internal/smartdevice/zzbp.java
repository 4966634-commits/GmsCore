package com.google.android.gms.internal.smartdevice;

import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes3.dex */
final class zzbp extends zzbs {
    private final int zzc;

    public zzbp(byte[] bArr, int i, int i2) {
        super(bArr);
        zzbu.zzh(0, i2, bArr.length);
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbs, com.google.android.gms.internal.smartdevice.zzbu
    public final byte zza(int i) {
        int i2 = this.zzc;
        if (((i2 - (i + 1)) | i) >= 0) {
            return ((zzbs) this).zza[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + Consistents.SPLIT_DOS + i2);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbs, com.google.android.gms.internal.smartdevice.zzbu
    public final byte zzb(int i) {
        return ((zzbs) this).zza[i];
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbs
    public final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbs, com.google.android.gms.internal.smartdevice.zzbu
    public final int zzd() {
        return this.zzc;
    }
}
