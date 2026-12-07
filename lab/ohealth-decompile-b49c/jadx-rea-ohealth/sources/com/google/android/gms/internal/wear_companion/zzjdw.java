package com.google.android.gms.internal.wear_companion;

import java.util.Date;

/* loaded from: classes3.dex */
public abstract class zzjdw {
    public static final zzjdw zza = new zzjdv(Date.class);
    private final Class zzb;

    public zzjdw(Class cls) {
        this.zzb = cls;
    }

    public abstract Date zza(Date date);

    public final zzjbn zzb(String str) {
        zzjdx zzjdxVar = new zzjdx(this, str, null);
        zzjbm zzjbmVar = zzjgf.zza;
        return new zzjfr(this.zzb, zzjdxVar);
    }
}
