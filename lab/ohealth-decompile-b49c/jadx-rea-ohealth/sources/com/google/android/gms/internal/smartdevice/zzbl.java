package com.google.android.gms.internal.smartdevice;

import java.io.IOException;

/* loaded from: classes3.dex */
final class zzbl {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i, zzbk zzbkVar) throws zzcx {
        int iZzh = zzh(bArr, i, zzbkVar);
        int i2 = zzbkVar.zza;
        if (i2 < 0) {
            throw new zzcx("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i2 > bArr.length - iZzh) {
            throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i2 == 0) {
            zzbkVar.zzc = zzbu.zzb;
            return iZzh;
        }
        zzbkVar.zzc = zzbu.zzj(bArr, iZzh, i2);
        return iZzh + i2;
    }

    public static int zzb(byte[] bArr, int i) {
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public static int zzc(zzec zzecVar, byte[] bArr, int i, int i2, int i3, zzbk zzbkVar) throws IOException {
        Object objZzd = zzecVar.zzd();
        int iZzl = zzl(objZzd, zzecVar, bArr, i, i2, i3, zzbkVar);
        zzecVar.zze(objZzd);
        zzbkVar.zzc = objZzd;
        return iZzl;
    }

    public static int zzd(zzec zzecVar, byte[] bArr, int i, int i2, zzbk zzbkVar) throws IOException {
        Object objZzd = zzecVar.zzd();
        int iZzm = zzm(objZzd, zzecVar, bArr, i, i2, zzbkVar);
        zzecVar.zze(objZzd);
        zzbkVar.zzc = objZzd;
        return iZzm;
    }

    public static int zze(zzec zzecVar, int i, byte[] bArr, int i2, int i3, zzcu zzcuVar, zzbk zzbkVar) throws IOException {
        int iZzd = zzd(zzecVar, bArr, i2, i3, zzbkVar);
        zzcuVar.add(zzbkVar.zzc);
        while (iZzd < i3) {
            int iZzh = zzh(bArr, iZzd, zzbkVar);
            if (i != zzbkVar.zza) {
                break;
            }
            iZzd = zzd(zzecVar, bArr, iZzh, i3, zzbkVar);
            zzcuVar.add(zzbkVar.zzc);
        }
        return iZzd;
    }

    public static int zzf(byte[] bArr, int i, zzcu zzcuVar, zzbk zzbkVar) throws IOException {
        zzcq zzcqVar = (zzcq) zzcuVar;
        int iZzh = zzh(bArr, i, zzbkVar);
        int i2 = zzbkVar.zza + iZzh;
        while (iZzh < i2) {
            iZzh = zzh(bArr, iZzh, zzbkVar);
            zzcqVar.zze(zzbkVar.zza);
        }
        if (iZzh == i2) {
            return iZzh;
        }
        throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzg(int i, byte[] bArr, int i2, int i3, zzep zzepVar, zzbk zzbkVar) throws zzcx {
        if ((i >>> 3) == 0) {
            throw new zzcx("Protocol message contained an invalid tag (zero).");
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iZzk = zzk(bArr, i2, zzbkVar);
            zzepVar.zzh(i, Long.valueOf(zzbkVar.zzb));
            return iZzk;
        }
        if (i4 == 1) {
            zzepVar.zzh(i, Long.valueOf(zzn(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iZzh = zzh(bArr, i2, zzbkVar);
            int i5 = zzbkVar.zza;
            if (i5 < 0) {
                throw new zzcx("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            if (i5 > bArr.length - iZzh) {
                throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            if (i5 == 0) {
                zzepVar.zzh(i, zzbu.zzb);
            } else {
                zzepVar.zzh(i, zzbu.zzj(bArr, iZzh, i5));
            }
            return iZzh + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw new zzcx("Protocol message contained an invalid tag (zero).");
            }
            zzepVar.zzh(i, Integer.valueOf(zzb(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        zzep zzepVarZzd = zzep.zzd();
        int i7 = zzbkVar.zzd + 1;
        zzbkVar.zzd = i7;
        zzo(i7);
        int i8 = 0;
        while (true) {
            if (i2 >= i3) {
                break;
            }
            int iZzh2 = zzh(bArr, i2, zzbkVar);
            int i9 = zzbkVar.zza;
            if (i9 == i6) {
                i8 = i9;
                i2 = iZzh2;
                break;
            }
            i2 = zzg(i9, bArr, iZzh2, i3, zzepVarZzd, zzbkVar);
            i8 = i9;
        }
        zzbkVar.zzd--;
        if (i2 > i3 || i8 != i6) {
            throw new zzcx("Failed to parse the message.");
        }
        zzepVar.zzh(i, zzepVarZzd);
        return i2;
    }

    public static int zzh(byte[] bArr, int i, zzbk zzbkVar) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return zzi(b, bArr, i2, zzbkVar);
        }
        zzbkVar.zza = b;
        return i2;
    }

    public static int zzi(int i, byte[] bArr, int i2, zzbk zzbkVar) {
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

    public static int zzj(int i, byte[] bArr, int i2, int i3, zzcu zzcuVar, zzbk zzbkVar) {
        zzcq zzcqVar = (zzcq) zzcuVar;
        int iZzh = zzh(bArr, i2, zzbkVar);
        zzcqVar.zze(zzbkVar.zza);
        while (iZzh < i3) {
            int iZzh2 = zzh(bArr, iZzh, zzbkVar);
            if (i != zzbkVar.zza) {
                break;
            }
            iZzh = zzh(bArr, iZzh2, zzbkVar);
            zzcqVar.zze(zzbkVar.zza);
        }
        return iZzh;
    }

    public static int zzk(byte[] bArr, int i, zzbk zzbkVar) {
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

    public static int zzl(Object obj, zzec zzecVar, byte[] bArr, int i, int i2, int i3, zzbk zzbkVar) throws IOException {
        int i4 = zzbkVar.zzd + 1;
        zzbkVar.zzd = i4;
        zzo(i4);
        int iZzb = ((zzdu) zzecVar).zzb(obj, bArr, i, i2, i3, zzbkVar);
        zzbkVar.zzd--;
        zzbkVar.zzc = obj;
        return iZzb;
    }

    public static int zzm(Object obj, zzec zzecVar, byte[] bArr, int i, int i2, zzbk zzbkVar) throws IOException {
        int iZzi = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iZzi = zzi(i3, bArr, iZzi, zzbkVar);
            i3 = zzbkVar.zza;
        }
        int i4 = iZzi;
        if (i3 < 0 || i3 > i2 - i4) {
            throw new zzcx("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i5 = zzbkVar.zzd + 1;
        zzbkVar.zzd = i5;
        zzo(i5);
        int i6 = i4 + i3;
        zzecVar.zzh(obj, bArr, i4, i6, zzbkVar);
        zzbkVar.zzd--;
        zzbkVar.zzc = obj;
        return i6;
    }

    public static long zzn(byte[] bArr, int i) {
        return (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    private static void zzo(int i) throws zzcx {
        if (i >= zzb) {
            throw new zzcx("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
