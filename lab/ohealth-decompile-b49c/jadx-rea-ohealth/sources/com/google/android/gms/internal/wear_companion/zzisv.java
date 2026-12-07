package com.google.android.gms.internal.wear_companion;

import java.util.Comparator;

/* loaded from: classes3.dex */
final class zzisv implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zzitc zzitcVarZza = zzitc.zza(obj);
        zzitc zzitcVarZza2 = zzitc.zza(obj2);
        if (zzitcVarZza != zzitcVarZza2) {
            return zzitcVarZza.compareTo(zzitcVarZza2);
        }
        int iOrdinal = zzitcVarZza.ordinal();
        if (iOrdinal == 0) {
            return ((Boolean) obj).compareTo((Boolean) obj2);
        }
        if (iOrdinal == 1) {
            return ((String) obj).compareTo((String) obj2);
        }
        if (iOrdinal == 2) {
            return ((Long) obj).compareTo((Long) obj2);
        }
        if (iOrdinal == 3) {
            return ((Double) obj).compareTo((Double) obj2);
        }
        throw null;
    }
}
