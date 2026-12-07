package com.google.android.gms.internal.wearable_oem;

import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes3.dex */
final class zzbq extends zzbt {
    private final int zzc;

    public zzbq(byte[] bArr, int i, int i2) {
        super(bArr);
        zzbu.zzl(0, i2, bArr.length);
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbt, com.google.android.gms.internal.wearable_oem.zzbu
    public final byte zza(int i) {
        int i2 = this.zzc;
        if (((i2 - (i + 1)) | i) >= 0) {
            return ((zzbt) this).zza[i];
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 11);
            sb.append("Index < 0: ");
            sb.append(i);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 18 + String.valueOf(i2).length());
        sb2.append("Index > length: ");
        sb2.append(i);
        sb2.append(Consistents.SPLIT_DOS);
        sb2.append(i2);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbt, com.google.android.gms.internal.wearable_oem.zzbu
    public final byte zzb(int i) {
        return ((zzbt) this).zza[i];
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbt, com.google.android.gms.internal.wearable_oem.zzbu
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbt
    public final int zzd() {
        return 0;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbt, com.google.android.gms.internal.wearable_oem.zzbu
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(((zzbt) this).zza, 0, bArr, 0, i3);
    }
}
