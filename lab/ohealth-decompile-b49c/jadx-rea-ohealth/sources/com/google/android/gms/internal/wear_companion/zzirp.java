package com.google.android.gms.internal.wear_companion;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes3.dex */
public final class zzirp {
    private static final zzirl zza = new zzirn();
    private static final zzirk zzb = new zziro();

    public static zziri zza(Set set) {
        zziri zziriVar = new zziri(zza, null);
        zziriVar.zza(zzb);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zziriVar.zzb((zzipz) it.next());
        }
        return zziriVar;
    }
}
