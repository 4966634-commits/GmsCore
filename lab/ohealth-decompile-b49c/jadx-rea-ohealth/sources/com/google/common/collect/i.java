package com.google.common.collect;

import com.google.common.collect.Multisets;
import com.google.common.collect.m;
import com.google.common.collect.t;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* loaded from: classes4.dex */
public abstract class i<E> extends j<E> implements s<E> {
    public transient Comparator<? super E> i;
    public transient NavigableSet<E> j;
    public transient Set<m.a<E>> k;

    public class a extends Multisets.d<E> {
        public a() {
        }

        @Override // com.google.common.collect.Multisets.d
        public m<E> a() {
            return i.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<m.a<E>> iterator() {
            return i.this.c();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return i.this.f().entrySet().size();
        }
    }

    public Set<m.a<E>> a() {
        return new a();
    }

    public abstract Iterator<m.a<E>> c();

    @Override // com.google.common.collect.s, com.oplus.aiunit.vision.rtj
    public Comparator<? super E> comparator() {
        Comparator<? super E> comparator = this.i;
        if (comparator != null) {
            return comparator;
        }
        Ordering orderingReverse = Ordering.from(f().comparator()).reverse();
        this.i = orderingReverse;
        return orderingReverse;
    }

    @Override // com.google.common.collect.s
    public s<E> descendingMultiset() {
        return f();
    }

    @Override // com.google.common.collect.j, com.google.common.collect.m
    public Set<m.a<E>> entrySet() {
        Set<m.a<E>> set = this.k;
        if (set != null) {
            return set;
        }
        Set<m.a<E>> setA = a();
        this.k = setA;
        return setA;
    }

    public abstract s<E> f();

    @Override // com.google.common.collect.s
    public m.a<E> firstEntry() {
        return f().lastEntry();
    }

    @Override // com.google.common.collect.s
    public s<E> headMultiset(E e, BoundType boundType) {
        return f().tailMultiset(e, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.s
    public m.a<E> lastEntry() {
        return f().firstEntry();
    }

    @Override // com.google.common.collect.s
    public m.a<E> pollFirstEntry() {
        return f().pollLastEntry();
    }

    @Override // com.google.common.collect.s
    public m.a<E> pollLastEntry() {
        return f().pollFirstEntry();
    }

    @Override // com.google.common.collect.s
    public s<E> subMultiset(E e, BoundType boundType, E e2, BoundType boundType2) {
        return f().subMultiset(e2, boundType2, e, boundType).descendingMultiset();
    }

    @Override // com.google.common.collect.s
    public s<E> tailMultiset(E e, BoundType boundType) {
        return f().headMultiset(e, boundType).descendingMultiset();
    }

    @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
    public Object[] toArray() {
        return standardToArray();
    }

    @Override // com.oplus.aiunit.vision.j58
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.j, com.google.common.collect.m
    public NavigableSet<E> elementSet() {
        NavigableSet<E> navigableSet = this.j;
        if (navigableSet != null) {
            return navigableSet;
        }
        t.b bVar = new t.b(this);
        this.j = bVar;
        return bVar;
    }

    @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        return (T[]) standardToArray(tArr);
    }

    @Override // com.google.common.collect.j, com.oplus.aiunit.vision.w48, com.oplus.aiunit.vision.j58
    public m<E> delegate() {
        return f();
    }
}
