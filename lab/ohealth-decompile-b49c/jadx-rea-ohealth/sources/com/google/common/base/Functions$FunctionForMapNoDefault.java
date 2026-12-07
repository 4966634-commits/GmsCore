package com.google.common.base;

import com.oplus.aiunit.vision.a3d;
import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.jse;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes4.dex */
class Functions$FunctionForMapNoDefault<K, V> implements f98<K, V>, Serializable {
    private static final long serialVersionUID = 0;
    final Map<K, V> map;

    public Functions$FunctionForMapNoDefault(Map<K, V> map) {
        this.map = (Map) jse.s(map);
    }

    @Override // com.oplus.aiunit.vision.f98
    public V apply(K k) {
        V v = this.map.get(k);
        jse.m(v != null || this.map.containsKey(k), "Key '%s' not present in map", k);
        return (V) a3d.a(v);
    }

    @Override // com.oplus.aiunit.vision.f98
    public boolean equals(Object obj) {
        if (obj instanceof Functions$FunctionForMapNoDefault) {
            return this.map.equals(((Functions$FunctionForMapNoDefault) obj).map);
        }
        return false;
    }

    public int hashCode() {
        return this.map.hashCode();
    }

    public String toString() {
        return "Functions.forMap(" + this.map + ")";
    }
}
