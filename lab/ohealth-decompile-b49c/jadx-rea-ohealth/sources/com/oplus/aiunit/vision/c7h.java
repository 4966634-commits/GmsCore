package com.oplus.aiunit.vision;

import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes4.dex */
public interface c7h<R, C, V> extends com.google.common.collect.u<R, C, V> {
    @Override // com.google.common.collect.u
    SortedSet<R> rowKeySet();

    @Override // com.google.common.collect.u
    SortedMap<R, Map<C, V>> rowMap();
}
