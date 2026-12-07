package com.google.android.gms.internal.wear_companion;

import androidx.work.WorkInfo;
import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.ByteCompanionObject;

/* loaded from: classes3.dex */
final class zzjhy extends zzjib {
    private final byte[] zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private final int zzk;
    private int zzl;
    private int zzm;

    public /* synthetic */ zzjhy(byte[] bArr, int i, int i2, boolean z, byte[] bArr2) {
        super(null);
        this.zzm = Integer.MAX_VALUE;
        this.zzg = bArr;
        this.zzh = i2 + i;
        this.zzj = i;
        this.zzk = i;
    }

    private final void zzO() {
        int i = this.zzh + this.zzi;
        this.zzh = i;
        int i2 = i - this.zzk;
        int i3 = this.zzm;
        if (i2 <= i3) {
            this.zzi = 0;
            return;
        }
        int i4 = i2 - i3;
        this.zzi = i4;
        this.zzh = i - i4;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final void zzA(int i) {
        this.zzm = i;
        zzO();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final boolean zzB() throws IOException {
        return this.zzj == this.zzh;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final int zzC() {
        return this.zzj - this.zzk;
    }

    public final byte zzD() throws IOException {
        int i = this.zzj;
        if (i == this.zzh) {
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.zzg;
        this.zzj = i + 1;
        return bArr[i];
    }

    public final void zzE(int i) throws IOException {
        if (i >= 0) {
            int i2 = this.zzh;
            int i3 = this.zzj;
            if (i <= i2 - i3) {
                this.zzj = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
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
            if (this.zzh - this.zzj < 10) {
                while (i3 < 10) {
                    if (zzD() < 0) {
                        i3++;
                    }
                }
                throw new zzjkj("CodedInputStream encountered a malformed varint.");
            }
            while (i3 < 10) {
                byte[] bArr = this.zzg;
                int i4 = this.zzj;
                this.zzj = i4 + 1;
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
            int i = this.zzh;
            int i2 = this.zzj;
            if (iZzu <= i - i2) {
                String str = new String(this.zzg, i2, iZzu, zzjkh.zzb);
                this.zzj += iZzu;
                return str;
            }
        }
        if (iZzu == 0) {
            return "";
        }
        if (iZzu < 0) {
            throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final String zzm() throws IOException {
        int iZzu = zzu();
        if (iZzu > 0) {
            int i = this.zzh;
            int i2 = this.zzj;
            if (iZzu <= i - i2) {
                String strZze = zzjne.zze(this.zzg, i2, iZzu);
                this.zzj += iZzu;
                return strZze;
            }
        }
        if (iZzu == 0) {
            return "";
        }
        if (iZzu <= 0) {
            throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final zzjhx zzn() throws IOException {
        int iZzu = zzu();
        if (iZzu > 0) {
            int i = this.zzh;
            int i2 = this.zzj;
            if (iZzu <= i - i2) {
                zzjhx zzjhxVarZzp = zzjhx.zzp(this.zzg, i2, iZzu);
                this.zzj += iZzu;
                return zzjhxVarZzp;
            }
        }
        if (iZzu == 0) {
            return zzjhx.zzb;
        }
        if (iZzu > 0) {
            int i3 = this.zzh;
            int i4 = this.zzj;
            if (iZzu <= i3 - i4) {
                int i5 = iZzu + i4;
                this.zzj = i5;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(this.zzg, i4, i5);
                zzjhx zzjhxVar = zzjhx.zzb;
                return new zzjhu(bArrCopyOfRange);
            }
        }
        if (iZzu <= 0) {
            throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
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
        int i2 = this.zzj;
        int i3 = this.zzh;
        if (i3 != i2) {
            byte[] bArr = this.zzg;
            int i4 = i2 + 1;
            byte b = bArr[i2];
            if (b >= 0) {
                this.zzj = i4;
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
                this.zzj = i5;
                return i;
            }
        }
        return (int) zzw();
    }

    public final long zzv() throws IOException {
        long j;
        long j2;
        int i = this.zzj;
        int i2 = this.zzh;
        if (i2 != i) {
            byte[] bArr = this.zzg;
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.zzj = i3;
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
                this.zzj = i4;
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
        int i = this.zzj;
        if (this.zzh - i < 4) {
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.zzg;
        this.zzj = i + 4;
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24);
    }

    public final long zzy() throws IOException {
        int i = this.zzj;
        if (this.zzh - i < 8) {
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = this.zzg;
        this.zzj = i + 8;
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
        int i2 = i + (this.zzj - this.zzk);
        if (i2 < 0) {
            throw new zzjkj("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i3 = this.zzm;
        if (i2 > i3) {
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzm = i2;
        zzO();
        return i3;
    }
}
