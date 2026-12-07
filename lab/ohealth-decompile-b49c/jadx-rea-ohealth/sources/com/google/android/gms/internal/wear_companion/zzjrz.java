package com.google.android.gms.internal.wear_companion;

import androidx.core.view.ViewCompat;

/* loaded from: classes3.dex */
public final class zzjrz {
    static final double[][] zza = {new double[]{0.41233895d, 0.35762064d, 0.18051042d}, new double[]{0.2126d, 0.7152d, 0.0722d}, new double[]{0.01932141d, 0.11916382d, 0.95034478d}};
    static final double[][] zzb = {new double[]{3.2413774792388685d, -1.5376652402851851d, -0.49885366846268053d}, new double[]{-0.9691452513005321d, 1.8758853451067872d, 0.04156585616912061d}, new double[]{0.05562093689691305d, -0.20395524564742123d, 1.0571799111220335d}};
    static final double[] zzc = {95.047d, 100.0d, 108.883d};

    public static int zza(int i, int i2, int i3) {
        return (i << 16) | ViewCompat.MEASURED_STATE_MASK | (i2 << 8) | i3;
    }

    public static int zzb(double[] dArr) {
        return zza(zzk(dArr[0]), zzk(dArr[1]), zzk(dArr[2]));
    }

    public static int zzc(int i) {
        return (i >> 16) & 255;
    }

    public static int zzd(int i) {
        return (i >> 8) & 255;
    }

    public static int zze(double d, double d2, double d3) {
        double[] dArr = zzc;
        double d4 = (d + 16.0d) / 116.0d;
        double dZzn = zzn((d2 / 500.0d) + d4) * dArr[0];
        double dZzn2 = zzn(d4) * dArr[1];
        double dZzn3 = zzn(d4 - (d3 / 200.0d)) * dArr[2];
        double[][] dArr2 = zzb;
        double[] dArr3 = dArr2[0];
        double d5 = dArr3[0] * dZzn;
        double d6 = dArr3[1] * dZzn2;
        double d7 = dArr3[2] * dZzn3;
        double[] dArr4 = dArr2[1];
        double d8 = dArr4[0] * dZzn;
        double d9 = dArr4[1] * dZzn2;
        double d10 = dArr4[2] * dZzn3;
        double[] dArr5 = dArr2[2];
        double d11 = dArr5[0] * dZzn;
        double d12 = dArr5[1] * dZzn2;
        return zza(zzk(d5 + d6 + d7), zzk(d8 + d9 + d10), zzk(d11 + d12 + (dArr5[2] * dZzn3)));
    }

    public static double[] zzf(int i) {
        int iZzd = zzd(i);
        double dZzj = zzj(zzc(i));
        double dZzj2 = zzj(iZzd);
        double dZzj3 = zzj(i & 255);
        double[][] dArr = zza;
        double[] dArr2 = dArr[0];
        double d = dArr2[0] * dZzj;
        double d2 = dArr2[1] * dZzj2;
        double d3 = dArr2[2] * dZzj3;
        double[] dArr3 = dArr[1];
        double d4 = dArr3[0] * dZzj;
        double d5 = dArr3[1] * dZzj2;
        double d6 = dArr3[2] * dZzj3;
        double[] dArr4 = dArr[2];
        double d7 = dArr4[0] * dZzj;
        double d8 = dArr4[1] * dZzj2;
        double d9 = dArr4[2] * dZzj3;
        double[] dArr5 = zzc;
        double d10 = ((d + d2) + d3) / dArr5[0];
        double d11 = ((d4 + d5) + d6) / dArr5[1];
        double d12 = ((d7 + d8) + d9) / dArr5[2];
        double dZzm = zzm(d10);
        double dZzm2 = zzm(d11);
        return new double[]{(116.0d * dZzm2) - 16.0d, (dZzm - dZzm2) * 500.0d, (dZzm2 - zzm(d12)) * 200.0d};
    }

    public static double zzg(int i) {
        return (zzm(zzjsa.zzf(new double[]{zzj(zzc(i)), zzj(zzd(i)), zzj(i & 255)}, zza)[1] / 100.0d) * 116.0d) - 16.0d;
    }

    public static double zzh(double d) {
        return zzn((d + 16.0d) / 116.0d) * 100.0d;
    }

    public static double zzi(double d) {
        return (zzm(d / 100.0d) * 116.0d) - 16.0d;
    }

    public static double zzj(int i) {
        double d = i / 255.0d;
        return (d <= 0.040449936d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d)) * 100.0d;
    }

    public static int zzk(double d) {
        double d2 = d / 100.0d;
        return zzjsa.zzb(0, 255, (int) Math.round((d2 <= 0.0031308d ? d2 * 12.92d : (Math.pow(d2, 0.4166666666666667d) * 1.055d) - 0.055d) * 255.0d));
    }

    public static double[] zzl() {
        return zzc;
    }

    public static double zzm(double d) {
        return d > 0.008856451679035631d ? Math.pow(d, 0.3333333333333333d) : ((d * 903.2962962962963d) + 16.0d) / 116.0d;
    }

    public static double zzn(double d) {
        double d2 = d * d * d;
        return d2 > 0.008856451679035631d ? d2 : ((d * 116.0d) - 16.0d) / 903.2962962962963d;
    }
}
