package com.google.android.gms.internal.wear_companion;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzjrk {
    final Map zza = new HashMap();
    final zzjrg zzb;
    final double zzc;
    final double zzd;

    private zzjrk(double d, double d2, zzjrg zzjrgVar) {
        this.zzc = d;
        this.zzd = d2;
        this.zzb = zzjrgVar;
    }

    public static zzjrk zza(zzjrg zzjrgVar) {
        return new zzjrk(zzjrgVar.zzc(), zzjrgVar.zzd(), zzjrgVar);
    }

    public static zzjrk zzb(double d, double d2) {
        return new zzjrk(d, d2, zzjrj.zza(d, d2, new HashMap()));
    }

    public final zzjrg zzc(double d) {
        return zzjrg.zza(this.zzc, this.zzd, d);
    }

    public final double zzd() {
        return this.zzd;
    }

    public final double zze() {
        return this.zzc;
    }
}
