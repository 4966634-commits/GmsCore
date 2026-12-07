package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableMap;
import java.util.concurrent.ExecutionException;

/* loaded from: classes4.dex */
public interface vxa<K, V> extends gk2<K, V>, f98<K, V> {
    @Override // com.oplus.aiunit.vision.f98
    @Deprecated
    V apply(K k);

    V get(K k) throws ExecutionException;

    ImmutableMap<K, V> getAll(Iterable<? extends K> iterable) throws ExecutionException;

    V getUnchecked(K k);

    void refresh(K k);
}
