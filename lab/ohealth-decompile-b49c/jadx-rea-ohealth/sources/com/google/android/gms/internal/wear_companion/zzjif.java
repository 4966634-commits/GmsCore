package com.google.android.gms.internal.wear_companion;

import androidx.work.WorkInfo;
import java.io.IOException;
import java.util.Locale;

/* loaded from: classes3.dex */
final class zzjif extends zzjii {
    private final byte[] zza;
    private final int zzb;
    private int zzc;

    public zzjif(byte[] bArr, int i, int i2) {
        super(null);
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int i3 = i + i2;
        int length = bArr.length;
        if ((i | i2 | (length - i3)) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        this.zza = bArr;
        this.zzc = i;
        this.zzb = i3;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzJ(int i, int i2) throws IOException {
        zzs((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzK(int i, int i2) throws IOException {
        zzs(i << 3);
        zzr(i2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzL(int i, int i2) throws IOException {
        zzs(i << 3);
        zzs(i2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzM(int i, int i2) throws IOException {
        zzs((i << 3) | 5);
        zzt(i2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzN(int i, long j) throws IOException {
        zzs(i << 3);
        zzu(j);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii, com.google.android.gms.internal.wear_companion.zzjhm
    public final void zza(byte[] bArr, int i, int i2) throws IOException {
        zzw(bArr, i, i2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final int zzb() {
        return this.zzb - this.zzc;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzh(int i, long j) throws IOException {
        zzs((i << 3) | 1);
        zzv(j);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzi(int i, boolean z) throws IOException {
        zzs(i << 3);
        zzq(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzj(int i, String str) throws IOException {
        zzs((i << 3) | 2);
        zzx(str);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzk(int i, zzjhx zzjhxVar) throws IOException {
        zzs((i << 3) | 2);
        zzl(zzjhxVar);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzl(zzjhx zzjhxVar) throws IOException {
        zzs(zzjhxVar.zzc());
        zzjhxVar.zzk(this);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzm(byte[] bArr, int i, int i2) throws IOException {
        zzs(i2);
        zzw(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzn(int i, zzjlg zzjlgVar) throws IOException {
        zzs(11);
        zzL(2, i);
        zzs(26);
        zzp(zzjlgVar);
        zzs(12);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzo(int i, zzjhx zzjhxVar) throws IOException {
        zzs(11);
        zzL(2, i);
        zzk(3, zzjhxVar);
        zzs(12);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzp(zzjlg zzjlgVar) throws IOException {
        zzs(zzjlgVar.zzau());
        zzjlgVar.zzaL(this);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzq(byte b) throws IOException {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i = this.zzc;
        try {
            int i2 = i + 1;
            try {
                this.zza[i] = b;
                this.zzc = i2;
            } catch (IndexOutOfBoundsException e) {
                indexOutOfBoundsException = e;
                i = i2;
                throw new zzjig(i, this.zzb, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e2) {
            indexOutOfBoundsException = e2;
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzr(int i) throws IOException {
        if (i >= 0) {
            zzs(i);
        } else {
            zzu(i);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzs(int i) throws IOException {
        int i2;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i3 = this.zzc;
        while ((i & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
            try {
                i2 = i3 + 1;
                try {
                    this.zza[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    indexOutOfBoundsException = e;
                    i3 = i2;
                    throw new zzjig(i3, this.zzb, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                throw new zzjig(i3, this.zzb, 1, indexOutOfBoundsException);
            }
        }
        i2 = i3 + 1;
        this.zza[i3] = (byte) i;
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzt(int i) throws IOException {
        int i2 = this.zzc;
        try {
            byte[] bArr = this.zza;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.zzc = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzjig(i2, this.zzb, 4, e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzu(long j) throws IOException {
        int i;
        IndexOutOfBoundsException indexOutOfBoundsException;
        boolean z = zzjii.zzb;
        int i2 = this.zzc;
        if (!z || this.zzb - i2 < 10) {
            while ((j & (-128)) != 0) {
                try {
                    int i3 = i2 + 1;
                    try {
                        this.zza[i2] = (byte) (((int) j) | 128);
                        j >>>= 7;
                        i2 = i3;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i2 = i3;
                        throw new zzjig(i2, this.zzb, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                }
            }
            i = i2 + 1;
            try {
                this.zza[i2] = (byte) j;
            } catch (IndexOutOfBoundsException e3) {
                indexOutOfBoundsException = e3;
                i2 = i;
                throw new zzjig(i2, this.zzb, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j & (-128)) != 0) {
                zzjmz.zzp(this.zza, i2, (byte) (((int) j) | 128));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            zzjmz.zzp(this.zza, i2, (byte) j);
        }
        this.zzc = i;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzv(long j) throws IOException {
        int i = this.zzc;
        try {
            byte[] bArr = this.zza;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.zzc = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzjig(i, this.zzb, 8, e);
        }
    }

    public final void zzw(byte[] bArr, int i, int i2) throws IOException {
        try {
            System.arraycopy(bArr, i, this.zza, this.zzc, i2);
            this.zzc += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzjig(this.zzc, this.zzb, i2, e);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzx(String str) throws IOException {
        int i = this.zzc;
        try {
            int iZzA = zzjii.zzA(str.length() * 3);
            int iZzA2 = zzjii.zzA(str.length());
            if (iZzA2 != iZzA) {
                zzs(zzjne.zzb(str));
                byte[] bArr = this.zza;
                int i2 = this.zzc;
                this.zzc = zzjne.zzc(str, bArr, i2, this.zzb - i2);
                return;
            }
            int i3 = i + iZzA2;
            this.zzc = i3;
            int iZzc = zzjne.zzc(str, this.zza, i3, this.zzb - i3);
            this.zzc = i;
            zzs((iZzc - i) - iZzA2);
            this.zzc = iZzc;
        } catch (zzjnd e) {
            this.zzc = i;
            zzF(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzjig(e2);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjii
    public final void zzy() {
    }
}
