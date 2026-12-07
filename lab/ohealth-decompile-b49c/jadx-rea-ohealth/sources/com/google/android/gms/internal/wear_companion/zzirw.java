package com.google.android.gms.internal.wear_companion;

import java.util.Set;

/* loaded from: classes3.dex */
public abstract class zzirw {
    private static final zzirw zza = new zzirq();

    public /* synthetic */ zzirw(byte[] bArr) {
    }

    public static zzirw zzh(zzirf zzirfVar, zzirf zzirfVar2) {
        int iZza = zzirfVar2.zza();
        if (iZza == 0) {
            return zza;
        }
        byte[] bArr = null;
        return iZza <= 28 ? new zziru(zzirfVar, zzirfVar2, bArr) : new zzirv(zzirfVar, zzirfVar2, bArr);
    }

    public abstract void zza(zzirm zzirmVar, Object obj);

    public abstract int zzb();

    public abstract Set zzc();
}
