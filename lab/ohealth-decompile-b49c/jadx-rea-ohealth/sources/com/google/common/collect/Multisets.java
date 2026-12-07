package com.google.common.collect;

import com.google.common.collect.Sets;
import com.google.common.collect.m;
import com.google.common.primitives.Ints;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.oplus.aiunit.vision.cf3;
import com.oplus.aiunit.vision.itn;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes4.dex */
public final class Multisets {

    public static class ImmutableEntry<E> extends b<E> implements Serializable {
        private static final long serialVersionUID = 0;
        private final int count;
        private final E element;

        public ImmutableEntry(E e, int i) {
            this.element = e;
            this.count = i;
            cf3.b(i, DBDataCollection.COUNT);
        }

        @Override // com.google.common.collect.m.a
        public final int getCount() {
            return this.count;
        }

        @Override // com.google.common.collect.m.a
        public final E getElement() {
            return this.element;
        }

        public ImmutableEntry<E> nextInBucket() {
            return null;
        }
    }

    public static class UnmodifiableMultiset<E> extends j<E> implements Serializable {
        private static final long serialVersionUID = 0;
        final m<? extends E> delegate;
        transient Set<E> elementSet;
        transient Set<m.a<E>> entrySet;

        public UnmodifiableMultiset(m<? extends E> mVar) {
            this.delegate = mVar;
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Queue
        public boolean add(E e) {
            throw new UnsupportedOperationException();
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection
        public boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public void clear() {
            throw new UnsupportedOperationException();
        }

        public Set<E> createElementSet() {
            return Collections.unmodifiableSet(this.delegate.elementSet());
        }

        @Override // com.google.common.collect.j, com.google.common.collect.m
        public Set<E> elementSet() {
            Set<E> set = this.elementSet;
            if (set != null) {
                return set;
            }
            Set<E> setCreateElementSet = createElementSet();
            this.elementSet = setCreateElementSet;
            return setCreateElementSet;
        }

        @Override // com.google.common.collect.j, com.google.common.collect.m
        public Set<m.a<E>> entrySet() {
            Set<m.a<E>> set = this.entrySet;
            if (set != null) {
                return set;
            }
            Set<m.a<E>> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.entrySet());
            this.entrySet = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return Iterators.B(this.delegate.iterator());
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j, com.google.common.collect.m
        public int setCount(E e, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j, com.google.common.collect.m
        public int add(E e, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j, com.google.common.collect.m
        public int remove(Object obj, int i) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j, com.google.common.collect.m
        public boolean setCount(E e, int i, int i2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.j, com.oplus.aiunit.vision.w48, com.oplus.aiunit.vision.j58
        public m<E> delegate() {
            return this.delegate;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class a<E> extends itn<m.a<E>, E> {
        public a(Iterator it) {
            super(it);
        }

        @Override // com.oplus.aiunit.vision.itn
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public E a(m.a<E> aVar) {
            return aVar.getElement();
        }
    }

    public static abstract class b<E> implements m.a<E> {
        public boolean equals(Object obj) {
            if (obj instanceof m.a) {
                m.a aVar = (m.a) obj;
                if (getCount() == aVar.getCount() && jcd.a(getElement(), aVar.getElement())) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            E element = getElement();
            return getCount() ^ (element == null ? 0 : element.hashCode());
        }

        @Override // com.google.common.collect.m.a
        public String toString() {
            String strValueOf = String.valueOf(getElement());
            int count = getCount();
            if (count == 1) {
                return strValueOf;
            }
            return strValueOf + " x " + count;
        }
    }

    public static abstract class c<E> extends Sets.d<E> {
        public abstract m<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return a().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return a().containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return a().isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return a().remove(obj, Integer.MAX_VALUE) > 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return a().entrySet().size();
        }
    }

    public static abstract class d<E> extends Sets.d<m.a<E>> {
        public abstract m<E> a();

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof m.a) {
                m.a aVar = (m.a) obj;
                if (aVar.getCount() > 0 && a().count(aVar.getElement()) == aVar.getCount()) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof m.a) {
                m.a aVar = (m.a) obj;
                Object element = aVar.getElement();
                int count = aVar.getCount();
                if (count != 0) {
                    return a().setCount(element, count, 0);
                }
            }
            return false;
        }
    }

    public static final class e<E> implements Iterator<E> {
        public final m<E> i;
        public final Iterator<m.a<E>> j;
        public m.a<E> k;
        public int l;
        public int m;
        public boolean n;

        public e(m<E> mVar, Iterator<m.a<E>> it) {
            this.i = mVar;
            this.j = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.l > 0 || this.j.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            if (this.l == 0) {
                m.a<E> next = this.j.next();
                this.k = next;
                int count = next.getCount();
                this.l = count;
                this.m = count;
            }
            this.l--;
            this.n = true;
            m.a<E> aVar = this.k;
            Objects.requireNonNull(aVar);
            return aVar.getElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            cf3.e(this.n);
            if (this.m == 1) {
                this.j.remove();
            } else {
                m<E> mVar = this.i;
                m.a<E> aVar = this.k;
                Objects.requireNonNull(aVar);
                mVar.remove(aVar.getElement());
            }
            this.m--;
            this.n = false;
        }
    }

    public static <E> boolean a(m<E> mVar, AbstractMapBasedMultiset<? extends E> abstractMapBasedMultiset) {
        if (abstractMapBasedMultiset.isEmpty()) {
            return false;
        }
        abstractMapBasedMultiset.addTo(mVar);
        return true;
    }

    public static <E> boolean b(m<E> mVar, m<? extends E> mVar2) {
        if (mVar2 instanceof AbstractMapBasedMultiset) {
            return a(mVar, (AbstractMapBasedMultiset) mVar2);
        }
        if (mVar2.isEmpty()) {
            return false;
        }
        for (m.a<? extends E> aVar : mVar2.entrySet()) {
            mVar.add(aVar.getElement(), aVar.getCount());
        }
        return true;
    }

    public static <E> boolean c(m<E> mVar, Collection<? extends E> collection) {
        jse.s(mVar);
        jse.s(collection);
        if (collection instanceof m) {
            return b(mVar, d(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return Iterators.a(mVar, collection.iterator());
    }

    public static <T> m<T> d(Iterable<T> iterable) {
        return (m) iterable;
    }

    public static <E> Iterator<E> e(Iterator<m.a<E>> it) {
        return new a(it);
    }

    public static boolean f(m<?> mVar, Object obj) {
        if (obj == mVar) {
            return true;
        }
        if (obj instanceof m) {
            m mVar2 = (m) obj;
            if (mVar.size() == mVar2.size() && mVar.entrySet().size() == mVar2.entrySet().size()) {
                for (m.a aVar : mVar2.entrySet()) {
                    if (mVar.count(aVar.getElement()) != aVar.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static <E> m.a<E> g(E e2, int i) {
        return new ImmutableEntry(e2, i);
    }

    public static int h(Iterable<?> iterable) {
        if (iterable instanceof m) {
            return ((m) iterable).elementSet().size();
        }
        return 11;
    }

    public static <E> Iterator<E> i(m<E> mVar) {
        return new e(mVar, mVar.entrySet().iterator());
    }

    public static int j(m<?> mVar) {
        long count = 0;
        while (mVar.entrySet().iterator().hasNext()) {
            count += r4.next().getCount();
        }
        return Ints.m(count);
    }

    public static boolean k(m<?> mVar, Collection<?> collection) {
        if (collection instanceof m) {
            collection = ((m) collection).elementSet();
        }
        return mVar.elementSet().removeAll(collection);
    }

    public static boolean l(m<?> mVar, Collection<?> collection) {
        jse.s(collection);
        if (collection instanceof m) {
            collection = ((m) collection).elementSet();
        }
        return mVar.elementSet().retainAll(collection);
    }

    public static <E> int m(m<E> mVar, E e2, int i) {
        cf3.b(i, DBDataCollection.COUNT);
        int iCount = mVar.count(e2);
        int i2 = i - iCount;
        if (i2 > 0) {
            mVar.add(e2, i2);
            return iCount;
        }
        if (i2 < 0) {
            mVar.remove(e2, -i2);
        }
        return iCount;
    }

    public static <E> boolean n(m<E> mVar, E e2, int i, int i2) {
        cf3.b(i, "oldCount");
        cf3.b(i2, "newCount");
        if (mVar.count(e2) != i) {
            return false;
        }
        mVar.setCount(e2, i2);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> m<E> o(m<? extends E> mVar) {
        return ((mVar instanceof UnmodifiableMultiset) || (mVar instanceof ImmutableMultiset)) ? mVar : new UnmodifiableMultiset((m) jse.s(mVar));
    }

    public static <E> s<E> p(s<E> sVar) {
        return new UnmodifiableSortedMultiset((s) jse.s(sVar));
    }
}
