package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzhx;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final class uwr implements Comparator<zzhx> {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzhx zzhxVar, zzhx zzhxVar2) {
        zzhx zzhxVar3 = zzhxVar;
        zzhx zzhxVar4 = zzhxVar2;
        gyr gyrVar = (gyr) zzhxVar3.iterator();
        gyr gyrVar2 = (gyr) zzhxVar4.iterator();
        while (gyrVar.hasNext() && gyrVar2.hasNext()) {
            int iCompareTo = Integer.valueOf(zzhx.zza(gyrVar.zza())).compareTo(Integer.valueOf(zzhx.zza(gyrVar2.zza())));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(zzhxVar3.zzb()).compareTo(Integer.valueOf(zzhxVar4.zzb()));
    }
}
