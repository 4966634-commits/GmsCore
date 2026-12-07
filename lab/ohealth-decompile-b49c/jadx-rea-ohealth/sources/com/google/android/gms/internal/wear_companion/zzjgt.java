package com.google.android.gms.internal.wear_companion;

import java.sql.Date;
import java.sql.Timestamp;

/* loaded from: classes3.dex */
public final class zzjgt {
    public static final boolean zza;
    public static final zzjdw zzb;
    public static final zzjdw zzc;
    public static final zzjbn zzd;
    public static final zzjbn zze;
    public static final zzjbn zzf;

    static {
        boolean z;
        zzjbn zzjbnVar;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        zza = z;
        if (z) {
            zzb = new zzjgr(Date.class);
            zzc = new zzjgs(Timestamp.class);
            zzd = zzjgm.zza;
            zze = zzjgo.zza;
            zzjbnVar = zzjgq.zza;
        } else {
            zzjbnVar = null;
            zzb = null;
            zzc = null;
            zzd = null;
            zze = null;
        }
        zzf = zzjbnVar;
    }
}
