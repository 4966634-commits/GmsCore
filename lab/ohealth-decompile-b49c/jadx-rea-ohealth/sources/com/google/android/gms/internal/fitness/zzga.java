package com.google.android.gms.internal.fitness;

import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes3.dex */
final class zzga extends zzgh {
    private final int zzuf;
    private final int zzug;

    public zzga(byte[] bArr, int i, int i2) {
        super(bArr);
        zzfx.zzc(i, i + i2, bArr.length);
        this.zzuf = i;
        this.zzug = i2;
    }

    @Override // com.google.android.gms.internal.fitness.zzgh, com.google.android.gms.internal.fitness.zzfx
    public final int size() {
        return this.zzug;
    }

    @Override // com.google.android.gms.internal.fitness.zzgh
    public final int zzay() {
        return this.zzuf;
    }

    @Override // com.google.android.gms.internal.fitness.zzgh, com.google.android.gms.internal.fitness.zzfx
    public final byte zzj(int i) {
        int size = size();
        if (((size - (i + 1)) | i) >= 0) {
            return this.zzui[this.zzuf + i];
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i);
        sb2.append(Consistents.SPLIT_DOS);
        sb2.append(size);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.fitness.zzgh, com.google.android.gms.internal.fitness.zzfx
    public final byte zzk(int i) {
        return this.zzui[this.zzuf + i];
    }
}
