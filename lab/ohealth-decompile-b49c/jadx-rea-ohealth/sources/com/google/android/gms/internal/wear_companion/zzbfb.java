package com.google.android.gms.internal.wear_companion;

import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

@WorkerThread
/* loaded from: classes3.dex */
public interface zzbfb {
    static void zzb(zziu zziuVar, List list, boolean z, Set set) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zzbdy) it.next()).zzk(new zzbdw(true, set, arrayList));
        }
        zziuVar.zze(arrayList);
    }

    zzbgv zza(long j) throws IOException;
}
