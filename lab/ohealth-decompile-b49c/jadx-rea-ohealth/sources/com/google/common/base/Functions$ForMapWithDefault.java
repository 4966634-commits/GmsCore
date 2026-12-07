package com.google.common.base;

import com.oplus.aiunit.vision.a3d;
import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes4.dex */
class Functions$ForMapWithDefault<K, V> implements f98<K, V>, Serializable {
    private static final long serialVersionUID = 0;
    final V defaultValue;
    final Map<K, ? extends V> map;

    public Functions$ForMapWithDefault(Map<K, ? extends V> map, V v) {
        this.map = (Map) jse.s(map);
        this.defaultValue = v;
    }

    @Override // com.oplus.aiunit.vision.f98
    public V apply(K k) {
        V v = this.map.get(k);
        return (v != null || this.map.containsKey(k)) ? (V) a3d.a(v) : this.defaultValue;
    }

    @Override // com.oplus.aiunit.vision.f98
    public boolean equals(Object obj) {
        if (obj instanceof Functions$ForMapWithDefault) {
            Functions$ForMapWithDefault functions$ForMapWithDefault = (Functions$ForMapWithDefault) obj;
            if (this.map.equals(functions$ForMapWithDefault.map) && jcd.a(this.defaultValue, functions$ForMapWithDefault.defaultValue)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return jcd.b(this.map, this.defaultValue);
    }

    public String toString() {
        return "Functions.forMap(" + this.map + ", defaultValue=" + this.defaultValue + ")";
    }
}
