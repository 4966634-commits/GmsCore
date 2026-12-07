package com.oplus.aiunit.vision;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* loaded from: classes4.dex */
public final class gha {

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> extends b38<T> {
        public final /* synthetic */ Iterable j;
        public final /* synthetic */ wse k;

        public a(Iterable iterable, wse wseVar) {
            this.j = iterable;
            this.k = wseVar;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.k(this.j.iterator(), this.k);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> extends b38<T> {
        public final /* synthetic */ Iterable j;
        public final /* synthetic */ f98 k;

        public b(Iterable iterable, f98 f98Var) {
            this.j = iterable;
            this.k = f98Var;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.A(this.j.iterator(), this.k);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class c<T> extends b38<T> {
        public final /* synthetic */ Iterable j;
        public final /* synthetic */ int k;

        public class a implements Iterator<T> {
            public boolean i = true;
            public final /* synthetic */ Iterator j;
            public final /* synthetic */ c k;

            public a(c cVar, Iterator it) {
                this.j = it;
                this.k = cVar;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.j.hasNext();
            }

            @Override // java.util.Iterator
            public T next() {
                T t = (T) this.j.next();
                this.i = false;
                return t;
            }

            @Override // java.util.Iterator
            public void remove() {
                cf3.e(!this.i);
                this.j.remove();
            }
        }

        public c(Iterable iterable, int i) {
            this.j = iterable;
            this.k = i;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            Iterable iterable = this.j;
            if (iterable instanceof List) {
                List list = (List) iterable;
                return list.subList(Math.min(list.size(), this.k), list.size()).iterator();
            }
            Iterator<T> it = iterable.iterator();
            Iterators.b(it, this.k);
            return new a(this, it);
        }
    }

    public static <T> boolean a(Collection<T> collection, Iterable<? extends T> iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : Iterators.a(collection, ((Iterable) jse.s(iterable)).iterator());
    }

    public static <T> boolean b(Iterable<T> iterable, wse<? super T> wseVar) {
        return Iterators.c(iterable.iterator(), wseVar);
    }

    public static <E> Collection<E> c(Iterable<E> iterable) {
        return iterable instanceof Collection ? (Collection) iterable : Lists.l(iterable.iterator());
    }

    public static <T> Iterable<T> d(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return b38.a(iterable, iterable2);
    }

    public static <T> Iterable<T> e(Iterable<T> iterable, wse<? super T> wseVar) {
        jse.s(iterable);
        jse.s(wseVar);
        return new a(iterable, wseVar);
    }

    public static <T> T f(Iterable<? extends T> iterable, T t) {
        return (T) Iterators.o(iterable.iterator(), t);
    }

    public static <T> T g(Iterable<T> iterable) {
        if (!(iterable instanceof List)) {
            return (T) Iterators.m(iterable.iterator());
        }
        List list = (List) iterable;
        if (list.isEmpty()) {
            throw new NoSuchElementException();
        }
        return (T) i(list);
    }

    public static <T> T h(Iterable<? extends T> iterable, T t) {
        if (iterable instanceof Collection) {
            if (((Collection) iterable).isEmpty()) {
                return t;
            }
            if (iterable instanceof List) {
                return (T) i(Lists.b(iterable));
            }
        }
        return (T) Iterators.n(iterable.iterator(), t);
    }

    public static <T> T i(List<T> list) {
        return list.get(list.size() - 1);
    }

    public static <T> T j(Iterable<T> iterable) {
        return (T) Iterators.p(iterable.iterator());
    }

    public static boolean k(Iterable<?> iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    public static <T> boolean l(Iterable<T> iterable, wse<? super T> wseVar) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? m((List) iterable, (wse) jse.s(wseVar)) : Iterators.v(iterable.iterator(), wseVar);
    }

    public static <T> boolean m(List<T> list, wse<? super T> wseVar) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            T t = list.get(i);
            if (!wseVar.apply(t)) {
                if (i > i2) {
                    try {
                        list.set(i2, t);
                    } catch (IllegalArgumentException unused) {
                        o(list, wseVar, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        o(list, wseVar, i2, i);
                        return true;
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
        return i != i2;
    }

    public static <T> Iterable<T> n(Iterable<T> iterable, int i) {
        jse.s(iterable);
        jse.e(i >= 0, "number to skip cannot be negative");
        return new c(iterable, i);
    }

    public static <T> void o(List<T> list, wse<? super T> wseVar, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (wseVar.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    public static Object[] p(Iterable<?> iterable) {
        return c(iterable).toArray();
    }

    public static <T> T[] q(Iterable<? extends T> iterable, T[] tArr) {
        return (T[]) c(iterable).toArray(tArr);
    }

    public static String r(Iterable<?> iterable) {
        return Iterators.z(iterable.iterator());
    }

    public static <F, T> Iterable<T> s(Iterable<F> iterable, f98<? super F, ? extends T> f98Var) {
        jse.s(iterable);
        jse.s(f98Var);
        return new b(iterable, f98Var);
    }
}
