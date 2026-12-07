package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjrr {
    public static int zza(int i, int i2, int i3) {
        return (i << 10) + (i << 6) + i + (i2 << 5) + i2 + i3;
    }

    public static int zzb(zzjro zzjroVar, int[] iArr) {
        int i = zzjroVar.zzb;
        int i2 = zzjroVar.zzd;
        int i3 = zzjroVar.zzf;
        int i4 = iArr[zza(i, i2, i3)];
        int i5 = zzjroVar.zze;
        int i6 = i4 - iArr[zza(i, i2, i5)];
        int i7 = zzjroVar.zzc;
        int i8 = (i6 - iArr[zza(i, i7, i3)]) + iArr[zza(i, i7, i5)];
        int i9 = zzjroVar.zza;
        return (((i8 - iArr[zza(i9, i2, i3)]) + iArr[zza(i9, i2, i5)]) + iArr[zza(i9, i7, i3)]) - iArr[zza(i9, i7, i5)];
    }

    public static final double zzc(zzjro zzjroVar, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, double[] dArr, zzjro[] zzjroVarArr) {
        int iZzb = zzb(zzjroVar, iArr2);
        int iZzb2 = zzb(zzjroVar, iArr3);
        int iZzb3 = zzb(zzjroVar, iArr4);
        int i = zzjroVar.zzb;
        int i2 = zzjroVar.zzd;
        int i3 = zzjroVar.zzf;
        double d = dArr[zza(i, i2, i3)];
        int i4 = zzjroVar.zze;
        double d2 = d - dArr[zza(i, i2, i4)];
        int i5 = zzjroVar.zzc;
        double d3 = (d2 - dArr[zza(i, i5, i3)]) + dArr[zza(i, i5, i4)];
        int i6 = zzjroVar.zza;
        return ((((d3 - dArr[zza(i6, i2, i3)]) + dArr[zza(i6, i2, i4)]) + dArr[zza(i6, i5, i3)]) - dArr[zza(i6, i5, i4)]) - ((((iZzb * iZzb) + (iZzb2 * iZzb2)) + (iZzb3 * iZzb3)) / zzb(zzjroVar, iArr));
    }

    public static int zzd(zzjro zzjroVar, int i, int[] iArr) {
        int i2;
        int i3;
        if (i == 0) {
            throw null;
        }
        int i4 = i - 1;
        if (i4 == 0) {
            int i5 = zzjroVar.zza;
            int i6 = zzjroVar.zzd;
            int i7 = zzjroVar.zzf;
            int i8 = -iArr[zza(i5, i6, i7)];
            int i9 = zzjroVar.zze;
            int i10 = i8 + iArr[zza(i5, i6, i9)];
            int i11 = zzjroVar.zzc;
            i2 = i10 + iArr[zza(i5, i11, i7)];
            i3 = iArr[zza(i5, i11, i9)];
        } else if (i4 == 1) {
            int i12 = zzjroVar.zzb;
            int i13 = zzjroVar.zzc;
            int i14 = zzjroVar.zzf;
            int i15 = -iArr[zza(i12, i13, i14)];
            int i16 = zzjroVar.zze;
            int i17 = i15 + iArr[zza(i12, i13, i16)];
            int i18 = zzjroVar.zza;
            i2 = i17 + iArr[zza(i18, i13, i14)];
            i3 = iArr[zza(i18, i13, i16)];
        } else {
            if (i4 != 2) {
                throw new RuntimeException(null, null);
            }
            int i19 = zzjroVar.zzb;
            int i20 = zzjroVar.zzd;
            int i21 = zzjroVar.zze;
            int i22 = -iArr[zza(i19, i20, i21)];
            int i23 = zzjroVar.zzc;
            int i24 = i22 + iArr[zza(i19, i23, i21)];
            int i25 = zzjroVar.zza;
            i2 = i24 + iArr[zza(i25, i20, i21)];
            i3 = iArr[zza(i25, i23, i21)];
        }
        return i2 - i3;
    }

    public static int zze(zzjro zzjroVar, int i, int i2, int[] iArr) {
        int i3;
        int i4;
        if (i == 0) {
            throw null;
        }
        int i5 = i - 1;
        if (i5 == 0) {
            int i6 = zzjroVar.zzd;
            int i7 = zzjroVar.zzf;
            int i8 = iArr[zza(i2, i6, i7)];
            int i9 = zzjroVar.zze;
            int i10 = i8 - iArr[zza(i2, i6, i9)];
            int i11 = zzjroVar.zzc;
            i3 = i10 - iArr[zza(i2, i11, i7)];
            i4 = iArr[zza(i2, i11, i9)];
        } else if (i5 == 1) {
            int i12 = zzjroVar.zzb;
            int i13 = zzjroVar.zzf;
            int i14 = iArr[zza(i12, i2, i13)];
            int i15 = zzjroVar.zze;
            int i16 = i14 - iArr[zza(i12, i2, i15)];
            int i17 = zzjroVar.zza;
            i3 = i16 - iArr[zza(i17, i2, i13)];
            i4 = iArr[zza(i17, i2, i15)];
        } else {
            if (i5 != 2) {
                throw new RuntimeException(null, null);
            }
            int i18 = zzjroVar.zzb;
            int i19 = zzjroVar.zzd;
            int i20 = iArr[zza(i18, i19, i2)];
            int i21 = zzjroVar.zzc;
            int i22 = i20 - iArr[zza(i18, i21, i2)];
            int i23 = zzjroVar.zza;
            i3 = i22 - iArr[zza(i23, i19, i2)];
            i4 = iArr[zza(i23, i21, i2)];
        }
        return i3 + i4;
    }

    public static final zzjrq zzf(zzjro zzjroVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, double[] dArr, zzjro[] zzjroVarArr) {
        zzjro zzjroVar2 = zzjroVar;
        int i8 = i;
        int[] iArr5 = iArr;
        int[] iArr6 = iArr2;
        int iZzd = zzd(zzjroVar2, i8, iArr6);
        int iZzd2 = zzd(zzjroVar2, i8, iArr3);
        int iZzd3 = zzd(zzjroVar2, i8, iArr4);
        int iZzd4 = zzd(zzjroVar2, i8, iArr5);
        double d = 0.0d;
        int i9 = -1;
        int i10 = i2;
        while (i10 < i3) {
            int iZze = zze(zzjroVar2, i8, i10, iArr6) + iZzd;
            int iZze2 = iZzd2 + zze(zzjroVar2, i8, i10, iArr3);
            int iZze3 = iZzd3 + zze(zzjroVar2, i8, i10, iArr4);
            int iZze4 = iZzd4 + zze(zzjroVar2, i8, i10, iArr5);
            if (iZze4 != 0) {
                int i11 = iZze * iZze;
                int i12 = iZze2 * iZze2;
                int i13 = iZze3 * iZze3;
                int i14 = i4 - iZze;
                int i15 = i5 - iZze2;
                int i16 = i6 - iZze3;
                int i17 = i7 - iZze4;
                if (i17 != 0) {
                    double d2 = (((i11 + i12) + i13) / iZze4) + ((((i14 * i14) + (i15 * i15)) + (i16 * i16)) / i17);
                    if (d2 > d) {
                        d = d2;
                        i9 = i10;
                    }
                }
            }
            i10++;
            zzjroVar2 = zzjroVar;
            i8 = i;
            iArr5 = iArr;
            iArr6 = iArr2;
        }
        return new zzjrq(i9, d);
    }
}
