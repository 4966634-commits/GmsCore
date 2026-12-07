package com.google.android.gms.internal.wear_companion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
final class zzirv extends zzirw {
    private final Map zza;

    public /* synthetic */ zzirv(zzirf zzirfVar, zzirf zzirfVar2, byte[] bArr) {
        super(null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        zzd(linkedHashMap, zzirfVar);
        zzd(linkedHashMap, zzirfVar2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((zzipz) entry.getKey()).zzf()) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.zza = Collections.unmodifiableMap(linkedHashMap);
    }

    private static void zzd(Map map, zzirf zzirfVar) {
        for (int i = 0; i < zzirfVar.zza(); i++) {
            zzipz zzipzVarZzb = zzirfVar.zzb(i);
            Object obj = map.get(zzipzVarZzb);
            if (zzipzVarZzb.zzf()) {
                List arrayList = (List) obj;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(zzipzVarZzb, arrayList);
                }
                arrayList.add(zzipzVarZzb.zze(zzirfVar.zzc(i)));
            } else {
                map.put(zzipzVarZzb, zzipzVarZzb.zze(zzirfVar.zzc(i)));
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirw
    public final void zza(zzirm zzirmVar, Object obj) {
        for (Map.Entry entry : this.zza.entrySet()) {
            zzipz zzipzVar = (zzipz) entry.getKey();
            Object value = entry.getValue();
            if (zzipzVar.zzf()) {
                zzirmVar.zzb(zzipzVar, ((List) value).iterator(), obj);
            } else {
                zzirmVar.zza(zzipzVar, value, obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirw
    public final int zzb() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.wear_companion.zzirw
    public final Set zzc() {
        return this.zza.keySet();
    }
}
