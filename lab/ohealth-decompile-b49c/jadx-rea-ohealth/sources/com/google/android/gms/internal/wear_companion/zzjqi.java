package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Function;

/* loaded from: classes3.dex */
final class zzjqi extends zzjpl {
    private static double zzA(zzjrg zzjrgVar, boolean z, int i) {
        double dZzy = zzy(zzjrgVar);
        if (i == zzjqy.zza) {
            return true != zzjrg.zzh(dZzy) ? 14 : 6;
        }
        return 12.0d;
    }

    private static double zzB(zzjrg zzjrgVar, int i) {
        double dZzz = zzz(zzjrgVar);
        if (i == zzjqy.zza) {
            return 28.0d;
        }
        return true != zzjrg.zzg(dZzz) ? 20 : 28;
    }

    public static /* synthetic */ Double zzp(zzjqz zzjqzVar) {
        double d;
        int i = zzjqzVar.zzl;
        int i2 = zzjre.zzb;
        Double dValueOf = Double.valueOf(80.0d);
        if (i == i2) {
            return zzjqzVar.zzm == zzjqy.zza ? dValueOf : Double.valueOf(90.0d);
        }
        if (i == zzjre.zzc) {
            return zzjqzVar.zzm == zzjqy.zza ? dValueOf : Double.valueOf(zzv(zzjqzVar.zzd, AudioStats.AUDIO_AMPLITUDE_NONE, 90.0d, 1.0d));
        }
        double d2 = 98.0d;
        if (i != zzjre.zze) {
            zzjrk zzjrkVar = zzjqzVar.zzd;
            return Double.valueOf(zzv(zzjrkVar, AudioStats.AUDIO_AMPLITUDE_NONE, true != zzjrg.zzi(zzjrkVar.zze()) ? 98.0d : 88.0d, 1.0d));
        }
        zzjrk zzjrkVar2 = zzjqzVar.zzd;
        if (!zzjrg.zzh(zzjrkVar2.zze())) {
            if (zzjrg.zzi(zzjrkVar2.zze())) {
                d = 88.0d;
            }
            return Double.valueOf(zzv(zzjrkVar2, AudioStats.AUDIO_AMPLITUDE_NONE, d, 1.0d));
        }
        d2 = 25.0d;
        d = d2;
        return Double.valueOf(zzv(zzjrkVar2, AudioStats.AUDIO_AMPLITUDE_NONE, d, 1.0d));
    }

    public static /* synthetic */ Double zzr(zzjqz zzjqzVar) {
        int i = zzjqzVar.zzl;
        return i == zzjre.zzb ? Double.valueOf(85.0d) : i == zzjre.zzc ? Double.valueOf(zzv(zzjqzVar.zzd, AudioStats.AUDIO_AMPLITUDE_NONE, 90.0d, 1.0d)) : Double.valueOf(zzv(zzjqzVar.zzd, AudioStats.AUDIO_AMPLITUDE_NONE, 100.0d, 1.0d));
    }

    public static /* synthetic */ Double zzt(zzjqz zzjqzVar) {
        int i;
        int i2 = zzjqzVar.zzm;
        int i3 = zzjqy.zzb;
        Double dValueOf = Double.valueOf(30.0d);
        return (i2 == i3 || (i = zzjqzVar.zzl) == zzjre.zzb) ? dValueOf : i == zzjre.zzc ? Double.valueOf(zzw(zzjqzVar.zzd, 35.0d, 93.0d)) : i == zzjre.zze ? Double.valueOf(zzv(zzjqzVar.zzd, 30.0d, 93.0d, 1.0d)) : Double.valueOf(zzw(zzjqzVar.zzd, 66.0d, 93.0d));
    }

    private static double zzu(double d, double d2, double d3, boolean z) {
        double d4;
        zzjrg zzjrgVarZza = zzjrg.zza(d, d2, d3);
        loop0: while (true) {
            d4 = d3;
            while (zzjrgVarZza.zzd() < d2 && d3 >= AudioStats.AUDIO_AMPLITUDE_NONE && d3 <= 100.0d) {
                d3 += true != z ? 1.0d : -1.0d;
                zzjrg zzjrgVarZza2 = zzjrg.zza(d, d2, d3);
                double dZzd = zzjrgVarZza.zzd();
                double dZzd2 = zzjrgVarZza2.zzd();
                if (dZzd < dZzd2) {
                    zzjrgVarZza = zzjrgVarZza2;
                }
                if (dZzd < dZzd2) {
                    break;
                }
            }
        }
        return d4;
    }

    private static double zzv(zzjrk zzjrkVar, double d, double d2, double d3) {
        return zzjsa.zzc(d, d2, zzu(zzjrkVar.zze(), zzjrkVar.zzd(), 100.0d, true));
    }

    private static double zzw(zzjrk zzjrkVar, double d, double d2) {
        return zzjsa.zzc(d, 93.0d, zzu(zzjrkVar.zze(), zzjrkVar.zzd(), AudioStats.AUDIO_AMPLITUDE_NONE, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001e A[PHI: r5
  0x001e: PHI (r5v3 double) = (r5v0 double), (r5v1 double) binds: [B:11:0x001c, B:14:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzjql zzx(double d) {
        double d2;
        double d3;
        double d4;
        double d5 = 3.0d;
        double d6 = 4.5d;
        if (d != 1.5d) {
            if (d == 3.0d) {
                d4 = 7.0d;
                d2 = 3.0d;
                d3 = 4.5d;
            } else {
                d5 = 11.0d;
                if (d == 4.5d) {
                    d3 = 7.0d;
                    d4 = 11.0d;
                    d2 = d6;
                } else {
                    d6 = 6.0d;
                    if (d != 6.0d) {
                        d6 = 21.0d;
                        if (d == 7.0d) {
                            d2 = 7.0d;
                        } else if (d == 9.0d) {
                            d3 = 11.0d;
                            d4 = 21.0d;
                            d2 = 9.0d;
                        } else {
                            if (d == 11.0d) {
                                return new zzjql(11.0d, 11.0d, 21.0d, 21.0d);
                            }
                            if (d == 21.0d) {
                                return new zzjql(21.0d, 21.0d, 21.0d, 21.0d);
                            }
                            d2 = d;
                            d3 = 7.0d;
                            d4 = d6;
                        }
                    }
                }
            }
            return new zzjql(d2, d2, d3, d4);
        }
        d2 = 1.5d;
        d3 = d5;
        d4 = d6;
        return new zzjql(d2, d2, d3, d4);
    }

    private static double zzy(zzjrg zzjrgVar) {
        return zzjqz.zzb(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 71.0d, 124.0d, 253.0d, 278.0d, 300.0d, 360.0d}, new double[]{10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE, 10.0d, AudioStats.AUDIO_AMPLITUDE_NONE});
    }

    private static double zzz(zzjrg zzjrgVar) {
        return zzjqz.zzb(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 38.0d, 105.0d, 140.0d, 333.0d, 360.0d}, new double[]{-14.0d, 10.0d, -14.0d, 10.0d, -14.0d});
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjpl
    @NonNull
    public final zzjqx zza() {
        zzjqu zzjquVar = new zzjqu();
        zzjquVar.zza("surface_bright");
        zzjquVar.zzb(zzjqa.zza);
        zzjquVar.zzc(zzjqb.zza);
        zzjquVar.zzd(true);
        zzjquVar.zze(zzjqc.zza);
        return super.zza().zze().zzl(zzjov.zzb, zzjquVar.zzk()).zzk();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjpl, com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public final zzjqx zzb() {
        zzjqu zzjquVar = new zzjqu();
        zzjquVar.zza("primary");
        zzjquVar.zzb(zzjqg.zza);
        zzjquVar.zzc(zzjqh.zza);
        zzjquVar.zzd(true);
        zzjquVar.zzf(new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjpn
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                int i = ((zzjqz) obj).zzm;
                zzjqi zzjqiVar = this.zza;
                return i == zzjqy.zza ? zzjqiVar.zza() : zzjqiVar.zzn();
            }
        });
        zzjquVar.zzh(zzjpo.zza);
        zzjquVar.zzi(new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjpp
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                if (((zzjqz) obj).zzm != zzjqy.zza) {
                    return null;
                }
                zzjqi zzjqiVar = this.zza;
                return new zzjrc(zzjqiVar.zzc(), zzjqiVar.zzb(), 5.0d, zzjrd.zzd, zzjrb.zzc);
            }
        });
        return super.zzb().zze().zzl(zzjov.zzb, zzjquVar.zzk()).zzk();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjpl
    @NonNull
    public final zzjqx zzc() {
        zzjqu zzjquVar = new zzjqu();
        zzjquVar.zza("primary_container");
        zzjquVar.zzb(zzjpv.zza);
        zzjquVar.zzc(zzjpw.zza);
        zzjquVar.zzd(true);
        zzjquVar.zzf(new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjpx
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                if (((zzjqz) obj).zzm == zzjqy.zza) {
                    return this.zza.zza();
                }
                return null;
            }
        });
        zzjquVar.zzi(new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjpy
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                if (((zzjqz) obj).zzm != zzjqy.zzb) {
                    return null;
                }
                zzjqi zzjqiVar = this.zza;
                return new zzjrc(zzjqiVar.zzc(), zzjqiVar.zzo(), 10.0d, zzjrd.zza, zzjrb.zzc);
            }
        });
        zzjquVar.zzh(zzjpz.zza);
        return super.zzc().zze().zzl(zzjov.zzb, zzjquVar.zzk()).zzk();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjpl, com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public final zzjrg zzd(zzjqz zzjqzVar, zzjqx zzjqxVar) {
        zzjrk zzjrkVar = (zzjrk) zzjqxVar.zzb.apply(zzjqzVar);
        double dZze = zze(zzjqzVar, zzjqxVar);
        double dZze2 = zzjrkVar.zze();
        Function function = zzjqxVar.zze;
        return zzjrg.zza(dZze2, zzjrkVar.zzd() * (function == null ? 1.0d : ((Double) function.apply(zzjqzVar)).doubleValue()), dZze);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjpl, com.google.android.gms.internal.wear_companion.zzjqj
    public final double zze(zzjqz zzjqzVar, zzjqx zzjqxVar) {
        Function function;
        double dZzc;
        Function function2;
        double d;
        Function function3 = zzjqxVar.zzi;
        zzjrc zzjrcVar = function3 == null ? null : (zzjrc) function3.apply(zzjqzVar);
        if (zzjrcVar == null) {
            double dDoubleValue = ((Double) zzjqxVar.zzc.apply(zzjqzVar)).doubleValue();
            Function function4 = zzjqxVar.zzf;
            if (function4 != null && function4.apply(zzjqzVar) != null && (function = zzjqxVar.zzh) != null && function.apply(zzjqzVar) != null) {
                double dZzb = ((zzjqx) function4.apply(zzjqzVar)).zzb(zzjqzVar);
                zzjql zzjqlVar = (zzjql) function.apply(zzjqzVar);
                double d2 = zzjqzVar.zzc;
                double dZza = zzjqlVar.zza(AudioStats.AUDIO_AMPLITUDE_NONE);
                if (zzjot.zzb(dZzb, dDoubleValue) < dZza) {
                    dDoubleValue = zzjqx.zzc(dZzb, dZza);
                }
                double dZzc2 = dDoubleValue;
                if (zzjqxVar.zzd && !zzjqxVar.zza.endsWith("_fixed_dim")) {
                    dZzc2 = dZzc2 >= 57.0d ? zzjsa.zzc(65.0d, 100.0d, dZzc2) : zzjsa.zzc(AudioStats.AUDIO_AMPLITUDE_NONE, 49.0d, dZzc2);
                }
                dDoubleValue = dZzc2;
                Function function5 = zzjqxVar.zzg;
                if (function5 != null && function5.apply(zzjqzVar) != null) {
                    double dZzb2 = ((zzjqx) function4.apply(zzjqzVar)).zzb(zzjqzVar);
                    double dZzb3 = ((zzjqx) function5.apply(zzjqzVar)).zzb(zzjqzVar);
                    double dMax = Math.max(dZzb2, dZzb3);
                    double dMin = Math.min(dZzb2, dZzb3);
                    if (zzjot.zzb(dMax, dDoubleValue) < dZza || zzjot.zzb(dMin, dDoubleValue) < dZza) {
                        dDoubleValue = zzjot.zzc(dMax, dZza);
                        double dZzd = zzjot.zzd(dMin, dZza);
                        ArrayList arrayList = new ArrayList();
                        if (dDoubleValue != -1.0d) {
                            arrayList.add(Double.valueOf(dDoubleValue));
                        }
                        if (dZzd != -1.0d) {
                            arrayList.add(Double.valueOf(dZzd));
                        }
                        if (!zzjqx.zzd(dZzb2) && !zzjqx.zzd(dZzb3)) {
                            return arrayList.size() == 1 ? ((Double) arrayList.get(0)).doubleValue() : dZzd < AudioStats.AUDIO_AMPLITUDE_NONE ? AudioStats.AUDIO_AMPLITUDE_NONE : dZzd;
                        }
                        if (dDoubleValue < AudioStats.AUDIO_AMPLITUDE_NONE) {
                            return 100.0d;
                        }
                    }
                }
            }
            return dDoubleValue;
        }
        zzjqx zzjqxVarZza = zzjrcVar.zza();
        zzjqx zzjqxVarZzb = zzjrcVar.zzb();
        int iZze = zzjrcVar.zze();
        int iZzf = zzjrcVar.zzf();
        if (iZze == zzjrd.zza) {
            dZzc = -zzjrcVar.zzc();
        } else if (iZze == zzjrd.zzd) {
            boolean z = zzjqzVar.zzb;
            dZzc = -zzjrcVar.zzc();
        } else {
            if (iZze == zzjrd.zzc) {
                boolean z2 = zzjqzVar.zzb;
            }
            dZzc = zzjrcVar.zzc();
        }
        String str = zzjqxVar.zza;
        boolean zEquals = str.equals(zzjqxVarZza.zza);
        zzjqx zzjqxVar2 = true != zEquals ? zzjqxVarZzb : zzjqxVarZza;
        if (true == zEquals) {
            zzjqxVarZza = zzjqxVarZzb;
        }
        double dDoubleValue2 = ((Double) zzjqxVar2.zzc.apply(zzjqzVar)).doubleValue();
        double dZzb4 = zzjqxVarZza.zzb(zzjqzVar);
        int i = true != zEquals ? -1 : 1;
        int[] iArr = zzjpm.zza;
        int i2 = iZzf - 1;
        if (iZzf == 0) {
            throw null;
        }
        int i3 = iArr[i2];
        double d3 = dZzc * i;
        if (i3 == 1) {
            dDoubleValue2 = zzjsa.zzc(AudioStats.AUDIO_AMPLITUDE_NONE, 100.0d, dZzb4 + d3);
        } else if (i3 == 2) {
            double d4 = dZzb4 + d3;
            if (d3 <= AudioStats.AUDIO_AMPLITUDE_NONE) {
                d4 = dZzb4;
                dZzb4 = d4;
            }
            dDoubleValue2 = zzjsa.zzc(AudioStats.AUDIO_AMPLITUDE_NONE, 100.0d, zzjsa.zzc(dZzb4, d4, dDoubleValue2));
        } else if (i3 == 3) {
            double d5 = dZzb4 + d3;
            if (d3 > AudioStats.AUDIO_AMPLITUDE_NONE) {
                d = 100.0d;
            } else {
                d = d5;
                d5 = 0.0d;
            }
            dDoubleValue2 = zzjsa.zzc(d5, d, dDoubleValue2);
        }
        double dZzc3 = dDoubleValue2;
        Function function6 = zzjqxVar.zzf;
        if (function6 != null && (function2 = zzjqxVar.zzh) != null) {
            zzjqx zzjqxVar3 = (zzjqx) function6.apply(zzjqzVar);
            zzjql zzjqlVar2 = (zzjql) function2.apply(zzjqzVar);
            if (zzjqxVar3 != null && zzjqlVar2 != null) {
                double dZzb5 = zzjqxVar3.zzb(zzjqzVar);
                double d6 = zzjqzVar.zzc;
                double dZza2 = zzjqlVar2.zza(AudioStats.AUDIO_AMPLITUDE_NONE);
                if (zzjot.zzb(dZzb5, dZzc3) < dZza2) {
                    dZzc3 = zzjqx.zzc(dZzb5, dZza2);
                }
            }
        }
        double d7 = dZzc3;
        return (!zzjqxVar.zzd || str.endsWith("_fixed_dim")) ? d7 : d7 >= 57.0d ? zzjsa.zzc(65.0d, 100.0d, d7) : zzjsa.zzc(AudioStats.AUDIO_AMPLITUDE_NONE, 49.0d, d7);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjpl, com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public final zzjrk zzh(int i, zzjrg zzjrgVar, boolean z, int i2, double d) {
        int[] iArr = zzjpm.zzb;
        if (i == 0) {
            throw null;
        }
        int i3 = iArr[i - 1];
        if (i3 != 1) {
            if (i3 == 2) {
                return zzjrk.zzb(zzjrgVar.zzc(), i2 == zzjqy.zza ? 26.0d : 32.0d);
            }
            if (i3 == 3) {
                return zzjrk.zzb(zzjrgVar.zzc(), i2 == zzjqy.zza ? 36.0d : 40.0d);
            }
            if (i3 != 4) {
                return super.zzh(i, zzjrgVar, true, i2, AudioStats.AUDIO_AMPLITUDE_NONE);
            }
            return zzjrk.zzb(zzjrgVar.zzc(), i2 == zzjqy.zza ? 74.0d : 56.0d);
        }
        double dZzc = zzjrgVar.zzc();
        int i4 = 12;
        if (i2 == zzjqy.zza) {
            if (true != zzjrg.zzg(zzjrgVar.zzc())) {
                i4 = 8;
            }
        } else if (true == zzjrg.zzg(zzjrgVar.zzc())) {
            i4 = 16;
        }
        return zzjrk.zzb(dZzc, i4);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjpl, com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public final zzjrk zzi(int i, zzjrg zzjrgVar, boolean z, int i2, double d) {
        int i3 = 6;
        int[] iArr = zzjpm.zzb;
        if (i == 0) {
            throw null;
        }
        int i4 = iArr[i - 1];
        if (i4 != 1) {
            if (i4 == 2) {
                return zzjrk.zzb(zzjrgVar.zzc(), 16.0d);
            }
            if (i4 == 3) {
                return zzjrk.zzb(zzjqz.zzb(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 105.0d, 140.0d, 204.0d, 253.0d, 278.0d, 300.0d, 333.0d, 360.0d}, new double[]{-160.0d, 155.0d, -100.0d, 96.0d, -96.0d, -156.0d, -165.0d, -160.0d}), i2 != zzjqy.zza ? 24.0d : 16.0d);
            }
            if (i4 != 4) {
                return super.zzi(i, zzjrgVar, true, i2, AudioStats.AUDIO_AMPLITUDE_NONE);
            }
            return zzjrk.zzb(zzjqz.zzb(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 38.0d, 105.0d, 140.0d, 333.0d, 360.0d}, new double[]{-14.0d, 10.0d, -14.0d, 10.0d, -14.0d}), i2 == zzjqy.zza ? 56.0d : 36.0d);
        }
        double dZzc = zzjrgVar.zzc();
        if (i2 == zzjqy.zza) {
            if (true != zzjrg.zzg(zzjrgVar.zzc())) {
                i3 = 4;
            }
        } else if (true == zzjrg.zzg(zzjrgVar.zzc())) {
            i3 = 10;
        }
        return zzjrk.zzb(dZzc, i3);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjpl, com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public final zzjrk zzj(int i, zzjrg zzjrgVar, boolean z, int i2, double d) {
        int[] iArr = zzjpm.zzb;
        if (i == 0) {
            throw null;
        }
        int i3 = iArr[i - 1];
        if (i3 == 1) {
            return zzjrk.zzb(zzjqz.zzb(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 38.0d, 105.0d, 161.0d, 204.0d, 278.0d, 333.0d, 360.0d}, new double[]{-32.0d, 26.0d, 10.0d, -39.0d, 24.0d, -15.0d, -32.0d}), i2 != zzjqy.zza ? 36.0d : 20.0d);
        }
        if (i3 != 2) {
            return i3 != 3 ? i3 != 4 ? super.zzj(i, zzjrgVar, true, i2, AudioStats.AUDIO_AMPLITUDE_NONE) : zzjrk.zzb(zzjqz.zzb(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 38.0d, 71.0d, 105.0d, 140.0d, 161.0d, 253.0d, 333.0d, 360.0d}, new double[]{-72.0d, 35.0d, 24.0d, -24.0d, 62.0d, 50.0d, 62.0d, -72.0d}), 56.0d) : zzjrk.zzb(zzjqz.zzb(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 105.0d, 140.0d, 204.0d, 253.0d, 278.0d, 300.0d, 333.0d, 360.0d}, new double[]{-165.0d, 160.0d, -105.0d, 101.0d, -101.0d, -160.0d, -170.0d, -165.0d}), 48.0d);
        }
        return zzjrk.zzb(zzjqz.zzb(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 20.0d, 71.0d, 161.0d, 333.0d, 360.0d}, new double[]{-40.0d, 48.0d, -32.0d, 40.0d, -32.0d}), i2 == zzjqy.zza ? 28.0d : 32.0d);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjpl, com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public final zzjrk zzk(int i, zzjrg zzjrgVar, boolean z, int i2, double d) {
        int[] iArr = zzjpm.zzb;
        if (i == 0) {
            throw null;
        }
        int i3 = iArr[i - 1];
        if (i3 == 1) {
            return zzjrk.zzb(zzjrgVar.zzc(), i2 == zzjqy.zza ? 1.4d : 6.0d);
        }
        if (i3 != 2) {
            return i3 != 3 ? i3 != 4 ? super.zzk(i, zzjrgVar, true, i2, AudioStats.AUDIO_AMPLITUDE_NONE) : zzjrk.zzb(zzz(zzjrgVar), zzB(zzjrgVar, i2)) : zzjrk.zzb(zzy(zzjrgVar), zzA(zzjrgVar, true, i2));
        }
        return zzjrk.zzb(zzjrgVar.zzc(), i2 == zzjqy.zza ? 5.0d : 10.0d);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjpl, com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public final zzjrk zzl(int i, zzjrg zzjrgVar, boolean z, int i2, double d) {
        int[] iArr = zzjpm.zzb;
        if (i == 0) {
            throw null;
        }
        int i3 = iArr[i - 1];
        if (i3 == 1) {
            return zzjrk.zzb(zzjrgVar.zzc(), (i2 == zzjqy.zza ? 1.4d : 6.0d) * 2.2d);
        }
        if (i3 == 2) {
            return zzjrk.zzb(zzjrgVar.zzc(), (i2 == zzjqy.zza ? 5 : 10) * 1.7d);
        }
        if (i3 != 3) {
            return i3 != 4 ? super.zzl(i, zzjrgVar, true, i2, AudioStats.AUDIO_AMPLITUDE_NONE) : zzjrk.zzb(zzz(zzjrgVar), zzB(zzjrgVar, i2) * 1.29d);
        }
        double dZzy = zzy(zzjrgVar);
        double dZzA = zzA(zzjrgVar, true, i2);
        double d2 = 2.3d;
        if (dZzy >= 105.0d && dZzy < 125.0d) {
            d2 = 1.6d;
        }
        return zzjrk.zzb(dZzy, dZzA * d2);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjpl, com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public final Optional zzm(int i, zzjrg zzjrgVar, boolean z, int i2, double d) {
        double dZza = zzjqz.zza(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 3.0d, 13.0d, 23.0d, 33.0d, 43.0d, 153.0d, 273.0d, 360.0d}, new double[]{12.0d, 22.0d, 32.0d, 12.0d, 22.0d, 32.0d, 22.0d, 12.0d});
        int[] iArr = zzjpm.zzb;
        if (i == 0) {
            throw null;
        }
        int i3 = iArr[i - 1];
        if (i3 == 1) {
            return Optional.of(zzjrk.zzb(dZza, i2 == zzjqy.zza ? 50.0d : 40.0d));
        }
        if (i3 == 2) {
            return Optional.of(zzjrk.zzb(dZza, i2 == zzjqy.zza ? 60.0d : 48.0d));
        }
        if (i3 == 3) {
            return Optional.of(zzjrk.zzb(dZza, i2 == zzjqy.zza ? 64.0d : 48.0d));
        }
        if (i3 != 4) {
            return super.zzm(i, zzjrgVar, true, i2, AudioStats.AUDIO_AMPLITUDE_NONE);
        }
        return Optional.of(zzjrk.zzb(dZza, i2 == zzjqy.zza ? 80.0d : 60.0d));
    }

    @NonNull
    public final zzjqx zzn() {
        zzjqu zzjquVar = new zzjqu();
        zzjquVar.zza("surface_container_high");
        zzjquVar.zzb(zzjqd.zza);
        zzjquVar.zzc(zzjqe.zza);
        zzjquVar.zzd(true);
        zzjquVar.zze(zzjqf.zza);
        zzjqx zzjqxVarZzk = zzjquVar.zzk();
        zzjqu zzjquVar2 = new zzjqu();
        zzjquVar2.zza("surface_container_high");
        zzjquVar2.zzb(zzjpe.zza);
        zzjquVar2.zzc(zzjpf.zza);
        zzjquVar2.zzd(true);
        return zzjquVar2.zzk().zze().zzl(zzjov.zzb, zzjqxVarZzk).zzk();
    }

    @NonNull
    public final zzjqx zzo() {
        zzjqu zzjquVar = new zzjqu();
        zzjquVar.zza("primary_dim");
        zzjquVar.zzb(zzjpq.zza);
        zzjquVar.zzc(zzjpr.zza);
        zzjquVar.zzd(true);
        zzjquVar.zzf(new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjps
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzn();
            }
        });
        zzjquVar.zzh(zzjpt.zza);
        zzjquVar.zzi(new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjpu
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                zzjqi zzjqiVar = this.zza;
                return new zzjrc(zzjqiVar.zzo(), zzjqiVar.zzb(), 5.0d, zzjrd.zza, zzjrb.zzc);
            }
        });
        return zzjquVar.zzk();
    }
}
