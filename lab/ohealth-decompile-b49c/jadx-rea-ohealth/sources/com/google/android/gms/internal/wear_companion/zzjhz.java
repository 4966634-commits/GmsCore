package com.google.android.gms.internal.wear_companion;

import androidx.work.WorkInfo;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.jvm.internal.ByteCompanionObject;

/* loaded from: classes3.dex */
final class zzjhz extends zzjib {
    private final Iterable zzg;
    private final Iterator zzh;
    private ByteBuffer zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private long zzo;
    private long zzp;
    private long zzq;

    public /* synthetic */ zzjhz(Iterable iterable, int i, boolean z, byte[] bArr) {
        super(null);
        this.zzl = Integer.MAX_VALUE;
        this.zzj = i;
        this.zzg = iterable;
        this.zzh = iterable.iterator();
        this.zzn = 0;
        if (i != 0) {
            zzP();
            return;
        }
        this.zzi = zzjkh.zze;
        this.zzo = 0L;
        this.zzp = 0L;
        this.zzq = 0L;
    }

    private final void zzO() throws zzjkj {
        if (!this.zzh.hasNext()) {
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        zzP();
    }

    private final void zzP() {
        ByteBuffer byteBuffer = (ByteBuffer) this.zzh.next();
        this.zzi = byteBuffer;
        this.zzn += (int) (this.zzo - this.zzp);
        long jPosition = byteBuffer.position();
        this.zzo = jPosition;
        this.zzp = jPosition;
        this.zzq = this.zzi.limit();
        long jZzs = zzjmz.zzs(this.zzi);
        this.zzo += jZzs;
        this.zzp += jZzs;
        this.zzq += jZzs;
    }

    private final void zzQ() {
        int i = this.zzj + this.zzk;
        this.zzj = i;
        int i2 = this.zzl;
        if (i <= i2) {
            this.zzk = 0;
            return;
        }
        int i3 = i - i2;
        this.zzk = i3;
        this.zzj = i - i3;
    }

    private final void zzR(byte[] bArr, int i, int i2) throws IOException {
        if (i2 > zzS()) {
            if (i2 > 0) {
                throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            return;
        }
        int i3 = i2;
        while (i3 > 0) {
            if (this.zzq - this.zzo == 0) {
                zzO();
            }
            int iMin = Math.min(i3, (int) (this.zzq - this.zzo));
            long j = iMin;
            zzjmz.zzq(this.zzo, bArr, i2 - i3, j);
            i3 -= iMin;
            this.zzo += j;
        }
    }

    private final int zzS() {
        return (int) (((this.zzj - this.zzn) - this.zzo) + this.zzp);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final void zzA(int i) {
        this.zzl = i;
        zzQ();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final boolean zzB() throws IOException {
        return (((long) this.zzn) + this.zzo) - this.zzp == ((long) this.zzj);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final int zzC() {
        return (int) ((this.zzn + this.zzo) - this.zzp);
    }

    public final byte zzD() throws IOException {
        if (this.zzq - this.zzo == 0) {
            zzO();
        }
        long j = this.zzo;
        this.zzo = 1 + j;
        return zzjmz.zzr(j);
    }

    public final void zzE(int i) throws IOException {
        if (i >= 0) {
            if (i <= ((this.zzj - this.zzn) - this.zzo) + this.zzp) {
                while (i > 0) {
                    if (this.zzq - this.zzo == 0) {
                        zzO();
                    }
                    int iMin = Math.min(i, (int) (this.zzq - this.zzo));
                    i -= iMin;
                    this.zzo += iMin;
                }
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
            this.zzm = 0;
            return 0;
        }
        int iZzu = zzu();
        this.zzm = iZzu;
        if ((iZzu >>> 3) != 0) {
            return iZzu;
        }
        throw new zzjkj("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final void zzb(int i) throws zzjkj {
        if (this.zzm != i) {
            throw new zzjkj("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final boolean zzc(int i) throws IOException {
        int i2 = i & 7;
        if (i2 == 0) {
            for (int i3 = 0; i3 < 10; i3++) {
                if (zzD() >= 0) {
                    return true;
                }
            }
            throw new zzjkj("CodedInputStream encountered a malformed varint.");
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
            long j = this.zzq;
            long j2 = this.zzo;
            long j3 = iZzu;
            if (j3 <= j - j2) {
                byte[] bArr = new byte[iZzu];
                zzjmz.zzq(j2, bArr, 0L, j3);
                String str = new String(bArr, zzjkh.zzb);
                this.zzo += j3;
                return str;
            }
        }
        if (iZzu > 0 && iZzu <= zzS()) {
            byte[] bArr2 = new byte[iZzu];
            zzR(bArr2, 0, iZzu);
            return new String(bArr2, zzjkh.zzb);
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
            long j = this.zzq;
            long j2 = this.zzo;
            long j3 = iZzu;
            if (j3 <= j - j2) {
                String strZzd = zzjne.zzd(this.zzi, (int) (j2 - this.zzp), iZzu);
                this.zzo += j3;
                return strZzd;
            }
        }
        if (iZzu >= 0 && iZzu <= zzS()) {
            byte[] bArr = new byte[iZzu];
            zzR(bArr, 0, iZzu);
            return zzjne.zze(bArr, 0, iZzu);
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
            long j = this.zzq;
            long j2 = this.zzo;
            long j3 = iZzu;
            if (j3 <= j - j2) {
                byte[] bArr = new byte[iZzu];
                zzjmz.zzq(j2, bArr, 0L, j3);
                this.zzo += j3;
                zzjhx zzjhxVar = zzjhx.zzb;
                return new zzjhu(bArr);
            }
        }
        if (iZzu > 0 && iZzu <= zzS()) {
            byte[] bArr2 = new byte[iZzu];
            zzR(bArr2, 0, iZzu);
            zzjhx zzjhxVar2 = zzjhx.zzb;
            return new zzjhu(bArr2);
        }
        if (iZzu == 0) {
            return zzjhx.zzb;
        }
        if (iZzu < 0) {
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
        long j = this.zzo;
        if (this.zzq != j) {
            long j2 = j + 1;
            byte bZzr = zzjmz.zzr(j);
            if (bZzr >= 0) {
                this.zzo++;
                return bZzr;
            }
            if (this.zzq - this.zzo >= 10) {
                long j3 = 2 + j;
                int iZzr = (zzjmz.zzr(j2) << 7) ^ bZzr;
                if (iZzr < 0) {
                    i = iZzr ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                } else {
                    long j4 = 3 + j;
                    int iZzr2 = (zzjmz.zzr(j3) << 14) ^ iZzr;
                    if (iZzr2 >= 0) {
                        i = iZzr2 ^ 16256;
                    } else {
                        long j5 = 4 + j;
                        int iZzr3 = iZzr2 ^ (zzjmz.zzr(j4) << 21);
                        if (iZzr3 < 0) {
                            i = (-2080896) ^ iZzr3;
                        } else {
                            j4 = 5 + j;
                            byte bZzr2 = zzjmz.zzr(j5);
                            int i2 = (iZzr3 ^ (bZzr2 << 28)) ^ 266354560;
                            if (bZzr2 < 0) {
                                j5 = 6 + j;
                                if (zzjmz.zzr(j4) < 0) {
                                    j4 = 7 + j;
                                    if (zzjmz.zzr(j5) < 0) {
                                        j5 = 8 + j;
                                        if (zzjmz.zzr(j4) < 0) {
                                            j4 = 9 + j;
                                            if (zzjmz.zzr(j5) < 0) {
                                                long j6 = j + 10;
                                                if (zzjmz.zzr(j4) >= 0) {
                                                    i = i2;
                                                    j3 = j6;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i2;
                            }
                            i = i2;
                        }
                        j3 = j5;
                    }
                    j3 = j4;
                }
                this.zzo = j3;
                return i;
            }
        }
        return (int) zzw();
    }

    public final long zzv() throws IOException {
        long j;
        long j2;
        long j3 = this.zzo;
        if (this.zzq != j3) {
            long j4 = j3 + 1;
            byte bZzr = zzjmz.zzr(j3);
            if (bZzr >= 0) {
                this.zzo++;
                return bZzr;
            }
            if (this.zzq - this.zzo >= 10) {
                long j5 = 2 + j3;
                int iZzr = (zzjmz.zzr(j4) << 7) ^ bZzr;
                if (iZzr < 0) {
                    j = iZzr ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                } else {
                    long j6 = 3 + j3;
                    int iZzr2 = (zzjmz.zzr(j5) << 14) ^ iZzr;
                    if (iZzr2 >= 0) {
                        j = iZzr2 ^ 16256;
                    } else {
                        long j7 = 4 + j3;
                        int iZzr3 = iZzr2 ^ (zzjmz.zzr(j6) << 21);
                        if (iZzr3 < 0) {
                            j = (-2080896) ^ iZzr3;
                            j5 = j7;
                        } else {
                            j6 = 5 + j3;
                            long jZzr = (zzjmz.zzr(j7) << 28) ^ iZzr3;
                            if (jZzr >= 0) {
                                j = 266354560 ^ jZzr;
                            } else {
                                long j8 = 6 + j3;
                                long jZzr2 = jZzr ^ (zzjmz.zzr(j6) << 35);
                                if (jZzr2 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    long j9 = 7 + j3;
                                    long jZzr3 = jZzr2 ^ (zzjmz.zzr(j8) << 42);
                                    if (jZzr3 >= 0) {
                                        j = 4363953127296L ^ jZzr3;
                                    } else {
                                        j8 = 8 + j3;
                                        jZzr2 = jZzr3 ^ (zzjmz.zzr(j9) << 49);
                                        if (jZzr2 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            j9 = 9 + j3;
                                            long jZzr4 = (jZzr2 ^ (zzjmz.zzr(j8) << 56)) ^ 71499008037633920L;
                                            if (jZzr4 < 0) {
                                                long j10 = j3 + 10;
                                                if (zzjmz.zzr(j9) >= 0) {
                                                    j5 = j10;
                                                    j = jZzr4;
                                                }
                                            } else {
                                                j = jZzr4;
                                            }
                                        }
                                    }
                                    j5 = j9;
                                }
                                j = j2 ^ jZzr2;
                                j5 = j8;
                            }
                        }
                    }
                    j5 = j6;
                }
                this.zzo = j5;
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
        long j = this.zzq;
        long j2 = this.zzo;
        if (j - j2 < 4) {
            int iZzD = zzD() & 255;
            int iZzD2 = (zzD() & 255) << 8;
            return ((zzD() & 255) << 24) | iZzD | iZzD2 | ((zzD() & 255) << 16);
        }
        this.zzo = 4 + j2;
        int iZzr = zzjmz.zzr(j2) & 255;
        int iZzr2 = (zzjmz.zzr(1 + j2) & 255) << 8;
        return iZzr | iZzr2 | ((zzjmz.zzr(2 + j2) & 255) << 16) | ((zzjmz.zzr(j2 + 3) & 255) << 24);
    }

    public final long zzy() throws IOException {
        long j = this.zzq;
        long j2 = this.zzo;
        if (j - j2 < 8) {
            return ((zzD() & 255) << 56) | (zzD() & 255) | ((zzD() & 255) << 8) | ((zzD() & 255) << 16) | ((zzD() & 255) << 24) | ((zzD() & 255) << 32) | ((zzD() & 255) << 40) | ((zzD() & 255) << 48);
        }
        this.zzo = 8 + j2;
        return (zzjmz.zzr(j2) & 255) | ((zzjmz.zzr(1 + j2) & 255) << 8) | ((zzjmz.zzr(2 + j2) & 255) << 16) | ((zzjmz.zzr(3 + j2) & 255) << 24) | ((zzjmz.zzr(j2 + 4) & 255) << 32) | ((zzjmz.zzr(j2 + 5) & 255) << 40) | ((zzjmz.zzr(6 + j2) & 255) << 48) | ((zzjmz.zzr(j2 + 7) & 255) << 56);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjib
    public final int zzz(int i) throws zzjkj {
        if (i < 0) {
            throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iZzC = i + zzC();
        int i2 = this.zzl;
        if (iZzC > i2) {
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzl = iZzC;
        zzQ();
        return i2;
    }
}
