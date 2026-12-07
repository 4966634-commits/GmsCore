package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public class zzffy {
    private final byte[] zza;
    private int zzb = 0;

    public zzffy(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("The length must be greater then 0.");
        }
        this.zza = new byte[i];
    }

    public void zza(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("The item must be not null.");
        }
        int i = this.zzb;
        int length = bArr.length;
        int i2 = i + length;
        byte[] bArr2 = this.zza;
        if (i2 > bArr2.length) {
            throw new IllegalStateException("The buffer is overflowed.");
        }
        if (length > 0) {
            System.arraycopy(bArr, 0, bArr2, i, length);
            this.zzb += length;
        }
    }

    public byte[] zzb() {
        byte[] bArr = this.zza;
        if (this.zzb == bArr.length) {
            return bArr;
        }
        throw new IllegalStateException("The result is not completed yet.");
    }
}
