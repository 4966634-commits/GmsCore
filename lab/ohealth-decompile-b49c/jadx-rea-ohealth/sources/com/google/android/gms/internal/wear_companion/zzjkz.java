package com.google.android.gms.internal.wear_companion;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class zzjkz {
    private final zzjky zza;
    private final Object zzb;
    private final Object zzc;

    private zzjkz(zzjnf zzjnfVar, Object obj, zzjnf zzjnfVar2, Object obj2) {
        this.zza = new zzjky(zzjnfVar, obj, zzjnfVar2, obj2);
        this.zzb = obj;
        this.zzc = obj2;
    }

    public static zzjkz zza(zzjnf zzjnfVar, Object obj, zzjnf zzjnfVar2, Object obj2) {
        return new zzjkz(zzjnfVar, obj, zzjnfVar2, obj2);
    }

    public static void zzb(zzjii zzjiiVar, zzjky zzjkyVar, Object obj, Object obj2) throws IOException {
        zzjiz.zzf(zzjiiVar, zzjkyVar.zza, 1, obj);
        zzjiz.zzf(zzjiiVar, zzjkyVar.zzc, 2, obj2);
    }

    public static int zzc(zzjky zzjkyVar, Object obj, Object obj2) {
        return zzjiz.zzh(zzjkyVar.zza, 1, obj) + zzjiz.zzh(zzjkyVar.zzc, 2, obj2);
    }

    public final int zzd(int i, Object obj, Object obj2) {
        zzjky zzjkyVar = this.zza;
        int iZzA = zzjii.zzA(i << 3);
        int iZzc = zzc(zzjkyVar, obj, obj2);
        return iZzA + zzjii.zzA(iZzc) + iZzc;
    }

    public final zzjky zze() {
        return this.zza;
    }
}
