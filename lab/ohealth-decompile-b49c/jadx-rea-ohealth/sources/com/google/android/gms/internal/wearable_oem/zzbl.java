package com.google.android.gms.internal.wearable_oem;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzbl {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i, zzbk zzbkVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzb(b, bArr, i2, zzbkVar);
        }
        zzbkVar.zza = b;
        return i2;
    }

    public static int zzb(int i, byte[] bArr, int i2, zzbk zzbkVar) {
        byte b = bArr[i2];
        int i3 = i2 + 1;
        int i4 = i & 127;
        if (b >= 0) {
            zzbkVar.zza = i4 | (b << 7);
            return i3;
        }
        int i5 = i4 | ((b & 127) << 7);
        int i6 = i2 + 2;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            zzbkVar.zza = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i2 + 3;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            zzbkVar.zza = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i2 + 4;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            zzbkVar.zza = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                zzbkVar.zza = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    public static int zzc(byte[] bArr, int i, zzbk zzbkVar) {
        long j = bArr[i];
        int i2 = i + 1;
        if (j >= 0) {
            zzbkVar.zzb = j;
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
        zzbkVar.zzb = j2;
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

    public static int zzf(byte[] bArr, int i, zzbk zzbkVar) throws zzdd {
        int iZza = zza(bArr, i, zzbkVar);
        int i2 = zzbkVar.zza;
        if (i2 < 0) {
            throw new zzdd("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - iZza) {
            throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            zzbkVar.zzc = zzbu.zzb;
            return iZza;
        }
        zzbkVar.zzc = zzbu.zzi(bArr, iZza, i2);
        return iZza + i2;
    }

    public static int zzg(zzei zzeiVar, byte[] bArr, int i, int i2, zzbk zzbkVar) throws IOException {
        Object objZza = zzeiVar.zza();
        int iZzi = zzi(objZza, zzeiVar, bArr, i, i2, zzbkVar);
        zzeiVar.zzj(objZza);
        zzbkVar.zzc = objZza;
        return iZzi;
    }

    public static int zzh(zzei zzeiVar, byte[] bArr, int i, int i2, int i3, zzbk zzbkVar) throws IOException {
        Object objZza = zzeiVar.zza();
        int iZzj = zzj(objZza, zzeiVar, bArr, i, i2, i3, zzbkVar);
        zzeiVar.zzj(objZza);
        zzbkVar.zzc = objZza;
        return iZzj;
    }

    public static int zzi(Object obj, zzei zzeiVar, byte[] bArr, int i, int i2, zzbk zzbkVar) throws IOException {
        int iZzb = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZzb = zzb(i3, bArr, iZzb, zzbkVar);
            i3 = zzbkVar.zza;
        }
        int i4 = iZzb;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i5 = zzbkVar.zze + 1;
        zzbkVar.zze = i5;
        zzo(i5);
        int i6 = i4 + i3;
        zzeiVar.zzi(obj, bArr, i4, i6, zzbkVar);
        zzbkVar.zze--;
        zzbkVar.zzc = obj;
        return i6;
    }

    public static int zzj(Object obj, zzei zzeiVar, byte[] bArr, int i, int i2, int i3, zzbk zzbkVar) throws IOException {
        int i4 = zzbkVar.zze + 1;
        zzbkVar.zze = i4;
        zzo(i4);
        int iZzh = ((zzea) zzeiVar).zzh(obj, bArr, i, i2, i3, zzbkVar);
        zzbkVar.zze--;
        zzbkVar.zzc = obj;
        return iZzh;
    }

    public static int zzk(int i, byte[] bArr, int i2, int i3, zzda zzdaVar, zzbk zzbkVar) {
        zzcs zzcsVar = (zzcs) zzdaVar;
        int iZza = zza(bArr, i2, zzbkVar);
        zzcsVar.zzf(zzbkVar.zza);
        while (iZza < i3) {
            int iZza2 = zza(bArr, iZza, zzbkVar);
            if (i != zzbkVar.zza) {
                break;
            }
            iZza = zza(bArr, iZza2, zzbkVar);
            zzcsVar.zzf(zzbkVar.zza);
        }
        return iZza;
    }

    public static int zzl(byte[] bArr, int i, zzda zzdaVar, zzbk zzbkVar) throws IOException {
        zzcs zzcsVar = (zzcs) zzdaVar;
        int iZza = zza(bArr, i, zzbkVar);
        int i2 = zzbkVar.zza + iZza;
        while (iZza < i2) {
            iZza = zza(bArr, iZza, zzbkVar);
            zzcsVar.zzf(zzbkVar.zza);
        }
        if (iZza == i2) {
            return iZza;
        }
        throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzm(zzei zzeiVar, int i, byte[] bArr, int i2, int i3, zzda zzdaVar, zzbk zzbkVar) throws IOException {
        int iZzg = zzg(zzeiVar, bArr, i2, i3, zzbkVar);
        zzdaVar.add(zzbkVar.zzc);
        while (iZzg < i3) {
            int iZza = zza(bArr, iZzg, zzbkVar);
            if (i != zzbkVar.zza) {
                break;
            }
            iZzg = zzg(zzeiVar, bArr, iZza, i3, zzbkVar);
            zzdaVar.add(zzbkVar.zzc);
        }
        return iZzg;
    }

    public static int zzn(int i, byte[] bArr, int i2, int i3, zzeu zzeuVar, zzbk zzbkVar) throws zzdd {
        if ((i >>> 3) == 0) {
            throw new zzdd("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzc = zzc(bArr, i2, zzbkVar);
            zzeuVar.zzk(i, Long.valueOf(zzbkVar.zzb));
            return iZzc;
        }
        if (i4 == 1) {
            zzeuVar.zzk(i, Long.valueOf(zze(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZza = zza(bArr, i2, zzbkVar);
            int i5 = zzbkVar.zza;
            if (i5 < 0) {
                throw new zzdd("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - iZza) {
                throw new zzdd("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                zzeuVar.zzk(i, zzbu.zzb);
            } else {
                zzeuVar.zzk(i, zzbu.zzi(bArr, iZza, i5));
            }
            return iZza + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzdd("Protocol message contained an invalid tag (zero).");
            }
            zzeuVar.zzk(i, Integer.valueOf(zzd(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzeu zzeuVarZzb = zzeu.zzb();
        int i7 = zzbkVar.zze + 1;
        zzbkVar.zze = i7;
        zzo(i7);
        int i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iZza2 = zza(bArr, i2, zzbkVar);
            int i9 = zzbkVar.zza;
            if (i9 == i6) {
                i8 = i9;
                i2 = iZza2;
                break;
            }
            i2 = zzn(i9, bArr, iZza2, i3, zzeuVarZzb, zzbkVar);
            i8 = i9;
        }
        zzbkVar.zze--;
        if (i2 > i3 || i8 != i6) {
            throw new zzdd("Failed to parse the message.");
        }
        zzeuVar.zzk(i, zzeuVarZzb);
        return i2;
    }

    private static void zzo(int i) throws zzdd {
        if (i >= zzb) {
            throw new zzdd("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
