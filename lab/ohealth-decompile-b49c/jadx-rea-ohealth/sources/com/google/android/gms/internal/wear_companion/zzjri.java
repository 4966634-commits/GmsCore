package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;

/* loaded from: classes3.dex */
public final class zzjri {
    public static final zzjri zza;
    private final double zzb;
    private final double zzc;
    private final double zzd;
    private final double zze;
    private final double[] zzf;
    private final double zzg;
    private final double zzh;
    private final double zzi;

    static {
        double[] dArrZzl = zzjrz.zzl();
        double dMax = Math.max(0.1d, 50.0d);
        double[][] dArr = zzjrf.zza;
        double d = dArrZzl[0];
        double[] dArr2 = dArr[0];
        double d2 = dArr2[0] * d;
        double d3 = dArrZzl[1];
        double d4 = dArr2[1] * d3;
        double d5 = dArrZzl[2];
        double d6 = dArr2[2] * d5;
        double[] dArr3 = dArr[1];
        double d7 = dArr3[0] * d;
        double d8 = dArr3[1] * d3;
        double d9 = dArr3[2] * d5;
        double[] dArr4 = dArr[2];
        double d10 = d * dArr4[0];
        double d11 = d3 * dArr4[1];
        double d12 = d5 * dArr4[2];
        double dZzh = (zzjrz.zzh(50.0d) * 63.66197723675813d) / 100.0d;
        double d13 = d2 + d4 + d6;
        double dZzc = zzjsa.zzc(AudioStats.AUDIO_AMPLITUDE_NONE, 1.0d, 1.0d - (Math.exp(((-dZzh) - 42.0d) / 92.0d) * 0.2777777777777778d));
        double d14 = d7 + d8 + d9;
        double d15 = d10 + d11 + d12;
        double[] dArr5 = {(((100.0d / d13) * dZzc) + 1.0d) - dZzc, (((100.0d / d14) * dZzc) + 1.0d) - dZzc, (((100.0d / d15) * dZzc) + 1.0d) - dZzc};
        double d16 = 5.0d * dZzh;
        double d17 = 1.0d / (d16 + 1.0d);
        double d18 = d17 * d17 * d17 * d17;
        double d19 = 1.0d - d18;
        double dCbrt = d19 * 0.1d * d19 * Math.cbrt(d16);
        double dZzh2 = zzjrz.zzh(dMax) / dArrZzl[1];
        double dSqrt = Math.sqrt(dZzh2) + 1.48d;
        double dPow = 0.725d / Math.pow(dZzh2, 0.2d);
        double d20 = (d18 * dZzh) + dCbrt;
        double dPow2 = Math.pow(((dArr5[0] * d20) * d13) / 100.0d, 0.42d);
        double dPow3 = Math.pow(((dArr5[1] * d20) * d14) / 100.0d, 0.42d);
        double dPow4 = Math.pow(((dArr5[2] * d20) * d15) / 100.0d, 0.42d);
        double[] dArr6 = {dPow2, dPow3, dPow4};
        double d21 = dArr6[0];
        double d22 = (d21 * 400.0d) / (d21 + 27.13d);
        double d23 = dArr6[1];
        double d24 = (400.0d * dPow4) / (dPow4 + 27.13d);
        double[] dArr7 = {d22, (d23 * 400.0d) / (d23 + 27.13d), d24};
        double d25 = dArr7[0];
        zza = new zzjri(dZzh2, (d25 + d25 + dArr7[1] + (d24 * 0.05d)) * dPow, dPow, dPow, 0.69d, 1.0d, dArr5, d20, Math.pow(d20, 0.25d), dSqrt);
    }

    private zzjri(double d, double d2, double d3, double d4, double d5, double d6, double[] dArr, double d7, double d8, double d9) {
        this.zze = d;
        this.zzb = d2;
        this.zzc = d3;
        this.zzd = d4;
        this.zzf = dArr;
        this.zzg = d7;
        this.zzh = d8;
        this.zzi = d9;
    }

    public final double zza() {
        return this.zzb;
    }

    public final double zzb() {
        return this.zze;
    }

    public final double zzc() {
        return this.zzc;
    }

    public final double zzd() {
        return this.zzd;
    }

    public final double[] zze() {
        return this.zzf;
    }

    public final double zzf() {
        return this.zzg;
    }

    public final double zzg() {
        return this.zzh;
    }

    public final double zzh() {
        return this.zzi;
    }
}
