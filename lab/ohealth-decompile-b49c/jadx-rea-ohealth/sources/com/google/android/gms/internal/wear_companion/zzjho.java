package com.google.android.gms.internal.wear_companion;

import java.util.Comparator;

/* loaded from: classes3.dex */
final class zzjho implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zzjhx zzjhxVar = (zzjhx) obj;
        zzjhx zzjhxVar2 = (zzjhx) obj2;
        zzjhr it = zzjhxVar.iterator();
        zzjhr it2 = zzjhxVar2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            int iCompare = Integer.compare(it.zza() & 255, it2.zza() & 255);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzjhxVar.zzc(), zzjhxVar2.zzc());
    }
}
