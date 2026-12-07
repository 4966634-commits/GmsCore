package com.google.android.gms.internal.smartdevice;

import androidx.work.WorkInfo;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.ByteCompanionObject;

/* loaded from: classes3.dex */
final class zzbx extends zzbz {
    private final ByteBuffer zze;
    private final long zzf;
    private long zzg;
    private long zzh;
    private final long zzi;
    private int zzj;
    private int zzk;
    private int zzl;

    public /* synthetic */ zzbx(ByteBuffer byteBuffer, boolean z, zzby zzbyVar) {
        super(null);
        this.zzl = Integer.MAX_VALUE;
        this.zze = byteBuffer;
        long jZze = zzev.zze(byteBuffer);
        this.zzf = jZze;
        this.zzg = byteBuffer.limit() + jZze;
        long jPosition = jZze + byteBuffer.position();
        this.zzh = jPosition;
        this.zzi = jPosition;
    }

    private final int zzC() {
        return (int) (this.zzg - this.zzh);
    }

    private final void zzI() {
        long j = this.zzg + this.zzj;
        this.zzg = j;
        int i = (int) (j - this.zzi);
        int i2 = this.zzl;
        if (i <= i2) {
            this.zzj = 0;
            return;
        }
        int i3 = i - i2;
        this.zzj = i3;
        this.zzg = j - i3;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final boolean zzA() throws IOException {
        return this.zzh == this.zzg;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final boolean zzB() throws IOException {
        return zzq() != 0;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final double zza() throws IOException {
        return Double.longBitsToDouble(zzp());
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final float zzb() throws IOException {
        return Float.intBitsToFloat(zzh());
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final int zzc() {
        return (int) (this.zzh - this.zzi);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final int zzd(int i) throws zzcx {
        if (i < 0) {
            throw new zzcx("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int iZzc = i + zzc();
        int i2 = this.zzl;
        if (iZzc > i2) {
            throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzl = iZzc;
        zzI();
        return i2;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final int zze() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final int zzf() throws IOException {
        return zzh();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final int zzg() throws IOException {
        return zzi();
    }

    public final int zzh() throws IOException {
        long j = this.zzh;
        if (this.zzg - j < 4) {
            throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzh = 4 + j;
        return (zzev.zza(j) & 255) | ((zzev.zza(1 + j) & 255) << 8) | ((zzev.zza(2 + j) & 255) << 16) | ((zzev.zza(j + 3) & 255) << 24);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0089, code lost:
    
        if (com.google.android.gms.internal.smartdevice.zzev.zza(r3) >= 0) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzi() throws IOException {
        int i;
        long j = this.zzh;
        if (this.zzg != j) {
            long j2 = 1 + j;
            byte bZza = zzev.zza(j);
            if (bZza >= 0) {
                this.zzh = j2;
                return bZza;
            }
            if (this.zzg - j2 >= 9) {
                long j3 = 2 + j;
                int iZza = (zzev.zza(j2) << 7) ^ bZza;
                if (iZza < 0) {
                    i = iZza ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                } else {
                    long j4 = 3 + j;
                    int iZza2 = iZza ^ (zzev.zza(j3) << 14);
                    if (iZza2 >= 0) {
                        i = iZza2 ^ 16256;
                    } else {
                        j3 = 4 + j;
                        int iZza3 = iZza2 ^ (zzev.zza(j4) << 21);
                        if (iZza3 < 0) {
                            i = (-2080896) ^ iZza3;
                        } else {
                            j4 = 5 + j;
                            byte bZza2 = zzev.zza(j3);
                            int i2 = (iZza3 ^ (bZza2 << 28)) ^ 266354560;
                            if (bZza2 < 0) {
                                j3 = 6 + j;
                                if (zzev.zza(j4) < 0) {
                                    j4 = 7 + j;
                                    if (zzev.zza(j3) < 0) {
                                        j3 = 8 + j;
                                        if (zzev.zza(j4) < 0) {
                                            j4 = j + 9;
                                            if (zzev.zza(j3) < 0) {
                                                j3 = 10 + j;
                                            }
                                        }
                                    }
                                }
                                i = i2;
                            }
                            i = i2;
                        }
                    }
                    j3 = j4;
                }
                this.zzh = j3;
                return i;
            }
        }
        return (int) zzr();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final int zzj() throws IOException {
        return zzh();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final int zzk() throws IOException {
        return zzbz.zzD(zzi());
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final int zzl() throws IOException {
        if (zzA()) {
            this.zzk = 0;
            return 0;
        }
        int iZzi = zzi();
        this.zzk = iZzi;
        if ((iZzi >>> 3) != 0) {
            return iZzi;
        }
        throw new zzcx("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final int zzm() throws IOException {
        return zzi();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final long zzn() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final long zzo() throws IOException {
        return zzq();
    }

    public final long zzp() throws IOException {
        long j = this.zzh;
        if (this.zzg - j < 8) {
            throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.zzh = 8 + j;
        long jZza = zzev.zza(j);
        long jZza2 = zzev.zza(1 + j);
        long jZza3 = zzev.zza(2 + j);
        long jZza4 = zzev.zza(3 + j);
        long jZza5 = zzev.zza(4 + j);
        return ((zzev.zza(j + 7) & 255) << 56) | (jZza & 255) | ((jZza2 & 255) << 8) | ((jZza3 & 255) << 16) | ((jZza4 & 255) << 24) | ((jZza5 & 255) << 32) | ((zzev.zza(5 + j) & 255) << 40) | ((zzev.zza(6 + j) & 255) << 48);
    }

    public final long zzq() throws IOException {
        long j;
        long j2;
        int i;
        long j3 = this.zzh;
        if (this.zzg != j3) {
            long j4 = 1 + j3;
            byte bZza = zzev.zza(j3);
            if (bZza >= 0) {
                this.zzh = j4;
                return bZza;
            }
            if (this.zzg - j4 >= 9) {
                long j5 = 2 + j3;
                int iZza = (zzev.zza(j4) << 7) ^ bZza;
                if (iZza >= 0) {
                    long j6 = 3 + j3;
                    int iZza2 = iZza ^ (zzev.zza(j5) << 14);
                    if (iZza2 >= 0) {
                        j = iZza2 ^ 16256;
                    } else {
                        j5 = 4 + j3;
                        int iZza3 = iZza2 ^ (zzev.zza(j6) << 21);
                        if (iZza3 < 0) {
                            i = (-2080896) ^ iZza3;
                        } else {
                            j6 = 5 + j3;
                            long jZza = (zzev.zza(j5) << 28) ^ iZza3;
                            if (jZza < 0) {
                                long j7 = 6 + j3;
                                long jZza2 = (zzev.zza(j6) << 35) ^ jZza;
                                if (jZza2 >= 0) {
                                    j5 = j3 + 7;
                                    long jZza3 = jZza2 ^ (zzev.zza(j7) << 42);
                                    if (jZza3 >= 0) {
                                        j = 4363953127296L ^ jZza3;
                                    } else {
                                        j7 = 8 + j3;
                                        jZza2 = jZza3 ^ (zzev.zza(j5) << 49);
                                        if (jZza2 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            j5 = j3 + 9;
                                            long jZza4 = (jZza2 ^ (zzev.zza(j7) << 56)) ^ 71499008037633920L;
                                            if (jZza4 < 0) {
                                                long j8 = j3 + 10;
                                                if (zzev.zza(j5) >= 0) {
                                                    j5 = j8;
                                                }
                                            }
                                            j = jZza4;
                                        }
                                    }
                                    this.zzh = j5;
                                    return j;
                                }
                                j2 = -34093383808L;
                                j = j2 ^ jZza2;
                                j5 = j7;
                                this.zzh = j5;
                                return j;
                            }
                            j = 266354560 ^ jZza;
                        }
                    }
                    j5 = j6;
                    this.zzh = j5;
                    return j;
                }
                i = iZza ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                j = i;
                this.zzh = j5;
                return j;
            }
        }
        return zzr();
    }

    public final long zzr() throws IOException {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            long j2 = this.zzh;
            if (j2 == this.zzg) {
                throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.zzh = 1 + j2;
            j |= (r3 & 127) << i;
            if ((zzev.zza(j2) & ByteCompanionObject.MIN_VALUE) == 0) {
                return j;
            }
        }
        throw new zzcx("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final long zzs() throws IOException {
        return zzp();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final long zzt() throws IOException {
        return zzbz.zzF(zzq());
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final long zzu() throws IOException {
        return zzq();
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final zzbu zzv() throws IOException {
        int iZzi = zzi();
        if (iZzi <= 0 || iZzi > zzC()) {
            if (iZzi == 0) {
                return zzbu.zzb;
            }
            if (iZzi < 0) {
                throw new zzcx("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = new byte[iZzi];
        long j = iZzi;
        zzev.zzm(this.zzh, bArr, 0L, j);
        this.zzh += j;
        return new zzbs(bArr);
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final String zzw() throws IOException {
        int iZzi = zzi();
        if (iZzi <= 0 || iZzi > zzC()) {
            if (iZzi == 0) {
                return "";
            }
            if (iZzi < 0) {
                throw new zzcx("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        byte[] bArr = new byte[iZzi];
        long j = iZzi;
        zzev.zzm(this.zzh, bArr, 0L, j);
        String str = new String(bArr, zzcv.zza);
        this.zzh += j;
        return str;
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final String zzx() throws IOException {
        int iZzi = zzi();
        if (iZzi > 0 && iZzi <= zzC()) {
            String strZzb = zzez.zzb(this.zze, (int) (this.zzh - this.zzf), iZzi);
            this.zzh += iZzi;
            return strZzb;
        }
        if (iZzi == 0) {
            return "";
        }
        if (iZzi <= 0) {
            throw new zzcx("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final void zzy(int i) throws zzcx {
        if (this.zzk != 0) {
            throw new zzcx("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.smartdevice.zzbz
    public final void zzz(int i) {
        this.zzl = i;
        zzI();
    }
}
