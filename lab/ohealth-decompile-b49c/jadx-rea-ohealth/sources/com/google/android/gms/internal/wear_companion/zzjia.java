package com.google.android.gms.internal.wear_companion;

import androidx.work.WorkInfo;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

/* loaded from: classes3.dex */
final class zzjia extends zzjib {
    private final InputStream zzg;
    private final byte[] zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;

    public /* synthetic */ zzjia(InputStream inputStream, int i, byte[] bArr) {
        super(null);
        this.zzn = Integer.MAX_VALUE;
        byte[] bArr2 = zzjkh.zzd;
        this.zzg = inputStream;
        this.zzh = new byte[4096];
        this.zzi = 0;
        this.zzk = 0;
        this.zzm = 0;
    }

    private final void zzO() {
        int i = this.zzi + this.zzj;
        this.zzi = i;
        int i2 = this.zzm + i;
        int i3 = this.zzn;
        if (i2 <= i3) {
            this.zzj = 0;
            return;
        }
        int i4 = i2 - i3;
        this.zzj = i4;
        this.zzi = i - i4;
    }

    private final void zzP(int i) throws IOException {
        if (zzQ(i)) {
            return;
        }
        if (i <= (this.zzd - this.zzm) - this.zzk) {
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzjkj("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    private final boolean zzQ(int i) throws IOException {
        int i2 = this.zzk;
        int i3 = i2 + i;
        int i4 = this.zzi;
        if (i3 <= i4) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 66);
            sb.append("refillBuffer() called when ");
            sb.append(i);
            sb.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb.toString());
        }
        int i5 = this.zzd;
        int i6 = this.zzm;
        if (i > (i5 - i6) - i2 || i6 + i2 + i > this.zzn) {
            return false;
        }
        if (i2 > 0) {
            if (i4 > i2) {
                byte[] bArr = this.zzh;
                System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
            }
            i6 = this.zzm + i2;
            this.zzm = i6;
            i4 = this.zzi - i2;
            this.zzi = i4;
            this.zzk = 0;
        }
        try {
            int i7 = this.zzg.read(this.zzh, i4, Math.min(4096 - i4, (this.zzd - i6) - i4));
            if (i7 != 0 && i7 >= -1 && i7 <= 4096) {
                if (i7 <= 0) {
                    return false;
                }
                this.zzi += i7;
                zzO();
                return this.zzi >= i || zzQ(i);
            }
            String strValueOf = String.valueOf(this.zzg.getClass());
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39 + String.valueOf(i7).length() + 41);
            sb2.append(strValueOf);
            sb2.append("#read(byte[]) returned invalid result: ");
            sb2.append(i7);
            sb2.append("\nThe InputStream implementation is buggy.");
            throw new IllegalStateException(sb2.toString());
        } catch (zzjkj e) {
            e.zzb();
            throw e;
        }
    }

    private final byte[] zzR(int i, boolean z) throws IOException {
        byte[] bArrZzS = zzS(i);
        if (bArrZzS != null) {
            return bArrZzS;
        }
        int i2 = this.zzk;
        int i3 = this.zzi;
        int i4 = i3 - i2;
        this.zzm += i3;
        this.zzk = 0;
        this.zzi = 0;
        List<byte[]> listZzT = zzT(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.zzh, i2, bArr, 0, i4);
        for (byte[] bArr2 : listZzT) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    private final byte[] zzS(int i) throws IOException {
        if (i == 0) {
            return zzjkh.zzd;
        }
        int i2 = this.zzm;
        int i3 = this.zzk;
        int i4 = i2 + i3 + i;
        if (i4 - this.zzd > 0) {
            throw new zzjkj("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i5 = this.zzn;
        if (i4 > i5) {
            zzE((i5 - i2) - i3);
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i6 = this.zzi - i3;
        int i7 = i - i6;
        if (i7 >= 4096) {
            try {
                if (i7 > this.zzg.available()) {
                    return null;
                }
            } catch (zzjkj e) {
                e.zzb();
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.zzh, this.zzk, bArr, 0, i6);
        this.zzm += this.zzi;
        this.zzk = 0;
        this.zzi = 0;
        while (i6 < i) {
            try {
                int i8 = this.zzg.read(bArr, i6, i - i6);
                if (i8 == -1) {
                    throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.zzm += i8;
                i6 += i8;
            } catch (zzjkj e2) {
                e2.zzb();
                throw e2;
            }
        }
        return bArr;
    }

    private final List zzT(int i) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int iMin = Math.min(i, 4096);
            byte[] bArr = new byte[iMin];
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = this.zzg.read(bArr, i2, iMin - i2);
                if (i3 == -1) {
                    throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.zzm += i3;
                i2 += i3;
            }
            i -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final void zzA(int i) {
        this.zzn = i;
        zzO();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final boolean zzB() throws IOException {
        return this.zzk == this.zzi && !zzQ(1);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final int zzC() {
        return this.zzm + this.zzk;
    }

    public final byte zzD() throws IOException {
        if (this.zzk == this.zzi) {
            zzP(1);
        }
        byte[] bArr = this.zzh;
        int i = this.zzk;
        this.zzk = i + 1;
        return bArr[i];
    }

    public final void zzE(int i) throws IOException {
        int i2 = this.zzi;
        int i3 = this.zzk;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.zzk = i3 + i;
            return;
        }
        if (i < 0) {
            throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i5 = this.zzm;
        int i6 = i5 + i3;
        int i7 = this.zzn;
        if (i6 + i > i7) {
            zzE((i7 - i5) - i3);
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzm = i6;
        this.zzi = 0;
        this.zzk = 0;
        while (i4 < i) {
            try {
                long j = i - i4;
                try {
                    long jSkip = this.zzg.skip(j);
                    if (jSkip < 0 || jSkip > j) {
                        String strValueOf = String.valueOf(this.zzg.getClass());
                        StringBuilder sb = new StringBuilder(strValueOf.length() + 31 + String.valueOf(jSkip).length() + 41);
                        sb.append(strValueOf);
                        sb.append("#skip returned invalid result: ");
                        sb.append(jSkip);
                        sb.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb.toString());
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i4 += (int) jSkip;
                    }
                } catch (zzjkj e) {
                    e.zzb();
                    throw e;
                }
            } catch (Throwable th) {
                this.zzm += i4;
                zzO();
                throw th;
            }
        }
        this.zzm += i4;
        zzO();
        if (i4 >= i) {
            return;
        }
        int i8 = this.zzi;
        int i9 = i8 - this.zzk;
        this.zzk = i8;
        zzP(1);
        while (true) {
            int i10 = i - i9;
            int i11 = this.zzi;
            if (i10 <= i11) {
                this.zzk = i10;
                return;
            } else {
                i9 += i11;
                this.zzk = i11;
                zzP(1);
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final int zza() throws IOException {
        if (zzB()) {
            this.zzl = 0;
            return 0;
        }
        int iZzu = zzu();
        this.zzl = iZzu;
        if ((iZzu >>> 3) != 0) {
            return iZzu;
        }
        throw new zzjkj("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final void zzb(int i) throws zzjkj {
        if (this.zzl != i) {
            throw new zzjkj("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final boolean zzc(int i) throws IOException {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 == 0) {
            if (this.zzi - this.zzk < 10) {
                while (i3 < 10) {
                    if (zzD() < 0) {
                        i3++;
                    }
                }
                throw new zzjkj("CodedInputStream encountered a malformed varint.");
            }
            while (i3 < 10) {
                byte[] bArr = this.zzh;
                int i4 = this.zzk;
                this.zzk = i4 + 1;
                if (bArr[i4] < 0) {
                    i3++;
                }
            }
            throw new zzjkj("CodedInputStream encountered a malformed varint.");
            return true;
        }
        if (i2 == 1) {
            zzE(8);
            return true;
        }
        if (i2 == 2) {
            zzE(zzu());
            return true;
        }
        if (i2 == 3) {
            zzK();
            zzb(((i >>> 3) << 3) | 4);
            return true;
        }
        if (i2 == 4) {
            zzJ();
            return false;
        }
        if (i2 != 5) {
            throw new zzjki("Protocol message tag had invalid wire type.");
        }
        zzE(4);
        return true;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final double zzd() throws IOException {
        return Double.longBitsToDouble(zzy());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final float zze() throws IOException {
        return Float.intBitsToFloat(zzx());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final long zzf() throws IOException {
        return zzv();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final long zzg() throws IOException {
        return zzv();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final int zzh() throws IOException {
        return zzu();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final long zzi() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final int zzj() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final boolean zzk() throws IOException {
        return zzv() != 0;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final String zzl() throws IOException {
        int iZzu = zzu();
        if (iZzu > 0) {
            int i = this.zzi;
            int i2 = this.zzk;
            if (iZzu <= i - i2) {
                String str = new String(this.zzh, i2, iZzu, zzjkh.zzb);
                this.zzk += iZzu;
                return str;
            }
        }
        if (iZzu == 0) {
            return "";
        }
        if (iZzu < 0) {
            throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (iZzu > this.zzi) {
            return new String(zzR(iZzu, false), zzjkh.zzb);
        }
        zzP(iZzu);
        String str2 = new String(this.zzh, this.zzk, iZzu, zzjkh.zzb);
        this.zzk += iZzu;
        return str2;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final String zzm() throws IOException {
        byte[] bArrZzR;
        int iZzu = zzu();
        int i = this.zzk;
        int i2 = this.zzi;
        if (iZzu <= i2 - i && iZzu > 0) {
            bArrZzR = this.zzh;
            this.zzk = i + iZzu;
        } else {
            if (iZzu == 0) {
                return "";
            }
            if (iZzu < 0) {
                throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i = 0;
            if (iZzu <= i2) {
                zzP(iZzu);
                bArrZzR = this.zzh;
                this.zzk = iZzu;
            } else {
                bArrZzR = zzR(iZzu, false);
            }
        }
        return zzjne.zze(bArrZzR, i, iZzu);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final zzjhx zzn() throws IOException {
        int iZzu = zzu();
        int i = this.zzi;
        int i2 = this.zzk;
        if (iZzu <= i - i2 && iZzu > 0) {
            zzjhx zzjhxVarZzp = zzjhx.zzp(this.zzh, i2, iZzu);
            this.zzk += iZzu;
            return zzjhxVarZzp;
        }
        if (iZzu == 0) {
            return zzjhx.zzb;
        }
        if (iZzu < 0) {
            throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrZzS = zzS(iZzu);
        if (bArrZzS != null) {
            return zzjhx.zzp(bArrZzS, 0, bArrZzS.length);
        }
        int i3 = this.zzk;
        int i4 = this.zzi;
        int i5 = i4 - i3;
        this.zzm += i4;
        this.zzk = 0;
        this.zzi = 0;
        List<byte[]> listZzT = zzT(iZzu - i5);
        byte[] bArr = new byte[iZzu];
        System.arraycopy(this.zzh, i3, bArr, 0, i5);
        for (byte[] bArr2 : listZzT) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i5, length);
            i5 += length;
        }
        zzjhx zzjhxVar = zzjhx.zzb;
        return new zzjhu(bArr);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final int zzo() throws IOException {
        return zzu();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final int zzp() throws IOException {
        return zzu();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final int zzq() throws IOException {
        return zzx();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final long zzr() throws IOException {
        return zzy();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final int zzs() throws IOException {
        return zzjib.zzM(zzu());
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final long zzt() throws IOException {
        return zzjib.zzN(zzv());
    }

    public final int zzu() throws IOException {
        int i;
        int i2 = this.zzk;
        int i3 = this.zzi;
        if (i3 != i2) {
            byte[] bArr = this.zzh;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.zzk = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.zzk = i5;
                return i;
            }
        }
        return (int) zzw();
    }

    public final long zzv() throws IOException {
        long j;
        long j2;
        int i = this.zzk;
        int i2 = this.zzi;
        if (i2 != i) {
            byte[] bArr = this.zzh;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.zzk = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            long j3 = (-2080896) ^ i9;
                            i4 = i8;
                            j = j3;
                        } else {
                            i6 = i + 5;
                            long j4 = (bArr[i8] << 28) ^ i9;
                            if (j4 >= 0) {
                                j = j4 ^ 266354560;
                            } else {
                                i4 = i + 6;
                                long j5 = (bArr[i6] << 35) ^ j4;
                                if (j5 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    int i10 = i + 7;
                                    long j6 = j5 ^ (bArr[i4] << 42);
                                    if (j6 >= 0) {
                                        j = j6 ^ 4363953127296L;
                                    } else {
                                        i4 = i + 8;
                                        j5 = j6 ^ (bArr[i10] << 49);
                                        if (j5 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i10 = i + 9;
                                            long j7 = (j5 ^ (bArr[i4] << 56)) ^ 71499008037633920L;
                                            if (j7 < 0) {
                                                i4 = i + 10;
                                                if (bArr[i10] >= 0) {
                                                    j = j7;
                                                }
                                            } else {
                                                j = j7;
                                            }
                                        }
                                    }
                                    i4 = i10;
                                }
                                j = j5 ^ j2;
                            }
                        }
                    }
                    i4 = i6;
                }
                this.zzk = i4;
                return j;
            }
        }
        return zzw();
    }

    public final long zzw() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            j |= (r3 & 127) << i;
            if ((zzD() & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw new zzjkj("CodedInputStream encountered a malformed varint.");
    }

    public final int zzx() throws IOException {
        int i = this.zzk;
        if (this.zzi - i < 4) {
            zzP(4);
            i = this.zzk;
        }
        byte[] bArr = this.zzh;
        this.zzk = i + 4;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public final long zzy() throws IOException {
        int i = this.zzk;
        if (this.zzi - i < 8) {
            zzP(8);
            i = this.zzk;
        }
        byte[] bArr = this.zzh;
        this.zzk = i + 8;
        long j = bArr[i];
        long j2 = bArr[i + 2];
        long j3 = bArr[i + 3];
        return ((bArr[i + 6] & 255) << 48) | (j & 255) | ((bArr[i + 1] & 255) << 8) | ((j2 & 255) << 16) | ((j3 & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 7] & 255) << 56);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final int zzz(int i) throws zzjkj {
        if (i < 0) {
            throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i2 = i + this.zzm + this.zzk;
        if (i2 < 0) {
            throw new zzjkj("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i3 = this.zzn;
        if (i2 > i3) {
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzn = i2;
        zzO();
        return i3;
    }
}
