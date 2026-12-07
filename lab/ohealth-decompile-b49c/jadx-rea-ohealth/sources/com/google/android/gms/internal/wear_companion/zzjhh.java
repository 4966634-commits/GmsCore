package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzjhh {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i, zzjhg zzjhgVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzb(b, bArr, i2, zzjhgVar);
        }
        zzjhgVar.zza = b;
        return i2;
    }

    public static int zzb(int i, byte[] bArr, int i2, zzjhg zzjhgVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzjhgVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzjhgVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzjhgVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzjhgVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzjhgVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int zzc(byte[] bArr, int i, zzjhg zzjhgVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzjhgVar.zzb = j;
            return i2;
        }
        int i3 = i + 2;
        byte b = bArr[i2];
        long j2 = (j & 127) | ((b & 127) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            i4 += 7;
            j2 |= (r10 & 127) << i4;
            b = bArr[i3];
            i3 = i5;
        }
        zzjhgVar.zzb = j2;
        return i3;
    }

    public static int zzd(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static long zze(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public static int zzf(byte[] bArr, int i, zzjhg zzjhgVar) throws zzjkj {
        int iZza = zza(bArr, i, zzjhgVar);
        int i2 = zzjhgVar.zza;
        if (i2 < 0) {
            throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 == 0) {
            zzjhgVar.zzc = "";
            return iZza;
        }
        zzjhgVar.zzc = zzjne.zze(bArr, iZza, i2);
        return iZza + i2;
    }

    public static int zzg(byte[] bArr, int i, zzjhg zzjhgVar) throws zzjkj {
        int iZza = zza(bArr, i, zzjhgVar);
        int i2 = zzjhgVar.zza;
        if (i2 < 0) {
            throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - iZza) {
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            zzjhgVar.zzc = zzjhx.zzb;
            return iZza;
        }
        zzjhgVar.zzc = zzjhx.zzp(bArr, iZza, i2);
        return iZza + i2;
    }

    public static int zzh(zzjlz zzjlzVar, byte[] bArr, int i, int i2, zzjhg zzjhgVar) throws IOException {
        Object objZza = zzjlzVar.zza();
        int iZzj = zzj(objZza, zzjlzVar, bArr, i, i2, zzjhgVar);
        zzjlzVar.zzk(objZza);
        zzjhgVar.zzc = objZza;
        return iZzj;
    }

    public static int zzi(zzjlz zzjlzVar, byte[] bArr, int i, int i2, int i3, zzjhg zzjhgVar) throws IOException {
        Object objZza = zzjlzVar.zza();
        int iZzk = zzk(objZza, zzjlzVar, bArr, i, i2, i3, zzjhgVar);
        zzjlzVar.zzk(objZza);
        zzjhgVar.zzc = objZza;
        return iZzk;
    }

    public static int zzj(Object obj, zzjlz zzjlzVar, byte[] bArr, int i, int i2, zzjhg zzjhgVar) throws IOException {
        int iZzb = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZzb = zzb(i3, bArr, iZzb, zzjhgVar);
            i3 = zzjhgVar.zza;
        }
        int i4 = iZzb;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i5 = zzjhgVar.zze + 1;
        zzjhgVar.zze = i5;
        zzq(i5);
        int i6 = i4 + i3;
        zzjlzVar.zzj(obj, bArr, i4, i6, zzjhgVar);
        zzjhgVar.zze--;
        zzjhgVar.zzc = obj;
        return i6;
    }

    public static int zzk(Object obj, zzjlz zzjlzVar, byte[] bArr, int i, int i2, int i3, zzjhg zzjhgVar) throws IOException {
        int i4 = zzjhgVar.zze + 1;
        zzjhgVar.zze = i4;
        zzq(i4);
        int iZzi = ((zzjlk) zzjlzVar).zzi(obj, bArr, i, i2, i3, zzjhgVar);
        zzjhgVar.zze--;
        zzjhgVar.zzc = obj;
        return iZzi;
    }

    public static int zzl(int i, byte[] bArr, int i2, int i3, zzjkg zzjkgVar, zzjhg zzjhgVar) {
        zzjjv zzjjvVar = (zzjjv) zzjkgVar;
        int iZza = zza(bArr, i2, zzjhgVar);
        zzjjvVar.zzg(zzjhgVar.zza);
        while (iZza < i3) {
            int iZza2 = zza(bArr, iZza, zzjhgVar);
            if (i != zzjhgVar.zza) {
                break;
            }
            iZza = zza(bArr, iZza2, zzjhgVar);
            zzjjvVar.zzg(zzjhgVar.zza);
        }
        return iZza;
    }

    public static int zzm(byte[] bArr, int i, zzjkg zzjkgVar, zzjhg zzjhgVar) throws IOException {
        zzjjv zzjjvVar = (zzjjv) zzjkgVar;
        int iZza = zza(bArr, i, zzjhgVar);
        int i2 = zzjhgVar.zza + iZza;
        while (iZza < i2) {
            iZza = zza(bArr, iZza, zzjhgVar);
            zzjjvVar.zzg(zzjhgVar.zza);
        }
        if (iZza == i2) {
            return iZza;
        }
        throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzn(zzjlz zzjlzVar, int i, byte[] bArr, int i2, int i3, zzjkg zzjkgVar, zzjhg zzjhgVar) throws IOException {
        int iZzh = zzh(zzjlzVar, bArr, i2, i3, zzjhgVar);
        zzjkgVar.add(zzjhgVar.zzc);
        while (iZzh < i3) {
            int iZza = zza(bArr, iZzh, zzjhgVar);
            if (i != zzjhgVar.zza) {
                break;
            }
            iZzh = zzh(zzjlzVar, bArr, iZza, i3, zzjhgVar);
            zzjkgVar.add(zzjhgVar.zzc);
        }
        return iZzh;
    }

    public static int zzo(int i, byte[] bArr, int i2, int i3, zzjmt zzjmtVar, zzjhg zzjhgVar) throws zzjkj {
        if ((i >>> 3) == 0) {
            throw new zzjkj("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzc = zzc(bArr, i2, zzjhgVar);
            zzjmtVar.zzk(i, Long.valueOf(zzjhgVar.zzb));
            return iZzc;
        }
        if (i4 == 1) {
            zzjmtVar.zzk(i, Long.valueOf(zze(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZza = zza(bArr, i2, zzjhgVar);
            int i5 = zzjhgVar.zza;
            if (i5 < 0) {
                throw new zzjkj("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - iZza) {
                throw new zzjkj("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                zzjmtVar.zzk(i, zzjhx.zzb);
            } else {
                zzjmtVar.zzk(i, zzjhx.zzp(bArr, iZza, i5));
            }
            return iZza + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzjkj("Protocol message contained an invalid tag (zero).");
            }
            zzjmtVar.zzk(i, Integer.valueOf(zzd(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzjmt zzjmtVarZzb = zzjmt.zzb();
        int i7 = zzjhgVar.zze + 1;
        zzjhgVar.zze = i7;
        zzq(i7);
        int i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iZza2 = zza(bArr, i2, zzjhgVar);
            int i9 = zzjhgVar.zza;
            if (i9 == i6) {
                i8 = i9;
                i2 = iZza2;
                break;
            }
            i2 = zzo(i9, bArr, iZza2, i3, zzjmtVarZzb, zzjhgVar);
            i8 = i9;
        }
        zzjhgVar.zze--;
        if (i2 > i3 || i8 != i6) {
            throw new zzjkj("Failed to parse the message.");
        }
        zzjmtVar.zzk(i, zzjmtVarZzb);
        return i2;
    }

    public static int zzp(int i, byte[] bArr, int i2, int i3, zzjhg zzjhgVar) throws zzjkj {
        if ((i >>> 3) == 0) {
            throw new zzjkj("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            return zzc(bArr, i2, zzjhgVar);
        }
        if (i4 == 1) {
            return i2 + 8;
        }
        if (i4 == 2) {
            return zza(bArr, i2, zzjhgVar) + zzjhgVar.zza;
        }
        if (i4 != 3) {
            if (i4 == 5) {
                return i2 + 4;
            }
            throw new zzjkj("Protocol message contained an invalid tag (zero).");
        }
        int i5 = (i & (-8)) | 4;
        int i6 = 0;
        while (i2 < i3) {
            i2 = zza(bArr, i2, zzjhgVar);
            i6 = zzjhgVar.zza;
            if (i6 == i5) {
                break;
            }
            i2 = zzp(i6, bArr, i2, i3, zzjhgVar);
        }
        if (i2 > i3 || i6 != i5) {
            throw new zzjkj("Failed to parse the message.");
        }
        return i2;
    }

    private static void zzq(int i) throws zzjkj {
        if (i >= zzb) {
            throw new zzjkj("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
