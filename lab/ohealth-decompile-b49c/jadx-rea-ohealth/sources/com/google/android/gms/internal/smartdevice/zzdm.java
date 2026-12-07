package com.google.android.gms.internal.smartdevice;

/* loaded from: classes3.dex */
final class zzdm {
    public static final boolean zza(Object obj) {
        return !((zzdl) obj).zze();
    }

    public static final Object zzb(Object obj, Object obj2) {
        zzdl zzdlVarZzb = (zzdl) obj;
        zzdl zzdlVar = (zzdl) obj2;
        if (!zzdlVar.isEmpty()) {
            if (!zzdlVarZzb.zze()) {
                zzdlVarZzb = zzdlVarZzb.zzb();
            }
            zzdlVarZzb.zzd(zzdlVar);
        }
        return zzdlVarZzb;
    }
}
