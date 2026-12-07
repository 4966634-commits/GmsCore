package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public abstract class h58<K, V> extends j58 implements mlc<K, V> {
    public Map<K, Collection<V>> asMap() {
        return delegate().asMap();
    }

    public void clear() {
        delegate().clear();
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean containsEntry(Object obj, Object obj2) {
        return delegate().containsEntry(obj, obj2);
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean containsKey(Object obj) {
        return delegate().containsKey(obj);
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    @Override // com.oplus.aiunit.vision.j58
    public abstract mlc<K, V> delegate();

    public Collection<Map.Entry<K, V>> entries() {
        return delegate().entries();
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    public Collection<V> get(K k) {
        return delegate().get(k);
    }

    @Override // com.oplus.aiunit.vision.mlc
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Set<K> keySet() {
        return delegate().keySet();
    }

    public com.google.common.collect.m<K> keys() {
        return delegate().keys();
    }

    public boolean put(K k, V v) {
        return delegate().put(k, v);
    }

    public boolean putAll(K k, Iterable<? extends V> iterable) {
        return delegate().putAll(k, iterable);
    }

    public boolean remove(Object obj, Object obj2) {
        return delegate().remove(obj, obj2);
    }

    public Collection<V> removeAll(Object obj) {
        return delegate().removeAll(obj);
    }

    public Collection<V> replaceValues(K k, Iterable<? extends V> iterable) {
        return delegate().replaceValues(k, iterable);
    }

    @Override // com.oplus.aiunit.vision.mlc
    public int size() {
        return delegate().size();
    }

    public Collection<V> values() {
        return delegate().values();
    }

    public boolean putAll(mlc<? extends K, ? extends V> mlcVar) {
        return delegate().putAll(mlcVar);
    }
}
