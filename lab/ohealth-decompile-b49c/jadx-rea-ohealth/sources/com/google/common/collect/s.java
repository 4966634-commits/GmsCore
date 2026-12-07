package com.google.common.collect;

import com.google.common.collect.m;
import com.oplus.aiunit.vision.rtj;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.Set;

/* loaded from: classes4.dex */
public interface s<E> extends m, rtj<E> {
    Comparator<? super E> comparator();

    s<E> descendingMultiset();

    @Override // com.google.common.collect.m
    NavigableSet<E> elementSet();

    @Override // com.google.common.collect.m
    Set<m.a<E>> entrySet();

    m.a<E> firstEntry();

    s<E> headMultiset(E e, BoundType boundType);

    m.a<E> lastEntry();

    m.a<E> pollFirstEntry();

    m.a<E> pollLastEntry();

    s<E> subMultiset(E e, BoundType boundType, E e2, BoundType boundType2);

    s<E> tailMultiset(E e, BoundType boundType);
}
