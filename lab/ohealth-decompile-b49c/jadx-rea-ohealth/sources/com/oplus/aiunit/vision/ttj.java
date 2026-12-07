package com.oplus.aiunit.vision;

import java.util.Collection;
import java.util.Comparator;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes4.dex */
public interface ttj<K, V> extends v5i<K, V> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.v5i, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    /* bridge */ /* synthetic */ default Collection get(Object obj) {
        return get((ttj<K, V>) obj);
    }

    @Override // com.oplus.aiunit.vision.v5i, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    SortedSet<V> get(K k);

    @Override // com.oplus.aiunit.vision.v5i, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    SortedSet<V> removeAll(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.v5i, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    /* bridge */ /* synthetic */ default Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ttj<K, V>) obj, iterable);
    }

    @Override // com.oplus.aiunit.vision.v5i, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    SortedSet<V> replaceValues(K k, Iterable<? extends V> iterable);

    Comparator<? super V> valueComparator();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.v5i, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    /* bridge */ /* synthetic */ default Set get(Object obj) {
        return get((ttj<K, V>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.v5i, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    /* bridge */ /* synthetic */ default Set replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ttj<K, V>) obj, iterable);
    }
}
