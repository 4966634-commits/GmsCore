package com.google.android.gms.internal.wear_companion;

import java.util.List;

/* loaded from: classes3.dex */
final class zzjkr {
    public final List zza(Object obj, long j) {
        zzjkg zzjkgVar = (zzjkg) zzjmz.zzn(obj, j);
        if (zzjkgVar.zza()) {
            return zzjkgVar;
        }
        int size = zzjkgVar.size();
        zzjkg zzjkgVarZzh = zzjkgVar.zzh(size == 0 ? 10 : size + size);
        zzjmz.zzo(obj, j, zzjkgVarZzh);
        return zzjkgVarZzh;
    }
}
