package com.oplus.aiunit.vision;

import java.util.Map;

/* loaded from: classes4.dex */
public abstract class g58<K, V> extends j58 implements Map.Entry<K, V> {
    public abstract Map.Entry<K, V> a();

    public boolean equals(Object obj) {
        return a().equals(obj);
    }

    @Override // java.util.Map.Entry
    public K getKey() {
        return a().getKey();
    }

    public V getValue() {
        return a().getValue();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return a().hashCode();
    }

    public V setValue(V v) {
        return a().setValue(v);
    }

    public boolean standardEquals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (jcd.a(getKey(), entry.getKey()) && jcd.a(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }
}
