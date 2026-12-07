package com.google.common.collect;

import com.google.common.primitives.Ints;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.c8;
import com.oplus.aiunit.vision.cf3;
import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.gbe;
import com.oplus.aiunit.vision.itn;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.v1o;
import com.oplus.aiunit.vision.w1o;
import com.oplus.aiunit.vision.wse;
import com.oplus.aiunit.vision.y2d;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Queue;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes4.dex */
public final class Iterators {

    public enum EmptyModifiableIterator implements Iterator<Object> {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            cf3.e(false);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class a<T> extends v1o<T> {
        public final /* synthetic */ Iterator i;

        public a(Iterator it) {
            this.i = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.i.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            return (T) this.i.next();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> extends AbstractIterator<T> {
        public final /* synthetic */ Iterator k;
        public final /* synthetic */ wse l;

        public b(Iterator it, wse wseVar) {
            this.k = it;
            this.l = wseVar;
        }

        @Override // com.google.common.collect.AbstractIterator
        public T a() {
            while (this.k.hasNext()) {
                T t = (T) this.k.next();
                if (this.l.apply(t)) {
                    return t;
                }
            }
            return b();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T, F] */
    public class c<F, T> extends itn<F, T> {
        public final /* synthetic */ f98 j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Iterator it, f98 f98Var) {
            super(it);
            this.j = f98Var;
        }

        @Override // com.oplus.aiunit.vision.itn
        public T a(F f) {
            return (T) this.j.apply(f);
        }
    }

    public static final class d<T> extends c8<T> {
        public static final w1o<Object> l = new d(new Object[0], 0);
        public final T[] k;

        public d(T[] tArr, int i) {
            super(tArr.length, i);
            this.k = tArr;
        }

        @Override // com.oplus.aiunit.vision.c8
        public T a(int i) {
            return this.k[i];
        }
    }

    public static class e<T> implements Iterator<T> {
        public Iterator<? extends T> i;
        public Iterator<? extends T> j = Iterators.h();
        public Iterator<? extends Iterator<? extends T>> k;
        public Deque<Iterator<? extends Iterator<? extends T>>> l;

        public e(Iterator<? extends Iterator<? extends T>> it) {
            this.k = (Iterator) jse.s(it);
        }

        public final Iterator<? extends Iterator<? extends T>> a() {
            while (true) {
                Iterator<? extends Iterator<? extends T>> it = this.k;
                if (it != null && it.hasNext()) {
                    return this.k;
                }
                Deque<Iterator<? extends Iterator<? extends T>>> deque = this.l;
                if (deque == null || deque.isEmpty()) {
                    return null;
                }
                this.k = this.l.removeFirst();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (!((Iterator) jse.s(this.j)).hasNext()) {
                Iterator<? extends Iterator<? extends T>> itA = a();
                this.k = itA;
                if (itA == null) {
                    return false;
                }
                Iterator<? extends T> next = itA.next();
                this.j = next;
                if (next instanceof e) {
                    e eVar = (e) next;
                    this.j = eVar.j;
                    if (this.l == null) {
                        this.l = new ArrayDeque();
                    }
                    this.l.addFirst(this.k);
                    if (eVar.l != null) {
                        while (!eVar.l.isEmpty()) {
                            this.l.addFirst(eVar.l.removeLast());
                        }
                    }
                    this.k = eVar.k;
                }
            }
            return true;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Iterator<? extends T> it = this.j;
            this.i = it;
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            Iterator<? extends T> it = this.i;
            if (it == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            it.remove();
            this.i = null;
        }
    }

    public static class f<T> extends v1o<T> {
        public final Queue<gbe<T>> i;

        public f(Iterable<? extends Iterator<? extends T>> iterable, final Comparator<? super T> comparator) {
            this.i = new PriorityQueue(2, new Comparator() { // from class: com.oplus.aiunit.vision.hha
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return comparator.compare(((gbe) obj).peek(), ((gbe) obj2).peek());
                }
            });
            for (Iterator<? extends T> it : iterable) {
                if (it.hasNext()) {
                    this.i.add(Iterators.s(it));
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.i.isEmpty();
        }

        @Override // java.util.Iterator
        public T next() {
            gbe<T> gbeVarRemove = this.i.remove();
            T next = gbeVarRemove.next();
            if (gbeVarRemove.hasNext()) {
                this.i.add(gbeVarRemove);
            }
            return next;
        }
    }

    public static class g<E> implements gbe<E> {
        public final Iterator<? extends E> i;
        public boolean j;
        public E k;

        public g(Iterator<? extends E> it) {
            this.i = (Iterator) jse.s(it);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.j || this.i.hasNext();
        }

        @Override // com.oplus.aiunit.vision.gbe, java.util.Iterator
        public E next() {
            if (!this.j) {
                return this.i.next();
            }
            E e = (E) y2d.a(this.k);
            this.j = false;
            this.k = null;
            return e;
        }

        @Override // com.oplus.aiunit.vision.gbe
        public E peek() {
            if (!this.j) {
                this.k = this.i.next();
                this.j = true;
            }
            return (E) y2d.a(this.k);
        }

        @Override // java.util.Iterator
        public void remove() {
            jse.z(!this.j, "Can't remove after you've peeked at next");
            this.i.remove();
        }
    }

    public static final class h<T> extends v1o<T> {
        public final T i;
        public boolean j;

        public h(T t) {
            this.i = t;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.j;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.j) {
                throw new NoSuchElementException();
            }
            this.j = true;
            return this.i;
        }
    }

    public static <F, T> Iterator<T> A(Iterator<F> it, f98<? super F, ? extends T> f98Var) {
        jse.s(f98Var);
        return new c(it, f98Var);
    }

    public static <T> v1o<T> B(Iterator<? extends T> it) {
        jse.s(it);
        return it instanceof v1o ? (v1o) it : new a(it);
    }

    public static <T> boolean a(Collection<T> collection, Iterator<? extends T> it) {
        jse.s(collection);
        jse.s(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static int b(Iterator<?> it, int i) {
        jse.s(it);
        int i2 = 0;
        jse.e(i >= 0, "numberToAdvance must be nonnegative");
        while (i2 < i && it.hasNext()) {
            it.next();
            i2++;
        }
        return i2;
    }

    public static <T> boolean c(Iterator<T> it, wse<? super T> wseVar) {
        return q(it, wseVar) != -1;
    }

    public static void d(Iterator<?> it) {
        jse.s(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static <T> Iterator<T> e(Iterator<? extends Iterator<? extends T>> it) {
        return new e(it);
    }

    public static boolean f(Iterator<?> it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(Iterator<?> it, Iterator<?> it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !jcd.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static <T> v1o<T> h() {
        return i();
    }

    public static <T> w1o<T> i() {
        return (w1o<T>) d.l;
    }

    public static <T> Iterator<T> j() {
        return EmptyModifiableIterator.INSTANCE;
    }

    public static <T> v1o<T> k(Iterator<T> it, wse<? super T> wseVar) {
        jse.s(it);
        jse.s(wseVar);
        return new b(it, wseVar);
    }

    public static <T> T l(Iterator<T> it, wse<? super T> wseVar) {
        jse.s(it);
        jse.s(wseVar);
        while (it.hasNext()) {
            T next = it.next();
            if (wseVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    public static <T> T m(Iterator<T> it) {
        T next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static <T> T n(Iterator<? extends T> it, T t) {
        return it.hasNext() ? (T) m(it) : t;
    }

    public static <T> T o(Iterator<? extends T> it, T t) {
        return it.hasNext() ? it.next() : t;
    }

    public static <T> T p(Iterator<T> it) {
        T next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("expected one element but was: <");
        sb.append(next);
        for (int i = 0; i < 4 && it.hasNext(); i++) {
            sb.append(Consistents.SPLIT_DOS);
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append(Typography.greater);
        throw new IllegalArgumentException(sb.toString());
    }

    public static <T> int q(Iterator<T> it, wse<? super T> wseVar) {
        jse.t(wseVar, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (wseVar.apply(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static <T> v1o<T> r(Iterable<? extends Iterator<? extends T>> iterable, Comparator<? super T> comparator) {
        jse.t(iterable, "iterators");
        jse.t(comparator, "comparator");
        return new f(iterable, comparator);
    }

    public static <T> gbe<T> s(Iterator<? extends T> it) {
        return it instanceof g ? (g) it : new g(it);
    }

    public static <T> T t(Iterator<T> it) {
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        it.remove();
        return next;
    }

    public static boolean u(Iterator<?> it, Collection<?> collection) {
        jse.s(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static <T> boolean v(Iterator<T> it, wse<? super T> wseVar) {
        jse.s(wseVar);
        boolean z = false;
        while (it.hasNext()) {
            if (wseVar.apply(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static boolean w(Iterator<?> it, Collection<?> collection) {
        jse.s(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static <T> v1o<T> x(T t) {
        return new h(t);
    }

    public static int y(Iterator<?> it) {
        long j = 0;
        while (it.hasNext()) {
            it.next();
            j++;
        }
        return Ints.m(j);
    }

    public static String z(Iterator<?> it) {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(Consistents.SPLIT_DOS);
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }
}
