package com.google.common.collect;

import com.google.common.base.Predicates;
import com.google.common.collect.h;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.t58;
import com.oplus.aiunit.vision.v1o;
import com.oplus.aiunit.vision.wse;
import java.io.Serializable;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NavigableSet;
import java.util.Set;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class Sets {

    /* JADX INFO: Add missing generic type declarations: [E] */
    public class a<E> extends e<E> {
        public final /* synthetic */ Set i;
        public final /* synthetic */ Set j;

        /* renamed from: com.google.common.collect.Sets$a$a, reason: collision with other inner class name */
        public class C0216a extends AbstractIterator<E> {
            public final Iterator<E> k;

            public C0216a() {
                this.k = a.this.i.iterator();
            }

            @Override // com.google.common.collect.AbstractIterator
            public E a() {
                while (this.k.hasNext()) {
                    E next = this.k.next();
                    if (a.this.j.contains(next)) {
                        return next;
                    }
                }
                return b();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Set set, Set set2) {
            super(null);
            this.i = set;
            this.j = set2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public v1o<E> iterator() {
            return new C0216a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.i.contains(obj) && this.j.contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return this.i.containsAll(collection) && this.j.containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return Collections.disjoint(this.j, this.i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            Iterator<E> it = this.i.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (this.j.contains(it.next())) {
                    i++;
                }
            }
            return i;
        }
    }

    public static class b<E> extends h.a<E> implements Set<E> {
        public b(Set<E> set, wse<? super E> wseVar) {
            super(set, wseVar);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            return Sets.a(this, obj);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return Sets.d(this);
        }
    }

    public static class c<E> extends b<E> implements SortedSet<E> {
        public c(SortedSet<E> sortedSet, wse<? super E> wseVar) {
            super(sortedSet, wseVar);
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return ((SortedSet) this.i).comparator();
        }

        @Override // java.util.SortedSet
        public E first() {
            return (E) Iterators.l(this.i.iterator(), this.j);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> headSet(E e) {
            return new c(((SortedSet) this.i).headSet(e), this.j);
        }

        @Override // java.util.SortedSet
        public E last() {
            SortedSet sortedSetHeadSet = (SortedSet) this.i;
            while (true) {
                E e = (Object) sortedSetHeadSet.last();
                if (this.j.apply(e)) {
                    return e;
                }
                sortedSetHeadSet = sortedSetHeadSet.headSet(e);
            }
        }

        @Override // java.util.SortedSet
        public SortedSet<E> subSet(E e, E e2) {
            return new c(((SortedSet) this.i).subSet(e, e2), this.j);
        }

        @Override // java.util.SortedSet
        public SortedSet<E> tailSet(E e) {
            return new c(((SortedSet) this.i).tailSet(e), this.j);
        }
    }

    public static abstract class d<E> extends AbstractSet<E> {
        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return Sets.l(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return super.retainAll((Collection) jse.s(collection));
        }
    }

    public static abstract class e<E> extends AbstractSet<E> {
        public /* synthetic */ e(r rVar) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean add(E e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean addAll(Collection<? extends E> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean removeAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        @Deprecated
        public final boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException();
        }

        public e() {
        }
    }

    public static boolean a(Set<?> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public static <E> Set<E> b(Set<E> set, wse<? super E> wseVar) {
        if (set instanceof SortedSet) {
            return c((SortedSet) set, wseVar);
        }
        if (!(set instanceof b)) {
            return new b((Set) jse.s(set), (wse) jse.s(wseVar));
        }
        b bVar = (b) set;
        return new b((Set) bVar.i, Predicates.c(bVar.j, wseVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> SortedSet<E> c(SortedSet<E> sortedSet, wse<? super E> wseVar) {
        if (!(sortedSet instanceof b)) {
            return new c((SortedSet) jse.s(sortedSet), (wse) jse.s(wseVar));
        }
        b bVar = (b) sortedSet;
        return new c((SortedSet) bVar.i, Predicates.c(bVar.j, wseVar));
    }

    public static int d(Set<?> set) {
        Iterator<?> it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static <E> e<E> e(Set<E> set, Set<?> set2) {
        jse.t(set, "set1");
        jse.t(set2, "set2");
        return new a(set, set2);
    }

    public static <E> Set<E> f() {
        return Collections.newSetFromMap(new ConcurrentHashMap());
    }

    public static <E> HashSet<E> g() {
        return new HashSet<>();
    }

    public static <E> HashSet<E> h(int i) {
        return new HashSet<>(Maps.e(i));
    }

    public static <E> Set<E> i() {
        return Collections.newSetFromMap(Maps.r());
    }

    public static <E> LinkedHashSet<E> j() {
        return new LinkedHashSet<>();
    }

    public static <E> LinkedHashSet<E> k(int i) {
        return new LinkedHashSet<>(Maps.e(i));
    }

    public static boolean l(Set<?> set, Collection<?> collection) {
        jse.s(collection);
        if (collection instanceof m) {
            collection = ((m) collection).elementSet();
        }
        return (!(collection instanceof Set) || collection.size() <= set.size()) ? m(set, collection.iterator()) : Iterators.u(set.iterator(), collection);
    }

    public static boolean m(Set<?> set, Iterator<?> it) {
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= set.remove(it.next());
        }
        return zRemove;
    }

    public static <E> NavigableSet<E> n(NavigableSet<E> navigableSet) {
        return ((navigableSet instanceof ImmutableCollection) || (navigableSet instanceof UnmodifiableNavigableSet)) ? navigableSet : new UnmodifiableNavigableSet(navigableSet);
    }

    public static final class UnmodifiableNavigableSet<E> extends t58<E> implements NavigableSet<E>, Serializable {
        private static final long serialVersionUID = 0;
        private final NavigableSet<E> delegate;
        private transient UnmodifiableNavigableSet<E> descendingSet;
        private final SortedSet<E> unmodifiableDelegate;

        public UnmodifiableNavigableSet(NavigableSet<E> navigableSet) {
            this.delegate = (NavigableSet) jse.s(navigableSet);
            this.unmodifiableDelegate = Collections.unmodifiableSortedSet(navigableSet);
        }

        @Override // java.util.NavigableSet
        public E ceiling(E e) {
            return this.delegate.ceiling(e);
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            return Iterators.B(this.delegate.descendingIterator());
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            UnmodifiableNavigableSet<E> unmodifiableNavigableSet = this.descendingSet;
            if (unmodifiableNavigableSet != null) {
                return unmodifiableNavigableSet;
            }
            UnmodifiableNavigableSet<E> unmodifiableNavigableSet2 = new UnmodifiableNavigableSet<>(this.delegate.descendingSet());
            this.descendingSet = unmodifiableNavigableSet2;
            unmodifiableNavigableSet2.descendingSet = this;
            return unmodifiableNavigableSet2;
        }

        @Override // java.util.NavigableSet
        public E floor(E e) {
            return this.delegate.floor(e);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E e, boolean z) {
            return Sets.n(this.delegate.headSet(e, z));
        }

        @Override // java.util.NavigableSet
        public E higher(E e) {
            return this.delegate.higher(e);
        }

        @Override // java.util.NavigableSet
        public E lower(E e) {
            return this.delegate.lower(e);
        }

        @Override // java.util.NavigableSet
        public E pollFirst() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public E pollLast() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E e, boolean z, E e2, boolean z2) {
            return Sets.n(this.delegate.subSet(e, z, e2, z2));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E e, boolean z) {
            return Sets.n(this.delegate.tailSet(e, z));
        }

        @Override // com.oplus.aiunit.vision.t58, com.oplus.aiunit.vision.l58, com.oplus.aiunit.vision.w48, com.oplus.aiunit.vision.j58
        public SortedSet<E> delegate() {
            return this.unmodifiableDelegate;
        }
    }
}
