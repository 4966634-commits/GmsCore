package com.google.android.gms.internal.fitness;

import com.oplus.aiunit.vision.rsr;
import com.oplus.aiunit.vision.xsr;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes3.dex */
public final class zzie<K, V> extends LinkedHashMap<K, V> {
    private static final zzie zzzv;
    private boolean zztv;

    static {
        zzie zzieVar = new zzie();
        zzzv = zzieVar;
        zzieVar.zztv = false;
    }

    private zzie() {
        this.zztv = true;
    }

    private final void zzco() {
        if (!this.zztv) {
            throw new UnsupportedOperationException();
        }
    }

    private static int zzk(Object obj) {
        if (obj instanceof byte[]) {
            return xsr.b((byte[]) obj);
        }
        if (obj instanceof rsr) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzco();
        super.clear();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c A[RETURN] */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        boolean z;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (this == map) {
                z = true;
                if (z) {
                    return true;
                }
            } else {
                if (size() == map.size()) {
                    for (Map.Entry<K, V> entry : entrySet()) {
                        if (map.containsKey(entry.getKey())) {
                            V value = entry.getValue();
                            Object obj2 = map.get(entry.getKey());
                            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                            }
                        }
                    }
                    z = true;
                    if (z) {
                    }
                }
                z = false;
                if (z) {
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iZzk = 0;
        for (Map.Entry<K, V> entry : entrySet()) {
            iZzk += zzk(entry.getValue()) ^ zzk(entry.getKey());
        }
        return iZzk;
    }

    public final boolean isMutable() {
        return this.zztv;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        zzco();
        xsr.a(k);
        xsr.a(v);
        return (V) super.put(k, v);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        zzco();
        for (K k : map.keySet()) {
            xsr.a(k);
            xsr.a(map.get(k));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        zzco();
        return (V) super.remove(obj);
    }

    public final void zza(zzie<K, V> zzieVar) {
        zzco();
        if (zzieVar.isEmpty()) {
            return;
        }
        putAll(zzieVar);
    }

    public final void zzar() {
        this.zztv = false;
    }

    public final zzie<K, V> zzcn() {
        return isEmpty() ? new zzie<>() : new zzie<>(this);
    }

    private zzie(Map<K, V> map) {
        super(map);
        this.zztv = true;
    }
}
