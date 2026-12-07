package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public interface v5i<K, V> extends mlc<K, V> {
    @Override // com.oplus.aiunit.vision.mlc
    Set<Map.Entry<K, V>> entries();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    /* bridge */ /* synthetic */ default Collection get(Object obj) {
        return get((v5i<K, V>) obj);
    }

    @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    Set<V> get(K k);

    @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    Set<V> removeAll(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    /* bridge */ /* synthetic */ default Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues((v5i<K, V>) obj, iterable);
    }

    @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    Set<V> replaceValues(K k, Iterable<? extends V> iterable);
}
