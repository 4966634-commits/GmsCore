package com.google.android.gms.internal.wear_companion;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zzjsq extends zzjsi {
    private static final zzjss zza = zzjsn.zza(Collections.EMPTY_MAP);

    public /* synthetic */ zzjsq(Map map, zzjso zzjsoVar) {
        super(map);
    }

    public static zzjsp zzc(int i) {
        return new zzjsp(2, null);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzjxf, com.google.android.gms.internal.wear_companion.zzjxg
    /* renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final Map zzb() {
        LinkedHashMap linkedHashMapZzb = zzjsj.zzb(zza().size());
        for (Map.Entry entry : zza().entrySet()) {
            linkedHashMapZzb.put(entry.getKey(), ((zzjss) entry.getValue()).zzb());
        }
        return Collections.unmodifiableMap(linkedHashMapZzb);
    }
}
