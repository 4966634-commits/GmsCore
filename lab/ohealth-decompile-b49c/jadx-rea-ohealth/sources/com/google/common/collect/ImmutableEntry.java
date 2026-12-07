package com.google.common.collect;

import com.oplus.aiunit.vision.h8;
import java.io.Serializable;

/* loaded from: classes4.dex */
class ImmutableEntry<K, V> extends h8<K, V> implements Serializable {
    private static final long serialVersionUID = 0;
    final K key;
    final V value;

    public ImmutableEntry(K k, V v) {
        this.key = k;
        this.value = v;
    }

    @Override // com.oplus.aiunit.vision.h8, java.util.Map.Entry
    public final K getKey() {
        return this.key;
    }

    @Override // com.oplus.aiunit.vision.h8, java.util.Map.Entry
    public final V getValue() {
        return this.value;
    }

    @Override // com.oplus.aiunit.vision.h8, java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }
}
