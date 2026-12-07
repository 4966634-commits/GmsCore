package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.video.AudioStats;
import java.util.HashMap;
import java.util.function.Function;

/* loaded from: classes3.dex */
public final class zzjqx {
    public final String zza;
    public final Function zzb;
    public final Function zzc;
    public final boolean zzd;
    public final Function zze;
    public final Function zzf;
    public final Function zzg;
    public final Function zzh;
    public final Function zzi;
    public final Function zzj;
    private final HashMap zzk = new HashMap();

    public zzjqx(@NonNull String str, @NonNull Function function, @NonNull Function function2, boolean z, @Nullable Function function3, @Nullable Function function4, @Nullable Function function5, @Nullable Function function6, @Nullable Function function7, @Nullable Function function8) {
        this.zza = str;
        this.zzb = function;
        this.zzc = function2;
        this.zzd = z;
        this.zze = function3;
        this.zzf = function4;
        this.zzg = function5;
        this.zzh = function6;
        this.zzi = function7;
        this.zzj = function8;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static double zzc(double d, double d2) {
        double dZzc = zzjot.zzc(d, d2);
        if (dZzc < AudioStats.AUDIO_AMPLITUDE_NONE) {
            dZzc = 100.0d;
        }
        double dMax = Math.max(AudioStats.AUDIO_AMPLITUDE_NONE, zzjot.zzd(d, d2));
        double dZzb = zzjot.zzb(dZzc, d);
        double dZzb2 = zzjot.zzb(dMax, d);
        if (zzd(d)) {
            boolean z = false;
            if (Math.abs(dZzb - dZzb2) < 0.1d && dZzb < d2 && dZzb2 < d2) {
                z = true;
            }
            return (dZzb >= d2 || dZzb >= dZzb2 || z) ? dZzc : dMax;
        }
        if (dZzb2 >= d2 || dZzb2 >= dZzb) {
        }
    }

    public static boolean zzd(double d) {
        return Math.round(d) < 60;
    }

    public final int zza(@NonNull zzjqz zzjqzVar) {
        HashMap map = this.zzk;
        zzjrg zzjrgVarZzd = (zzjrg) map.get(zzjqzVar);
        if (zzjrgVarZzd == null) {
            zzjrgVarZzd = zzjqk.zza(zzjqzVar.zzn, false).zzd(zzjqzVar, this);
            if (map.size() > 4) {
                map.clear();
            }
            map.put(zzjqzVar, zzjrgVarZzd);
        }
        Function function = this.zzj;
        int iZzf = zzjrgVarZzd.zzf();
        if (function == null || function.apply(zzjqzVar) == null) {
            return iZzf;
        }
        return (zzjsa.zzb(0, 255, (int) Math.round(((Double) function.apply(zzjqzVar)).doubleValue() * 255.0d)) << 24) | (16777215 & iZzf);
    }

    public final double zzb(@NonNull zzjqz zzjqzVar) {
        return zzjqk.zza(zzjqzVar.zzn, false).zze(zzjqzVar, this);
    }

    public final zzjqu zze() {
        zzjqu zzjquVar = new zzjqu();
        zzjquVar.zza(this.zza);
        zzjquVar.zzb(this.zzb);
        zzjquVar.zzc(this.zzc);
        zzjquVar.zzd(this.zzd);
        zzjquVar.zze(this.zze);
        zzjquVar.zzf(this.zzf);
        zzjquVar.zzg(this.zzg);
        zzjquVar.zzh(this.zzh);
        zzjquVar.zzi(this.zzi);
        zzjquVar.zzj(this.zzj);
        return zzjquVar;
    }
}
