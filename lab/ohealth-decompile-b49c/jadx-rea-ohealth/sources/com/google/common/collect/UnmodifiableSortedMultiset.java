package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.m;
import java.util.Comparator;
import java.util.NavigableSet;

/* loaded from: classes4.dex */
final class UnmodifiableSortedMultiset<E> extends Multisets.UnmodifiableMultiset<E> implements s<E> {
    private static final long serialVersionUID = 0;
    private transient UnmodifiableSortedMultiset<E> descendingMultiset;

    public UnmodifiableSortedMultiset(s<E> sVar) {
        super(sVar);
    }

    @Override // com.google.common.collect.s, com.oplus.aiunit.vision.rtj
    public Comparator<? super E> comparator() {
        return delegate().comparator();
    }

    @Override // com.google.common.collect.s
    public s<E> descendingMultiset() {
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset = this.descendingMultiset;
        if (unmodifiableSortedMultiset != null) {
            return unmodifiableSortedMultiset;
        }
        UnmodifiableSortedMultiset<E> unmodifiableSortedMultiset2 = new UnmodifiableSortedMultiset<>(delegate().descendingMultiset());
        unmodifiableSortedMultiset2.descendingMultiset = this;
        this.descendingMultiset = unmodifiableSortedMultiset2;
        return unmodifiableSortedMultiset2;
    }

    @Override // com.google.common.collect.s
    public m.a<E> firstEntry() {
        return delegate().firstEntry();
    }

    @Override // com.google.common.collect.s
    public s<E> headMultiset(E e, BoundType boundType) {
        return Multisets.p(delegate().headMultiset(e, boundType));
    }

    @Override // com.google.common.collect.s
    public m.a<E> lastEntry() {
        return delegate().lastEntry();
    }

    @Override // com.google.common.collect.s
    public m.a<E> pollFirstEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.s
    public m.a<E> pollLastEntry() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.s
    public s<E> subMultiset(E e, BoundType boundType, E e2, BoundType boundType2) {
        return Multisets.p(delegate().subMultiset(e, boundType, e2, boundType2));
    }

    @Override // com.google.common.collect.s
    public s<E> tailMultiset(E e, BoundType boundType) {
        return Multisets.p(delegate().tailMultiset(e, boundType));
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset
    public NavigableSet<E> createElementSet() {
        return Sets.n(delegate().elementSet());
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.j, com.google.common.collect.m
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }

    @Override // com.google.common.collect.Multisets.UnmodifiableMultiset, com.google.common.collect.j, com.oplus.aiunit.vision.w48, com.oplus.aiunit.vision.j58
    public s<E> delegate() {
        return (s) super.delegate();
    }
}
