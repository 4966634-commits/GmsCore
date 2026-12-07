package com.oplus.aiunit.vision;

import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public interface nk1<K, V> extends Map<K, V> {
    V forcePut(K k, V v);

    nk1<V, K> inverse();

    @Override // com.oplus.aiunit.vision.nk1
    Set<V> values();
}
