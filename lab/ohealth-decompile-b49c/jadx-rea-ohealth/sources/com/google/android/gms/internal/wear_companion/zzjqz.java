package com.google.android.gms.internal.wear_companion;

import androidx.camera.core.processing.util.GLUtils;
import androidx.camera.video.AudioStats;
import java.text.DecimalFormat;
import java.util.Locale;
import java.util.Optional;

/* loaded from: classes3.dex */
public class zzjqz {
    public static final int zzj = zzjov.zza;
    public static final int zzk = zzjqy.zza;
    public final zzjrg zza;
    public final boolean zzb = true;
    public final double zzc = AudioStats.AUDIO_AMPLITUDE_NONE;
    public final zzjrk zzd;
    public final zzjrk zze;
    public final zzjrk zzf;
    public final zzjrk zzg;
    public final zzjrk zzh;
    public final zzjrk zzi;
    public final int zzl;
    public final int zzm;
    public final int zzn;

    public zzjqz(zzjrg zzjrgVar, int i, boolean z, double d, int i2, int i3, zzjrk zzjrkVar, zzjrk zzjrkVar2, zzjrk zzjrkVar3, zzjrk zzjrkVar4, zzjrk zzjrkVar5, Optional optional) {
        this.zza = zzjrgVar;
        this.zzl = i;
        this.zzm = i2;
        this.zzn = i3;
        this.zzd = zzjrkVar;
        this.zze = zzjrkVar2;
        this.zzf = zzjrkVar3;
        this.zzg = zzjrkVar4;
        this.zzh = zzjrkVar5;
        this.zzi = (zzjrk) optional.orElse(zzjrk.zzb(25.0d, 84.0d));
    }

    public static double zza(zzjrg zzjrgVar, double[] dArr, double[] dArr2) {
        int iMin = Math.min(dArr.length - 1, dArr2.length);
        double dZzc = zzjrgVar.zzc();
        int i = 0;
        while (i < iMin) {
            int i2 = i + 1;
            if (dZzc >= dArr[i] && dZzc < dArr[i2]) {
                return zzjsa.zze(dArr2[i]);
            }
            i = i2;
        }
        return dZzc;
    }

    public static double zzb(zzjrg zzjrgVar, double[] dArr, double[] dArr2) {
        int length = dArr.length - 1;
        int length2 = dArr2.length;
        double dZza = zza(zzjrgVar, dArr, dArr2);
        if (Math.min(length, length2) <= 0) {
            dZza = AudioStats.AUDIO_AMPLITUDE_NONE;
        }
        return zzjsa.zze(zzjrgVar.zzc() + dZza);
    }

    public final String toString() {
        int i = this.zzl;
        String strZza = zzjre.zza(i);
        if (i == 0) {
            throw null;
        }
        int i2 = this.zzm;
        String strZza2 = zzjqy.zza(i2);
        if (i2 != 0) {
            return String.format("Scheme: variant=%s, mode=%s, platform=%s, contrastLevel=%s, seed=%s, specVersion=%s", strZza, "dark", strZza2.toLowerCase(Locale.ENGLISH), new DecimalFormat(GLUtils.VERSION_UNKNOWN).format(AudioStats.AUDIO_AMPLITUDE_NONE), this.zza, zzjov.zza(this.zzn));
        }
        throw null;
    }
}
