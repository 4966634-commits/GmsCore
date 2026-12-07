package com.google.android.gms.internal.wear_companion;

/* loaded from: classes3.dex */
public final class zzjou {
    public static zzjrg zza(zzjrg zzjrgVar) {
        boolean z = false;
        if (Math.round(zzjrgVar.zzc()) >= 90.0d && Math.round(zzjrgVar.zzc()) <= 111.0d) {
            z = true;
        }
        return (!z || ((double) Math.round(zzjrgVar.zzd())) <= 16.0d || ((double) Math.round(zzjrgVar.zze())) >= 65.0d) ? zzjrgVar : zzjrg.zza(zzjrgVar.zzc(), zzjrgVar.zzd(), 70.0d);
    }
}
