package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.camera.video.AudioStats;
import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Function;

/* loaded from: classes3.dex */
class zzjpl implements zzjqj {
    public static /* synthetic */ Double zzf(zzjqz zzjqzVar) {
        if (zzn(zzjqzVar)) {
            boolean z = zzjqzVar.zzb;
            return Double.valueOf(100.0d);
        }
        boolean z2 = zzjqzVar.zzb;
        return Double.valueOf(80.0d);
    }

    private static boolean zzn(zzjqz zzjqzVar) {
        return zzjqzVar.zzl == zzjre.zza;
    }

    @NonNull
    public zzjqx zza() {
        zzjqu zzjquVar = new zzjqu();
        zzjquVar.zza("surface_bright");
        zzjquVar.zzb(zzjpc.zza);
        zzjquVar.zzc(zzjpd.zza);
        zzjquVar.zzd(true);
        return zzjquVar.zzk();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public zzjqx zzb() {
        zzjqu zzjquVar = new zzjqu();
        zzjquVar.zza("primary");
        zzjquVar.zzb(zzjpg.zza);
        zzjquVar.zzc(zzjph.zza);
        zzjquVar.zzd(true);
        zzjquVar.zzf(new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjpi
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                boolean z = ((zzjqz) obj).zzb;
                return this.zza.zza();
            }
        });
        zzjquVar.zzh(zzjpj.zza);
        zzjquVar.zzi(new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjpk
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                zzjpl zzjplVar = this.zza;
                return new zzjrc(zzjplVar.zzc(), zzjplVar.zzb(), 10.0d, zzjrd.zze, false);
            }
        });
        return zzjquVar.zzk();
    }

    @NonNull
    public zzjqx zzc() {
        zzjqu zzjquVar = new zzjqu();
        zzjquVar.zza("primary_container");
        zzjquVar.zzb(zzjox.zza);
        zzjquVar.zzc(new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjoy
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzg((zzjqz) obj);
            }
        });
        zzjquVar.zzd(true);
        zzjquVar.zzf(new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjoz
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                boolean z = ((zzjqz) obj).zzb;
                return this.zza.zza();
            }
        });
        zzjquVar.zzh(zzjpa.zza);
        zzjquVar.zzi(new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjpb
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                zzjpl zzjplVar = this.zza;
                return new zzjrc(zzjplVar.zzc(), zzjplVar.zzb(), 10.0d, zzjrd.zze, false);
            }
        });
        return zzjquVar.zzk();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public zzjrg zzd(zzjqz zzjqzVar, zzjqx zzjqxVar) {
        Function function = zzjqxVar.zzb;
        return ((zzjrk) function.apply(zzjqzVar)).zzc(zze(zzjqzVar, zzjqxVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0160 A[PHI: r2
  0x0160: PHI (r2v10 double) = (r2v9 double), (r2v9 double), (r2v9 double), (r2v16 double) binds: [B:70:0x0149, B:72:0x014d, B:74:0x0151, B:76:0x015e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.wear_companion.zzjqj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double zze(zzjqz zzjqzVar, zzjqx zzjqxVar) {
        Function function;
        double dZzc;
        boolean z;
        double d;
        double dMax;
        Function function2;
        Function function3;
        double d2 = zzjqzVar.zzc;
        Function function4 = zzjqxVar.zzi;
        zzjrc zzjrcVar = function4 == null ? null : (zzjrc) function4.apply(zzjqzVar);
        boolean z2 = false;
        if (zzjrcVar == null) {
            double dDoubleValue = ((Double) zzjqxVar.zzc.apply(zzjqzVar)).doubleValue();
            Function function5 = zzjqxVar.zzf;
            if (function5 == null || function5.apply(zzjqzVar) == null || (function = zzjqxVar.zzh) == null || function.apply(zzjqzVar) == null) {
                return dDoubleValue;
            }
            double dZzb = ((zzjqx) function5.apply(zzjqzVar)).zzb(zzjqzVar);
            double dZza = ((zzjql) function.apply(zzjqzVar)).zza(AudioStats.AUDIO_AMPLITUDE_NONE);
            if (zzjot.zzb(dZzb, dDoubleValue) < dZza) {
                dDoubleValue = zzjqx.zzc(dZzb, dZza);
            }
            if (!zzjqxVar.zzd || dDoubleValue < 50.0d || dDoubleValue >= 60.0d) {
                dZzc = dDoubleValue;
            } else {
                dDoubleValue = 49.0d;
                if (zzjot.zzb(49.0d, dZzb) < dZza) {
                    dZzc = 60.0d;
                }
            }
            Function function6 = zzjqxVar.zzg;
            if (function6 != null && function6.apply(zzjqzVar) != null) {
                double dZzb2 = ((zzjqx) function5.apply(zzjqzVar)).zzb(zzjqzVar);
                double dZzb3 = ((zzjqx) function6.apply(zzjqzVar)).zzb(zzjqzVar);
                double dMax2 = Math.max(dZzb2, dZzb3);
                double dMin = Math.min(dZzb2, dZzb3);
                if (zzjot.zzb(dMax2, dZzc) < dZza || zzjot.zzb(dMin, dZzc) < dZza) {
                    dZzc = zzjot.zzc(dMax2, dZza);
                    double dZzd = zzjot.zzd(dMin, dZza);
                    ArrayList arrayList = new ArrayList();
                    if (dZzc != -1.0d) {
                        arrayList.add(Double.valueOf(dZzc));
                    }
                    if (dZzd != -1.0d) {
                        arrayList.add(Double.valueOf(dZzd));
                    }
                    if (!zzjqx.zzd(dZzb2) && !zzjqx.zzd(dZzb3)) {
                        return arrayList.size() == 1 ? ((Double) arrayList.get(0)).doubleValue() : dZzd == -1.0d ? AudioStats.AUDIO_AMPLITUDE_NONE : dZzd;
                    }
                    if (dZzc == -1.0d) {
                        return 100.0d;
                    }
                }
            }
            return dZzc;
        }
        zzjqx zzjqxVarZza = zzjrcVar.zza();
        zzjqx zzjqxVarZzb = zzjrcVar.zzb();
        double dZzc2 = zzjrcVar.zzc();
        int iZze = zzjrcVar.zze();
        boolean zZzd = zzjrcVar.zzd();
        if (iZze != zzjrd.zze) {
            int i = zzjrd.zza;
            int i2 = zzjrd.zza;
        } else {
            z2 = true;
        }
        zzjqx zzjqxVar2 = true != z2 ? zzjqxVarZzb : zzjqxVarZza;
        if (true == z2) {
            zzjqxVarZza = zzjqxVarZzb;
        }
        boolean zEquals = zzjqxVar.zza.equals(zzjqxVar2.zza);
        double d3 = 60.0d;
        double dDoubleValue2 = ((Double) zzjqxVar2.zzc.apply(zzjqzVar)).doubleValue();
        double dDoubleValue3 = ((Double) zzjqxVarZza.zzc.apply(zzjqzVar)).doubleValue();
        Function function7 = zzjqxVar.zzf;
        if (function7 == null || (function2 = zzjqxVar2.zzh) == null || (function3 = zzjqxVarZza.zzh) == null) {
            z = zZzd;
        } else {
            zzjqx zzjqxVar3 = (zzjqx) function7.apply(zzjqzVar);
            zzjql zzjqlVar = (zzjql) function2.apply(zzjqzVar);
            zzjql zzjqlVar2 = (zzjql) function3.apply(zzjqzVar);
            if (zzjqxVar3 != null && zzjqlVar != null && zzjqlVar2 != null) {
                z = zZzd;
                double dZza2 = zzjqlVar.zza(AudioStats.AUDIO_AMPLITUDE_NONE);
                double dZza3 = zzjqlVar2.zza(AudioStats.AUDIO_AMPLITUDE_NONE);
                double dZzb4 = zzjqxVar3.zzb(zzjqzVar);
                if (zzjot.zzb(dZzb4, dDoubleValue2) < dZza2) {
                    dDoubleValue2 = zzjqx.zzc(dZzb4, dZza2);
                }
                if (zzjot.zzb(dZzb4, dDoubleValue3) < dZza3) {
                    dDoubleValue3 = zzjqx.zzc(dZzb4, dZza3);
                }
            }
        }
        if (dDoubleValue3 - dDoubleValue2 < dZzc2) {
            dDoubleValue3 = zzjsa.zzc(AudioStats.AUDIO_AMPLITUDE_NONE, 100.0d, dDoubleValue2 + dZzc2);
            if (dDoubleValue3 - dDoubleValue2 < dZzc2) {
                dDoubleValue2 = zzjsa.zzc(AudioStats.AUDIO_AMPLITUDE_NONE, 100.0d, dDoubleValue3 - dZzc2);
            }
        }
        if (dDoubleValue2 < 50.0d || dDoubleValue2 >= 60.0d) {
            if (dDoubleValue3 < 50.0d || dDoubleValue3 >= 60.0d) {
                d3 = dDoubleValue2;
                d = dDoubleValue3;
            } else if (z) {
                dMax = Math.max(dDoubleValue3, dZzc2 + 60.0d);
            } else {
                d3 = dDoubleValue2;
                d = 60.0d;
            }
            return !zEquals ? d3 : d;
        }
        dMax = Math.max(dDoubleValue3, dZzc2 + 60.0d);
        d = dMax;
        if (!zEquals) {
        }
    }

    public final /* synthetic */ Double zzg(zzjqz zzjqzVar) {
        int i = zzjqzVar.zzl;
        return (i == zzjre.zzf || i == zzjre.zzg) ? Double.valueOf(zzjqzVar.zza.zze()) : zzn(zzjqzVar) ? Double.valueOf(85.0d) : Double.valueOf(30.0d);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public zzjrk zzh(int i, zzjrg zzjrgVar, boolean z, int i2, double d) {
        int[] iArr = zzjow.zza;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
            case 2:
                return zzjrk.zzb(zzjrgVar.zzc(), zzjrgVar.zzd());
            case 3:
                return zzjrk.zzb(zzjsa.zze(zzjrgVar.zzc() - 50.0d), 48.0d);
            case 4:
                return zzjrk.zzb(zzjrgVar.zzc(), AudioStats.AUDIO_AMPLITUDE_NONE);
            case 5:
                return zzjrk.zzb(zzjrgVar.zzc(), 12.0d);
            case 6:
                return zzjrk.zzb(zzjrgVar.zzc(), 48.0d);
            case 7:
                return zzjrk.zzb(zzjrgVar.zzc(), 36.0d);
            case 8:
                return zzjrk.zzb(zzjsa.zze(zzjrgVar.zzc() + 240.0d), 40.0d);
            case 9:
                return zzjrk.zzb(zzjrgVar.zzc(), 200.0d);
            default:
                throw new RuntimeException(null, null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public zzjrk zzi(int i, zzjrg zzjrgVar, boolean z, int i2, double d) {
        int[] iArr = zzjow.zza;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
            case 2:
                return zzjrk.zzb(zzjrgVar.zzc(), Math.max(zzjrgVar.zzd() - 32.0d, zzjrgVar.zzd() * 0.5d));
            case 3:
                return zzjrk.zzb(zzjsa.zze(zzjrgVar.zzc() - 50.0d), 36.0d);
            case 4:
                return zzjrk.zzb(zzjrgVar.zzc(), AudioStats.AUDIO_AMPLITUDE_NONE);
            case 5:
                return zzjrk.zzb(zzjrgVar.zzc(), 8.0d);
            case 6:
                return zzjrk.zzb(zzjrgVar.zzc(), 16.0d);
            case 7:
                return zzjrk.zzb(zzjrgVar.zzc(), 16.0d);
            case 8:
                return zzjrk.zzb(zzjqz.zzb(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d}, new double[]{45.0d, 95.0d, 45.0d, 20.0d, 45.0d, 90.0d, 45.0d, 45.0d, 45.0d}), 24.0d);
            case 9:
                return zzjrk.zzb(zzjqz.zzb(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d}, new double[]{18.0d, 15.0d, 10.0d, 12.0d, 15.0d, 18.0d, 15.0d, 12.0d, 12.0d}), 24.0d);
            default:
                throw new RuntimeException(null, null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public zzjrk zzj(int i, zzjrg zzjrgVar, boolean z, int i2, double d) {
        int[] iArr = zzjow.zza;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return zzjrk.zza(zzjou.zza((zzjrg) new zzjry(zzjrgVar).zzb(3, 6).get(2)));
            case 2:
                return zzjrk.zza(zzjou.zza(new zzjry(zzjrgVar).zza()));
            case 3:
                return zzjrk.zzb(zzjrgVar.zzc(), 36.0d);
            case 4:
                return zzjrk.zzb(zzjrgVar.zzc(), AudioStats.AUDIO_AMPLITUDE_NONE);
            case 5:
                return zzjrk.zzb(zzjrgVar.zzc(), 16.0d);
            case 6:
            case 7:
                return zzjrk.zzb(zzjsa.zze(zzjrgVar.zzc() + 60.0d), 24.0d);
            case 8:
                return zzjrk.zzb(zzjqz.zzb(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 21.0d, 51.0d, 121.0d, 151.0d, 191.0d, 271.0d, 321.0d, 360.0d}, new double[]{120.0d, 120.0d, 20.0d, 45.0d, 20.0d, 15.0d, 20.0d, 120.0d, 120.0d}), 32.0d);
            case 9:
                return zzjrk.zzb(zzjqz.zzb(zzjrgVar, new double[]{AudioStats.AUDIO_AMPLITUDE_NONE, 41.0d, 61.0d, 101.0d, 131.0d, 181.0d, 251.0d, 301.0d, 360.0d}, new double[]{35.0d, 30.0d, 20.0d, 25.0d, 30.0d, 35.0d, 30.0d, 25.0d, 25.0d}), 32.0d);
            default:
                throw new RuntimeException(null, null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public zzjrk zzk(int i, zzjrg zzjrgVar, boolean z, int i2, double d) {
        int[] iArr = zzjow.zza;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
            case 2:
                return zzjrk.zzb(zzjrgVar.zzc(), zzjrgVar.zzd() / 8.0d);
            case 3:
                return zzjrk.zzb(zzjrgVar.zzc(), 10.0d);
            case 4:
                return zzjrk.zzb(zzjrgVar.zzc(), AudioStats.AUDIO_AMPLITUDE_NONE);
            case 5:
                return zzjrk.zzb(zzjrgVar.zzc(), 2.0d);
            case 6:
                return zzjrk.zzb(zzjrgVar.zzc(), AudioStats.AUDIO_AMPLITUDE_NONE);
            case 7:
                return zzjrk.zzb(zzjrgVar.zzc(), 6.0d);
            case 8:
                return zzjrk.zzb(zzjsa.zze(zzjrgVar.zzc() + 15.0d), 8.0d);
            case 9:
                return zzjrk.zzb(zzjrgVar.zzc(), 10.0d);
            default:
                throw new RuntimeException(null, null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public zzjrk zzl(int i, zzjrg zzjrgVar, boolean z, int i2, double d) {
        int[] iArr = zzjow.zza;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
                return zzjrk.zzb(zzjrgVar.zzc(), (zzjrgVar.zzd() / 8.0d) + 4.0d);
            case 2:
                return zzjrk.zzb(zzjrgVar.zzc(), (zzjrgVar.zzd() / 8.0d) + 4.0d);
            case 3:
                return zzjrk.zzb(zzjrgVar.zzc(), 16.0d);
            case 4:
                return zzjrk.zzb(zzjrgVar.zzc(), AudioStats.AUDIO_AMPLITUDE_NONE);
            case 5:
                return zzjrk.zzb(zzjrgVar.zzc(), 2.0d);
            case 6:
                return zzjrk.zzb(zzjrgVar.zzc(), AudioStats.AUDIO_AMPLITUDE_NONE);
            case 7:
                return zzjrk.zzb(zzjrgVar.zzc(), 8.0d);
            case 8:
                return zzjrk.zzb(zzjsa.zze(zzjrgVar.zzc() + 15.0d), 12.0d);
            case 9:
                return zzjrk.zzb(zzjrgVar.zzc(), 12.0d);
            default:
                throw new RuntimeException(null, null);
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjqj
    @NonNull
    public Optional zzm(int i, zzjrg zzjrgVar, boolean z, int i2, double d) {
        int[] iArr = zzjow.zza;
        if (i == 0) {
            throw null;
        }
        switch (iArr[i - 1]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return Optional.empty();
            default:
                throw new RuntimeException(null, null);
        }
    }
}
