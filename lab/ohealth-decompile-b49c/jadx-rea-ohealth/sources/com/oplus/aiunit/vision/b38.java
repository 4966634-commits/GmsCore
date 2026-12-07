package com.oplus.aiunit.vision;

import com.google.common.base.Optional;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import java.util.Iterator;

/* loaded from: classes4.dex */
public abstract class b38<E> implements Iterable<E> {
    public final Optional<Iterable<E>> i;

    public class a extends b38<E> {
        public final /* synthetic */ Iterable j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Iterable iterable, Iterable iterable2) {
            super(iterable);
            this.j = iterable2;
        }

        @Override // java.lang.Iterable
        public Iterator<E> iterator() {
            return this.j.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> extends b38<T> {
        public final /* synthetic */ Iterable[] j;

        public class a extends c8<Iterator<? extends T>> {
            public a(int i) {
                super(i);
            }

            @Override // com.oplus.aiunit.vision.c8
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Iterator<? extends T> a(int i) {
                return b.this.j[i].iterator();
            }
        }

        public b(Iterable[] iterableArr) {
            this.j = iterableArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return Iterators.e(new a(this.j.length));
        }
    }

    public b38() {
        this.i = Optional.absent();
    }

    public static <T> b38<T> a(Iterable<? extends T> iterable, Iterable<? extends T> iterable2) {
        return b(iterable, iterable2);
    }

    public static <T> b38<T> b(Iterable<? extends T>... iterableArr) {
        for (Iterable<? extends T> iterable : iterableArr) {
            jse.s(iterable);
        }
        return new b(iterableArr);
    }

    public static <E> b38<E> d(Iterable<E> iterable) {
        return iterable instanceof b38 ? (b38) iterable : new a(iterable, iterable);
    }

    public final b38<E> c(wse<? super E> wseVar) {
        return d(gha.e(e(), wseVar));
    }

    public final Iterable<E> e() {
        return this.i.or((Optional<Iterable<E>>) this);
    }

    public final ImmutableSet<E> f() {
        return ImmutableSet.copyOf(e());
    }

    public String toString() {
        return gha.r(e());
    }

    public b38(Iterable<E> iterable) {
        this.i = Optional.of(iterable);
    }
}
