package com.google.android.gms.internal.wear_companion;

import androidx.camera.video.AudioStats;
import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes3.dex */
public final class zzjrg {
    private final double zza;
    private final double zzb;
    private final double zzc;
    private final int zzd;

    private zzjrg(int i) {
        this.zzd = i;
        int i2 = zzjrf.zzc;
        zzjrf zzjrfVarZzc = zzjrf.zzc(i, zzjri.zza);
        this.zza = zzjrfVarZzc.zza();
        this.zzb = zzjrfVarZzc.zzb();
        this.zzc = zzjrz.zzg(i);
    }

    public static zzjrg zza(double d, double d2, double d3) {
        int iZza;
        double d4;
        int i;
        int i2;
        int iZzh;
        int iZzg;
        double[] dArr;
        double[] dArr2;
        double d5;
        int i3;
        double dSqrt;
        double[] dArrZzf;
        int i4 = zzjrh.zze;
        if (d2 < 1.0E-4d || d3 < 1.0E-4d || d3 > 99.9999d) {
            int iZzk = zzjrz.zzk(zzjrz.zzh(d3));
            iZza = zzjrz.zza(iZzk, iZzk, iZzk);
        } else {
            double dZze = zzjsa.zze(d);
            double dZzh = zzjrz.zzh(d3);
            double d6 = 11.0d;
            double dSqrt2 = Math.sqrt(dZzh) * 11.0d;
            zzjri zzjriVar = zzjri.zza;
            double dPow = 1.0d / Math.pow(1.64d - Math.pow(0.29d, zzjriVar.zzb()), 0.73d);
            double d7 = (dZze / 180.0d) * 3.141592653589793d;
            double dCos = (Math.cos(d7 + 2.0d) + 3.8d) * 0.25d * 3846.153846153846d * zzjriVar.zzd();
            double dSin = Math.sin(d7);
            double dCos2 = Math.cos(d7);
            int i5 = 0;
            while (true) {
                if (i5 >= 5) {
                    d4 = d7;
                    i = 1;
                    break;
                }
                double d8 = d6;
                double d9 = dSqrt2 / 100.0d;
                if (d2 == AudioStats.AUDIO_AMPLITUDE_NONE || dSqrt2 == AudioStats.AUDIO_AMPLITUDE_NONE) {
                    d4 = d7;
                    dSqrt = 0.0d;
                } else {
                    dSqrt = d2 / Math.sqrt(d9);
                    d4 = d7;
                }
                double dPow2 = Math.pow(dSqrt * dPow, 1.1111111111111112d);
                i = 1;
                double dZza = (zzjriVar.zza() * Math.pow(d9, 1.4492753623188408d / zzjriVar.zzh())) / zzjriVar.zzc();
                double d10 = (((0.305d + dZza) * 23.0d) * dPow2) / (((23.0d * dCos) + ((dPow2 * d8) * dCos2)) + ((dPow2 * 108.0d) * dSin));
                double d11 = d10 * dCos2;
                double d12 = d10 * dSin;
                double d13 = dZza * 460.0d;
                dArrZzf = zzjsa.zzf(new double[]{zzjrh.zzi(((d13 + (451.0d * d11)) + (288.0d * d12)) / 1403.0d), zzjrh.zzi(((d13 - (891.0d * d11)) - (261.0d * d12)) / 1403.0d), zzjrh.zzi(((d13 - (d11 * 220.0d)) - (d12 * 6300.0d)) / 1403.0d)}, zzjrh.zzb);
                double d14 = dArrZzf[0];
                if (d14 < AudioStats.AUDIO_AMPLITUDE_NONE) {
                    break;
                }
                double d15 = dArrZzf[1];
                if (d15 < AudioStats.AUDIO_AMPLITUDE_NONE) {
                    break;
                }
                double d16 = dArrZzf[2];
                if (d16 >= AudioStats.AUDIO_AMPLITUDE_NONE) {
                    double[] dArr3 = zzjrh.zzc;
                    double d17 = (dArr3[0] * d14) + (dArr3[1] * d15) + (dArr3[2] * d16);
                    if (d17 <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                        break;
                    }
                    if (i5 == 4) {
                        break;
                    }
                    double d18 = d17 - dZzh;
                    if (Math.abs(d18) < 0.002d) {
                        break;
                    }
                    dSqrt2 -= (d18 * dSqrt2) / (d17 + d17);
                    i5++;
                    d6 = d8;
                    d7 = d4;
                } else {
                    break;
                }
            }
            iZza = (dArrZzf[0] > 100.01d || dArrZzf[1] > 100.01d || dArrZzf[2] > 100.01d) ? 0 : zzjrz.zzb(dArrZzf);
            if (iZza == 0) {
                double[] dArr4 = new double[3];
                double d19 = -1.0d;
                dArr4[0] = -1.0d;
                dArr4[i] = -1.0d;
                dArr4[2] = -1.0d;
                double[] dArr5 = dArr4;
                boolean z = false;
                int i6 = 0;
                double d20 = 0.0d;
                double d21 = 0.0d;
                int i7 = i;
                while (i6 < 12) {
                    double[] dArr6 = zzjrh.zzc;
                    double d22 = dArr6[0];
                    double d23 = dArr6[i];
                    double d24 = dArr6[2];
                    int i8 = i6 % 4;
                    double d25 = i6 % 2 == 0 ? 0.0d : 100.0d;
                    double d26 = d19;
                    double d27 = i8 <= i ? 0.0d : 100.0d;
                    if (i6 < 4) {
                        double d28 = ((dZzh - (d23 * d27)) - (d24 * d25)) / d22;
                        dArr = zzjrh.zzf(d28) ? new double[]{d28, d27, d25} : new double[]{d26, d26, d26};
                    } else if (i6 < 8) {
                        double d29 = ((dZzh - (d22 * d25)) - (d24 * d27)) / d23;
                        if (zzjrh.zzf(d29)) {
                            dArr2 = new double[]{d25, d29, d27};
                            dArr = dArr2;
                        } else {
                            dArr = new double[]{d26, d26, d26};
                        }
                    } else {
                        double d30 = ((dZzh - (d22 * d27)) - (d23 * d25)) / d24;
                        if (zzjrh.zzf(d30)) {
                            dArr2 = new double[]{d27, d25, d30};
                            dArr = dArr2;
                        } else {
                            dArr = new double[]{d26, d26, d26};
                        }
                    }
                    if (dArr[0] < AudioStats.AUDIO_AMPLITUDE_NONE) {
                        d5 = d4;
                        i3 = 1;
                    } else {
                        double dZzd = zzjrh.zzd(dArr);
                        if (!z) {
                            d5 = d4;
                            dArr4 = dArr;
                            dArr5 = dArr4;
                            d20 = dZzd;
                            d21 = d20;
                        } else if (i7 != 0 || zzjrh.zze(d20, dZzd, d21)) {
                            double d31 = d4;
                            double d32 = d20;
                            d20 = d32;
                            d5 = d31;
                            if (zzjrh.zze(d32, d31, dZzd)) {
                                dArr5 = dArr;
                                i7 = 0;
                                d21 = dZzd;
                            } else {
                                dArr4 = dArr;
                                i7 = 0;
                                d20 = dZzd;
                            }
                        } else {
                            d5 = d4;
                            i7 = 0;
                        }
                        i3 = 1;
                        z = true;
                    }
                    i6 += i3;
                    i = i3;
                    d4 = d5;
                    d19 = d26;
                }
                double d33 = d4;
                double[][] dArr7 = {dArr4, dArr5};
                double[] dArr8 = dArr7[0];
                double dZzd2 = zzjrh.zzd(dArr8);
                double[] dArr9 = dArr7[i];
                int i9 = 0;
                while (i9 < 3) {
                    double d34 = dArr8[i9];
                    double d35 = dArr9[i9];
                    if (d34 != d35) {
                        if (d34 < d35) {
                            iZzh = zzjrh.zzg(zzjrh.zzb(d34));
                            iZzg = zzjrh.zzh(zzjrh.zzb(dArr9[i9]));
                        } else {
                            iZzh = zzjrh.zzh(zzjrh.zzb(d34));
                            iZzg = zzjrh.zzg(zzjrh.zzb(dArr9[i9]));
                        }
                        int i10 = 0;
                        while (i10 < 8 && Math.abs(iZzg - iZzh) > 1) {
                            int iFloor = (int) Math.floor((iZzh + iZzg) / 2.0d);
                            double d36 = zzjrh.zzd[iFloor];
                            double d37 = dArr8[i9];
                            double d38 = d36 - d37;
                            double d39 = dArr9[i9] - d37;
                            double d40 = dArr8[0];
                            double d41 = d38 / d39;
                            double d42 = dArr8[1];
                            double d43 = dArr8[2];
                            double[] dArr10 = {d40 + ((dArr9[0] - d40) * d41), d42 + ((dArr9[1] - d42) * d41), d43 + ((dArr9[2] - d43) * d41)};
                            double dZzd3 = zzjrh.zzd(dArr10);
                            double d44 = dZzd2;
                            boolean zZze = zzjrh.zze(d44, d33, dZzd3);
                            double d45 = d44;
                            if (true == zZze) {
                                iZzg = iFloor;
                            }
                            if (true != zZze) {
                                iZzh = iFloor;
                            }
                            if (true == zZze) {
                                dArr9 = dArr10;
                            }
                            if (true != zZze) {
                                d45 = dZzd3;
                            }
                            if (true != zZze) {
                                dArr8 = dArr10;
                            }
                            i10++;
                            dZzd2 = d45;
                        }
                        i2 = 1;
                        dZzd2 = dZzd2;
                    } else {
                        i2 = 1;
                    }
                    i9 += i2;
                }
                iZza = zzjrz.zzb(new double[]{(dArr8[0] + dArr9[0]) / 2.0d, (dArr8[1] + dArr9[1]) / 2.0d, (dArr8[2] + dArr9[2]) / 2.0d});
            }
        }
        return new zzjrg(iZza);
    }

    public static zzjrg zzb(int i) {
        return new zzjrg(i);
    }

    public static boolean zzg(double d) {
        return d >= 250.0d && d < 270.0d;
    }

    public static boolean zzh(double d) {
        return d >= 105.0d && d < 125.0d;
    }

    public static boolean zzi(double d) {
        return d >= 170.0d && d < 207.0d;
    }

    public final String toString() {
        int iRound = (int) Math.round(this.zza);
        int iRound2 = (int) Math.round(this.zzb);
        int iRound3 = (int) Math.round(this.zzc);
        int length = String.valueOf(iRound).length();
        StringBuilder sb = new StringBuilder(length + 6 + String.valueOf(iRound2).length() + 2 + String.valueOf(iRound3).length() + 1);
        sb.append("HCT(");
        sb.append(iRound);
        sb.append(Consistents.SPLIT_DOS);
        sb.append(iRound2);
        sb.append(Consistents.SPLIT_DOS);
        sb.append(iRound3);
        sb.append(")");
        return sb.toString();
    }

    public final double zzc() {
        return this.zza;
    }

    public final double zzd() {
        return this.zzb;
    }

    public final double zze() {
        return this.zzc;
    }

    public final int zzf() {
        return this.zzd;
    }
}
