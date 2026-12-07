package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;

/* loaded from: classes3.dex */
public final class zzjrf {
    static final double[][] zza = {new double[]{0.401288d, 0.650173d, -0.051461d}, new double[]{-0.250268d, 1.204414d, 0.045854d}, new double[]{-0.002079d, 0.048952d, 0.953127d}};
    static final double[][] zzb = {new double[]{1.8620678d, -1.0112547d, 0.14918678d}, new double[]{0.38752654d, 0.62144744d, -0.00897398d}, new double[]{-0.0158415d, -0.03412294d, 1.0499644d}};
    public static final /* synthetic */ int zzc = 0;
    private final double zzd;
    private final double zze;

    private zzjrf(double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        this.zzd = d;
        this.zze = d2;
    }

    public static zzjrf zzc(int i, zzjri zzjriVar) {
        double dZzj = zzjrz.zzj((i >> 16) & 255);
        double dZzj2 = zzjrz.zzj((i >> 8) & 255);
        double dZzj3 = zzjrz.zzj(i & 255);
        double[][] dArr = zza;
        double[] dArr2 = dArr[0];
        double d = (0.41233895d * dZzj) + (0.35762064d * dZzj2) + (0.18051042d * dZzj3);
        double d2 = dArr2[0] * d;
        double d3 = (0.2126d * dZzj) + (0.7152d * dZzj2) + (0.0722d * dZzj3);
        double d4 = dArr2[1] * d3;
        double d5 = (dZzj * 0.01932141d) + (dZzj2 * 0.11916382d) + (dZzj3 * 0.95034478d);
        double d6 = dArr2[2] * d5;
        double[] dArr3 = dArr[1];
        double d7 = dArr3[0] * d;
        double d8 = dArr3[1] * d3;
        double d9 = dArr3[2] * d5;
        double[] dArr4 = dArr[2];
        double d10 = d * dArr4[0];
        double d11 = d3 * dArr4[1];
        double d12 = d5 * dArr4[2];
        double d13 = zzjriVar.zze()[0] * (d2 + d4 + d6);
        double d14 = zzjriVar.zze()[1] * (d7 + d8 + d9);
        double d15 = zzjriVar.zze()[2] * (d10 + d11 + d12);
        double dPow = Math.pow((zzjriVar.zzf() * Math.abs(d13)) / 100.0d, 0.42d);
        double dPow2 = Math.pow((zzjriVar.zzf() * Math.abs(d14)) / 100.0d, 0.42d);
        double dPow3 = Math.pow((zzjriVar.zzf() * Math.abs(d15)) / 100.0d, 0.42d);
        double dSignum = ((Math.signum(d13) * 400.0d) * dPow) / (dPow + 27.13d);
        double dSignum2 = ((Math.signum(d14) * 400.0d) * dPow2) / (dPow2 + 27.13d);
        double dSignum3 = ((Math.signum(d15) * 400.0d) * dPow3) / (dPow3 + 27.13d);
        double d16 = (((dSignum * 11.0d) + ((-12.0d) * dSignum2)) + dSignum3) / 11.0d;
        double d17 = ((dSignum + dSignum2) - (dSignum3 + dSignum3)) / 9.0d;
        double degrees = Math.toDegrees(Math.atan2(d17, d16));
        if (degrees < AudioStats.AUDIO_AMPLITUDE_NONE) {
            degrees += 360.0d;
        } else if (degrees >= 360.0d) {
            degrees -= 360.0d;
        }
        double d18 = degrees;
        double d19 = dSignum2 * 20.0d;
        double radians = Math.toRadians(d18);
        double dPow4 = Math.pow((((((40.0d * dSignum) + d19) + dSignum3) / 20.0d) * zzjriVar.zzc()) / zzjriVar.zza(), zzjriVar.zzh() * 0.69d) * 100.0d;
        double d20 = dPow4 / 100.0d;
        double dSqrt = Math.sqrt(d20) * 5.797101449275363d * (zzjriVar.zza() + 4.0d) * zzjriVar.zzg();
        double dPow5 = Math.pow(1.64d - Math.pow(0.29d, zzjriVar.zzb()), 0.73d) * Math.pow((((((Math.cos(Math.toRadians(d18 < 20.14d ? d18 + 360.0d : d18) + 2.0d) + 3.8d) * 0.25d) * 3846.153846153846d) * zzjriVar.zzd()) * Math.hypot(d16, d17)) / (((((dSignum * 20.0d) + d19) + (dSignum3 * 21.0d)) / 20.0d) + 0.305d), 0.9d);
        double dSqrt2 = dPow5 * Math.sqrt(d20);
        double dZzg = zzjriVar.zzg() * dSqrt2;
        double dSqrt3 = Math.sqrt((dPow5 * 0.69d) / (zzjriVar.zza() + 4.0d)) * 50.0d;
        double dLog1p = Math.log1p(0.0228d * dZzg) * 43.859649122807014d;
        return new zzjrf(d18, dSqrt2, dPow4, dSqrt, dZzg, dSqrt3, (1.7000000000000002d * dPow4) / ((0.007d * dPow4) + 1.0d), dLog1p * Math.cos(radians), dLog1p * Math.sin(radians));
    }

    public final double zza() {
        return this.zzd;
    }

    public final double zzb() {
        return this.zze;
    }
}
