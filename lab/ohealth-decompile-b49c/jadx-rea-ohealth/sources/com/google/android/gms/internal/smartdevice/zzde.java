package com.google.android.gms.internal.smartdevice;

import java.util.List;

/* loaded from: classes3.dex */
final class zzde {
    public static final List zza(Object obj, long j) {
        zzcu zzcuVar = (zzcu) zzev.zzh(obj, j);
        if (zzcuVar.zzc()) {
            return zzcuVar;
        }
        int size = zzcuVar.size();
        zzcu zzcuVarZzd = zzcuVar.zzd(size == 0 ? 10 : size + size);
        zzev.zzs(obj, j, zzcuVarZzd);
        return zzcuVarZzd;
    }
}
