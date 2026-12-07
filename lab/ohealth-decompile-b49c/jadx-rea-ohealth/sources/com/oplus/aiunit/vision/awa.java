package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.List;

/* loaded from: classes4.dex */
public interface awa<K, V> extends mlc<K, V> {
    /* JADX WARN: Multi-variable type inference failed */
    /* bridge */ /* synthetic */ default Collection get(Object obj) {
        return get((awa<K, V>) obj);
    }

    @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    List<V> get(K k);

    @Override // 
    List<V> removeAll(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* bridge */ /* synthetic */ default Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues((awa<K, V>) obj, iterable);
    }

    @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    List<V> replaceValues(K k, Iterable<? extends V> iterable);
}
