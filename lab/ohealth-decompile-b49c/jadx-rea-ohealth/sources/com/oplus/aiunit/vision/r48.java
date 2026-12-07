package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;

/* loaded from: classes4.dex */
public abstract class r48<K, V> extends j58 implements gk2<K, V> {
    @Override // com.oplus.aiunit.vision.gk2
    public ConcurrentMap<K, V> asMap() {
        return delegate().asMap();
    }

    @Override // com.oplus.aiunit.vision.gk2
    public void cleanUp() {
        delegate().cleanUp();
    }

    @Override // com.oplus.aiunit.vision.j58
    public abstract gk2<K, V> delegate();

    @Override // com.oplus.aiunit.vision.gk2
    public V get(K k, Callable<? extends V> callable) throws ExecutionException {
        return delegate().get(k, callable);
    }

    @Override // com.oplus.aiunit.vision.gk2
    public ImmutableMap<K, V> getAllPresent(Iterable<? extends Object> iterable) {
        return delegate().getAllPresent(iterable);
    }

    @Override // com.oplus.aiunit.vision.gk2
    public V getIfPresent(Object obj) {
        return delegate().getIfPresent(obj);
    }

    @Override // com.oplus.aiunit.vision.gk2
    public void invalidate(Object obj) {
        delegate().invalidate(obj);
    }

    @Override // com.oplus.aiunit.vision.gk2
    public void invalidateAll(Iterable<? extends Object> iterable) {
        delegate().invalidateAll(iterable);
    }

    @Override // com.oplus.aiunit.vision.gk2
    public void put(K k, V v) {
        delegate().put(k, v);
    }

    @Override // com.oplus.aiunit.vision.gk2
    public void putAll(Map<? extends K, ? extends V> map) {
        delegate().putAll(map);
    }

    @Override // com.oplus.aiunit.vision.gk2
    public long size() {
        return delegate().size();
    }

    @Override // com.oplus.aiunit.vision.gk2
    public pk2 stats() {
        return delegate().stats();
    }

    @Override // com.oplus.aiunit.vision.gk2
    public void invalidateAll() {
        delegate().invalidateAll();
    }
}
