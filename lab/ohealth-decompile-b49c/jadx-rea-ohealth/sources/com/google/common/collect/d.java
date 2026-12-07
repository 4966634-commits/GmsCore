package com.google.common.collect;

import com.google.common.collect.m;
import com.google.common.collect.t;
import com.oplus.aiunit.vision.jse;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;

/* loaded from: classes4.dex */
public abstract class d<E> extends b<E> implements s<E> {
    final Comparator<? super E> comparator;
    private transient s<E> descendingMultiset;

    public class a extends i<E> {
        public a() {
        }

        @Override // com.google.common.collect.i
        public Iterator<m.a<E>> c() {
            return d.this.descendingEntryIterator();
        }

        @Override // com.google.common.collect.i
        public s<E> f() {
            return d.this;
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return d.this.descendingIterator();
        }
    }

    public d() {
        this(Ordering.natural());
    }

    public Comparator<? super E> comparator() {
        return this.comparator;
    }

    public s<E> createDescendingMultiset() {
        return new a();
    }

    public abstract Iterator<m.a<E>> descendingEntryIterator();

    public Iterator<E> descendingIterator() {
        return Multisets.i(descendingMultiset());
    }

    public s<E> descendingMultiset() {
        s<E> sVar = this.descendingMultiset;
        if (sVar != null) {
            return sVar;
        }
        s<E> sVarCreateDescendingMultiset = createDescendingMultiset();
        this.descendingMultiset = sVarCreateDescendingMultiset;
        return sVarCreateDescendingMultiset;
    }

    public m.a<E> firstEntry() {
        Iterator<m.a<E>> itEntryIterator = entryIterator();
        if (itEntryIterator.hasNext()) {
            return itEntryIterator.next();
        }
        return null;
    }

    public m.a<E> lastEntry() {
        Iterator<m.a<E>> itDescendingEntryIterator = descendingEntryIterator();
        if (itDescendingEntryIterator.hasNext()) {
            return itDescendingEntryIterator.next();
        }
        return null;
    }

    public m.a<E> pollFirstEntry() {
        Iterator<m.a<E>> itEntryIterator = entryIterator();
        if (!itEntryIterator.hasNext()) {
            return null;
        }
        m.a<E> next = itEntryIterator.next();
        m.a<E> aVarG = Multisets.g(next.getElement(), next.getCount());
        itEntryIterator.remove();
        return aVarG;
    }

    public m.a<E> pollLastEntry() {
        Iterator<m.a<E>> itDescendingEntryIterator = descendingEntryIterator();
        if (!itDescendingEntryIterator.hasNext()) {
            return null;
        }
        m.a<E> next = itDescendingEntryIterator.next();
        m.a<E> aVarG = Multisets.g(next.getElement(), next.getCount());
        itDescendingEntryIterator.remove();
        return aVarG;
    }

    public s<E> subMultiset(E e, BoundType boundType, E e2, BoundType boundType2) {
        jse.s(boundType);
        jse.s(boundType2);
        return tailMultiset(e, boundType).headMultiset(e2, boundType2);
    }

    public d(Comparator<? super E> comparator) {
        this.comparator = (Comparator) jse.s(comparator);
    }

    @Override // com.google.common.collect.b
    public NavigableSet<E> createElementSet() {
        return new t.b(this);
    }

    @Override // com.google.common.collect.b, com.google.common.collect.m
    public NavigableSet<E> elementSet() {
        return (NavigableSet) super.elementSet();
    }
}
