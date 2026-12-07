package com.google.common.base;

import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.hxl;
import com.oplus.aiunit.vision.jse;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    public class a implements Iterable<T> {
        public final /* synthetic */ Iterable i;

        /* renamed from: com.google.common.base.Optional$a$a, reason: collision with other inner class name */
        public class C0207a extends AbstractIterator<T> {
            public final Iterator<? extends Optional<? extends T>> k;

            public C0207a() {
                this.k = (Iterator) jse.s(a.this.i.iterator());
            }

            @Override // com.google.common.base.AbstractIterator
            public T a() {
                while (this.k.hasNext()) {
                    Optional<? extends T> next = this.k.next();
                    if (next.isPresent()) {
                        return next.get();
                    }
                }
                return b();
            }
        }

        public a(Iterable iterable) {
            this.i = iterable;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new C0207a();
        }
    }

    public static <T> Optional<T> absent() {
        return Absent.withType();
    }

    public static <T> Optional<T> fromNullable(T t) {
        return t == null ? absent() : new Present(t);
    }

    public static <T> Optional<T> of(T t) {
        return new Present(jse.s(t));
    }

    public static <T> Iterable<T> presentInstances(Iterable<? extends Optional<? extends T>> iterable) {
        jse.s(iterable);
        return new a(iterable);
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(Object obj);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract Optional<T> or(Optional<? extends T> optional);

    public abstract T or(hxl<? extends T> hxlVar);

    public abstract T or(T t);

    public abstract T orNull();

    public abstract String toString();

    public abstract <V> Optional<V> transform(f98<? super T, V> f98Var);
}
