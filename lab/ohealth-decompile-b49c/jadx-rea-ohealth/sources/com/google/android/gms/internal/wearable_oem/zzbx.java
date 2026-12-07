package com.google.android.gms.internal.wearable_oem;

import androidx.work.WorkInfo;
import java.io.IOException;
import java.util.Locale;

/* loaded from: classes3.dex */
final class zzbx extends zzbz {
    private final byte[] zzc;
    private final int zzd;
    private int zze;

    public zzbx(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
        }
        this.zzc = bArr;
        this.zze = 0;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zza(int i, int i2) throws IOException {
        zzn((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzb(int i, int i2) throws IOException {
        zzn(i << 3);
        zzm(i2);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzc(int i, int i2) throws IOException {
        zzn(i << 3);
        zzn(i2);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzd(int i, int i2) throws IOException {
        zzn((i << 3) | 5);
        zzo(i2);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zze(int i, long j) throws IOException {
        zzn(i << 3);
        zzp(j);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzf(int i, long j) throws IOException {
        zzn((i << 3) | 1);
        zzq(j);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzg(int i, boolean z) throws IOException {
        zzn(i << 3);
        zzl(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzh(int i, String str) throws IOException {
        zzn((i << 3) | 2);
        zzt(str);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzi(int i, zzbu zzbuVar) throws IOException {
        zzn((i << 3) | 2);
        zzn(zzbuVar.zzc());
        zzbuVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzj(int i, zzdx zzdxVar) throws IOException {
        zzn(11);
        zzc(2, i);
        zzn(26);
        zzn(zzdxVar.zzT());
        zzdxVar.zzS(this);
        zzn(12);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzk(int i, zzbu zzbuVar) throws IOException {
        zzn(11);
        zzc(2, i);
        zzi(3, zzbuVar);
        zzn(12);
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzl(byte b) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i = this.zze;
        try {
            int i2 = i + 1;
            try {
                this.zzc[i] = b;
                this.zze = i2;
            } catch (IndexOutOfBoundsException e) {
                indexOutOfBoundsException = e;
                i = i2;
                throw new zzby(i, this.zzd, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e2) {
            indexOutOfBoundsException = e2;
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzm(int i) throws IOException {
        if (i >= 0) {
            zzn(i);
        } else {
            zzp(i);
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzn(int i) throws IOException {
        int i2;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i3 = this.zze;
        while ((i & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
            try {
                i2 = i3 + 1;
                try {
                    this.zzc[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    indexOutOfBoundsException = e;
                    i3 = i2;
                    throw new zzby(i3, this.zzd, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                throw new zzby(i3, this.zzd, 1, indexOutOfBoundsException);
            }
        }
        i2 = i3 + 1;
        this.zzc[i3] = (byte) i;
        this.zze = i2;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzo(int i) throws IOException {
        int i2 = this.zze;
        try {
            byte[] bArr = this.zzc;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.zze = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzby(i2, this.zzd, 4, e);
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzp(long j) throws IOException {
        int i;
        IndexOutOfBoundsException indexOutOfBoundsException;
        boolean z = zzbz.zzd;
        int i2 = this.zze;
        if (!z || this.zzd - i2 < 10) {
            while ((j & (-128)) != 0) {
                try {
                    int i3 = i2 + 1;
                    try {
                        this.zzc[i2] = (byte) (((int) j) | 128);
                        j >>>= 7;
                        i2 = i3;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i2 = i3;
                        throw new zzby(i2, this.zzd, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                }
            }
            i = i2 + 1;
            try {
                this.zzc[i2] = (byte) j;
            } catch (IndexOutOfBoundsException e3) {
                indexOutOfBoundsException = e3;
                i2 = i;
                throw new zzby(i2, this.zzd, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j & (-128)) != 0) {
                zzfa.zzp(this.zzc, i2, (byte) (((int) j) | 128));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            zzfa.zzp(this.zzc, i2, (byte) j);
        }
        this.zze = i;
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzq(long j) throws IOException {
        int i = this.zze;
        try {
            byte[] bArr = this.zzc;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.zze = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzby(i, this.zzd, 8, e);
        }
    }

    public final void zzr(byte[] bArr, int i, int i2) throws IOException {
        try {
            System.arraycopy(bArr, 0, this.zzc, this.zze, i2);
            this.zze += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzby(this.zze, this.zzd, i2, e);
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final void zzs(byte[] bArr, int i, int i2) throws IOException {
        zzr(bArr, 0, i2);
    }

    public final void zzt(String str) throws IOException {
        int i = this.zze;
        try {
            int iZzv = zzbz.zzv(str.length() * 3);
            int iZzv2 = zzbz.zzv(str.length());
            if (iZzv2 != iZzv) {
                zzn(zzfd.zzb(str));
                byte[] bArr = this.zzc;
                int i2 = this.zze;
                this.zze = zzfd.zzc(str, bArr, i2, this.zzd - i2);
                return;
            }
            int i3 = i + iZzv2;
            this.zze = i3;
            int iZzc = zzfd.zzc(str, this.zzc, i3, this.zzd - i3);
            this.zze = i;
            zzn((iZzc - i) - iZzv2);
            this.zze = iZzc;
        } catch (zzfc e) {
            this.zze = i;
            zzz(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzby(e2);
        }
    }

    @Override // com.google.android.gms.internal.wearable_oem.zzbz
    public final int zzu() {
        return this.zzd - this.zze;
    }
}
