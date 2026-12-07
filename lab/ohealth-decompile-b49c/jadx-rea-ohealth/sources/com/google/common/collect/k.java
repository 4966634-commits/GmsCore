package com.google.common.collect;

import com.google.common.collect.u;
import com.oplus.aiunit.vision.j58;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public abstract class k<R, C, V> extends j58 implements u<R, C, V> {
    public Set<u.a<R, C, V>> cellSet() {
        return delegate().cellSet();
    }

    public void clear() {
        delegate().clear();
    }

    public Map<R, V> column(C c) {
        return delegate().column(c);
    }

    public Set<C> columnKeySet() {
        return delegate().columnKeySet();
    }

    public Map<C, Map<R, V>> columnMap() {
        return delegate().columnMap();
    }

    @Override // com.google.common.collect.u
    public boolean contains(Object obj, Object obj2) {
        return delegate().contains(obj, obj2);
    }

    @Override // com.google.common.collect.u
    public boolean containsColumn(Object obj) {
        return delegate().containsColumn(obj);
    }

    @Override // com.google.common.collect.u
    public boolean containsRow(Object obj) {
        return delegate().containsRow(obj);
    }

    @Override // com.google.common.collect.u
    public boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    @Override // com.oplus.aiunit.vision.j58
    public abstract u<R, C, V> delegate();

    @Override // com.google.common.collect.u
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // com.google.common.collect.u
    public V get(Object obj, Object obj2) {
        return delegate().get(obj, obj2);
    }

    @Override // com.google.common.collect.u
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // com.google.common.collect.u
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public V put(R r, C c, V v) {
        return delegate().put(r, c, v);
    }

    public void putAll(u<? extends R, ? extends C, ? extends V> uVar) {
        delegate().putAll(uVar);
    }

    public V remove(Object obj, Object obj2) {
        return delegate().remove(obj, obj2);
    }

    public Map<C, V> row(R r) {
        return delegate().row(r);
    }

    public Set<R> rowKeySet() {
        return delegate().rowKeySet();
    }

    public Map<R, Map<C, V>> rowMap() {
        return delegate().rowMap();
    }

    @Override // com.google.common.collect.u
    public int size() {
        return delegate().size();
    }

    public Collection<V> values() {
        return delegate().values();
    }
}
