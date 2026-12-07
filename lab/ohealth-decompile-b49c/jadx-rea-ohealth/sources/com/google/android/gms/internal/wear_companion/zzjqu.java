package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.media3.exoplayer.offline.DownloadService;
import java.util.function.Function;

/* loaded from: classes3.dex */
public final class zzjqu {
    private String zza;
    private Function zzb;
    private Function zzc;
    private boolean zzd;
    private Function zze;
    private Function zzf;
    private Function zzg;
    private Function zzh;
    private Function zzi;
    private Function zzj;

    public final zzjqu zza(@NonNull String str) {
        this.zza = str;
        return this;
    }

    public final zzjqu zzb(@NonNull Function function) {
        this.zzb = function;
        return this;
    }

    public final zzjqu zzc(@NonNull Function function) {
        this.zzc = function;
        return this;
    }

    public final zzjqu zzd(boolean z) {
        this.zzd = z;
        return this;
    }

    public final zzjqu zze(@NonNull Function function) {
        this.zze = function;
        return this;
    }

    public final zzjqu zzf(@NonNull Function function) {
        this.zzf = function;
        return this;
    }

    public final zzjqu zzg(@NonNull Function function) {
        this.zzg = function;
        return this;
    }

    public final zzjqu zzh(@NonNull Function function) {
        this.zzh = function;
        return this;
    }

    public final zzjqu zzi(@NonNull Function function) {
        this.zzi = function;
        return this;
    }

    public final zzjqu zzj(@NonNull Function function) {
        this.zzj = function;
        return this;
    }

    public final zzjqx zzk() {
        final Function function = this.zzf;
        if (function == null && this.zzg != null) {
            String str = this.zza;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 67);
            sb.append("Color ");
            sb.append(str);
            sb.append(" has secondBackground defined, but background is not defined.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (function == null && this.zzh != null) {
            String str2 = this.zza;
            StringBuilder sb2 = new StringBuilder(String.valueOf(str2).length() + 64);
            sb2.append("Color ");
            sb2.append(str2);
            sb2.append(" has contrastCurve defined, but background is not defined.");
            throw new IllegalArgumentException(sb2.toString());
        }
        if (function == null || this.zzh != null) {
            String str3 = this.zza;
            Function function2 = this.zzb;
            Function function3 = this.zzc;
            if (function3 == null) {
                function3 = function == null ? zzjqv.zza : new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjqw
                    @Override // java.util.function.Function
                    public final /* synthetic */ Object apply(Object obj) {
                        Function function4 = function;
                        zzjqz zzjqzVar = (zzjqz) obj;
                        return Double.valueOf(function4.apply(zzjqzVar) != null ? ((zzjqx) function4.apply(zzjqzVar)).zzb(zzjqzVar) : 50.0d);
                    }
                };
            }
            return new zzjqx(str3, function2, function3, this.zzd, this.zze, function, this.zzg, this.zzh, this.zzi, this.zzj);
        }
        String str4 = this.zza;
        StringBuilder sb3 = new StringBuilder(String.valueOf(str4).length() + 64);
        sb3.append("Color ");
        sb3.append(str4);
        sb3.append(" has background defined, but contrastCurve is not defined.");
        throw new IllegalArgumentException(sb3.toString());
    }

    public final zzjqu zzl(final int i, final zzjqx zzjqxVar) {
        String str = this.zza;
        String str2 = zzjqxVar.zza;
        if (!str.equals(str2)) {
            String str3 = this.zza;
            String strZza = zzjov.zza(i);
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 39 + String.valueOf(str2).length() + 36 + String.valueOf(strZza).length() + 1);
            sb.append("Attempting to extend color ");
            sb.append(str3);
            sb.append(" with color ");
            sb.append(str2);
            sb.append(" of different name for spec version ");
            sb.append(strZza);
            sb.append(".");
            throw new IllegalArgumentException(sb.toString());
        }
        boolean z = this.zzd;
        boolean z2 = zzjqxVar.zzd;
        if (z == z2) {
            zzjqu zzjquVar = new zzjqu();
            zzjquVar.zza = this.zza;
            zzjquVar.zzd = z;
            zzjquVar.zzb = new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjqt
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return this.zza.zzm(i, zzjqxVar, (zzjqz) obj);
                }
            };
            zzjquVar.zzc = new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjqm
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return this.zza.zzn(i, zzjqxVar, (zzjqz) obj);
                }
            };
            zzjquVar.zze = new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjqn
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return this.zza.zzo(i, zzjqxVar, (zzjqz) obj);
                }
            };
            zzjquVar.zzf = new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjqo
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return this.zza.zzp(i, zzjqxVar, (zzjqz) obj);
                }
            };
            zzjquVar.zzg = new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjqp
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return this.zza.zzq(i, zzjqxVar, (zzjqz) obj);
                }
            };
            zzjquVar.zzh = new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjqq
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return this.zza.zzr(i, zzjqxVar, (zzjqz) obj);
                }
            };
            zzjquVar.zzi = new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjqr
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return this.zza.zzs(i, zzjqxVar, (zzjqz) obj);
                }
            };
            zzjquVar.zzj = new Function() { // from class: com.google.android.gms.internal.wear_companion.zzjqs
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return this.zza.zzt(i, zzjqxVar, (zzjqz) obj);
                }
            };
            return zzjquVar;
        }
        String str4 = this.zza;
        String strZza2 = zzjov.zza(i);
        int length = String.valueOf(str4).length();
        String str5 = true != z ? DownloadService.KEY_FOREGROUND : "background";
        int length2 = length + 33 + str5.length() + 12 + String.valueOf(str2).length();
        String str6 = true != z2 ? DownloadService.KEY_FOREGROUND : "background";
        StringBuilder sb2 = new StringBuilder(length2 + 6 + str6.length() + 18 + String.valueOf(strZza2).length() + 1);
        sb2.append("Attempting to extend color ");
        sb2.append(str4);
        sb2.append(" as a ");
        sb2.append(str5);
        sb2.append(" with color ");
        sb2.append(str2);
        sb2.append(" as a ");
        sb2.append(str6);
        sb2.append(" for spec version ");
        sb2.append(strZza2);
        sb2.append(".");
        throw new IllegalArgumentException(sb2.toString());
    }

    public final /* synthetic */ zzjrk zzm(int i, zzjqx zzjqxVar, zzjqz zzjqzVar) {
        Function function = zzjqzVar.zzn == i ? zzjqxVar.zzb : this.zzb;
        if (function != null) {
            return (zzjrk) function.apply(zzjqzVar);
        }
        return null;
    }

    public final /* synthetic */ Double zzn(int i, zzjqx zzjqxVar, zzjqz zzjqzVar) {
        Function function = zzjqzVar.zzn == i ? zzjqxVar.zzc : this.zzc;
        if (function != null) {
            return (Double) function.apply(zzjqzVar);
        }
        return null;
    }

    public final /* synthetic */ Double zzo(int i, zzjqx zzjqxVar, zzjqz zzjqzVar) {
        Function function = zzjqzVar.zzn == i ? zzjqxVar.zze : this.zze;
        return Double.valueOf(function != null ? ((Double) function.apply(zzjqzVar)).doubleValue() : 1.0d);
    }

    public final /* synthetic */ zzjqx zzp(int i, zzjqx zzjqxVar, zzjqz zzjqzVar) {
        Function function = zzjqzVar.zzn == i ? zzjqxVar.zzf : this.zzf;
        if (function != null) {
            return (zzjqx) function.apply(zzjqzVar);
        }
        return null;
    }

    public final /* synthetic */ zzjqx zzq(int i, zzjqx zzjqxVar, zzjqz zzjqzVar) {
        Function function = zzjqzVar.zzn == i ? zzjqxVar.zzg : this.zzg;
        if (function != null) {
            return (zzjqx) function.apply(zzjqzVar);
        }
        return null;
    }

    public final /* synthetic */ zzjql zzr(int i, zzjqx zzjqxVar, zzjqz zzjqzVar) {
        Function function = zzjqzVar.zzn == i ? zzjqxVar.zzh : this.zzh;
        if (function != null) {
            return (zzjql) function.apply(zzjqzVar);
        }
        return null;
    }

    public final /* synthetic */ zzjrc zzs(int i, zzjqx zzjqxVar, zzjqz zzjqzVar) {
        Function function = zzjqzVar.zzn == i ? zzjqxVar.zzi : this.zzi;
        if (function != null) {
            return (zzjrc) function.apply(zzjqzVar);
        }
        return null;
    }

    public final /* synthetic */ Double zzt(int i, zzjqx zzjqxVar, zzjqz zzjqzVar) {
        Function function = zzjqzVar.zzn == i ? zzjqxVar.zzj : this.zzj;
        if (function != null) {
            return (Double) function.apply(zzjqzVar);
        }
        return null;
    }
}
