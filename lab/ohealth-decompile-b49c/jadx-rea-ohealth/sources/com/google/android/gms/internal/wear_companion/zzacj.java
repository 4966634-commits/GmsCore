package com.google.android.gms.internal.wear_companion;

import com.google.android.gms.wearable.DataMap;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class zzacj {
    private final DataMap zza = new DataMap();

    private zzacj() {
    }

    public final String toString() {
        return this.zza.toString();
    }

    public final zzack zza() {
        return new zzack(this.zza);
    }

    public final zzacj zzb(DataMap dataMap) {
        this.zza.putAll(dataMap);
        return this;
    }

    public final zzacj zzc(Iterable iterable) {
        ArrayList<DataMap> arrayList = new ArrayList<>();
        DataMap dataMap = this.zza;
        if (dataMap.containsKey("dismissals") && dataMap.getDataMapArrayList("dismissals").size() > 0) {
            arrayList.addAll(dataMap.getDataMapArrayList("dismissals"));
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzaci) it.next()).zza);
        }
        dataMap.putDataMapArrayList("dismissals", arrayList);
        return this;
    }

    public /* synthetic */ zzacj(byte[] bArr) {
    }
}
