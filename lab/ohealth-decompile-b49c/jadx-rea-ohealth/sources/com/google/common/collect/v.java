package com.google.common.collect;

import com.google.common.collect.ImmutableTable;
import com.google.common.collect.Tables;
import com.google.common.collect.v;
import com.oplus.aiunit.vision.jse;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;

/* loaded from: classes4.dex */
public final class v {

    public static final class b<R, C, V> {
        public final List<c<R, C, V>> a;
        public final u<R, C, c<R, C, V>> b;

        public b() {
            this.a = new ArrayList();
            this.b = HashBasedTable.create();
        }

        public b<R, C, V> a(b<R, C, V> bVar, BinaryOperator<V> binaryOperator) {
            for (c<R, C, V> cVar : bVar.a) {
                b(cVar.getRowKey(), cVar.getColumnKey(), cVar.getValue(), binaryOperator);
            }
            return this;
        }

        public void b(R r, C c, V v, BinaryOperator<V> binaryOperator) {
            c<R, C, V> cVar = this.b.get(r, c);
            if (cVar != null) {
                cVar.a(v, binaryOperator);
                return;
            }
            c<R, C, V> cVar2 = new c<>(r, c, v);
            this.a.add(cVar2);
            this.b.put(r, c, cVar2);
        }

        public ImmutableTable<R, C, V> c() {
            return ImmutableTable.copyOf(this.a);
        }
    }

    public static final class c<R, C, V> extends Tables.b<R, C, V> {
        public final R i;
        public final C j;
        public V k;

        public c(R r, C c, V v) {
            this.i = (R) jse.t(r, "row");
            this.j = (C) jse.t(c, "column");
            this.k = (V) jse.t(v, "value");
        }

        public void a(V v, BinaryOperator<V> binaryOperator) {
            jse.t(v, "value");
            this.k = (V) jse.t(binaryOperator.apply(this.k, v), "mergeFunction.apply");
        }

        @Override // com.google.common.collect.u.a
        public C getColumnKey() {
            return this.j;
        }

        @Override // com.google.common.collect.u.a
        public R getRowKey() {
            return this.i;
        }

        @Override // com.google.common.collect.u.a
        public V getValue() {
            return this.k;
        }
    }

    public static /* synthetic */ b d() {
        return new b();
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> f(final Function<? super T, ? extends R> function, final Function<? super T, ? extends C> function2, final Function<? super T, ? extends V> function3) {
        jse.t(function, "rowFunction");
        jse.t(function2, "columnFunction");
        jse.t(function3, "valueFunction");
        return Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.mjm
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ImmutableTable.a();
            }
        }, new BiConsumer() { // from class: com.oplus.aiunit.vision.njm
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableTable.a) obj).e(function.apply(obj2), function2.apply(obj2), function3.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.ojm
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableTable.a) obj).c((ImmutableTable.a) obj2);
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.pjm
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableTable.a) obj).a();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, R, C, V> Collector<T, ?, ImmutableTable<R, C, V>> g(final Function<? super T, ? extends R> function, final Function<? super T, ? extends C> function2, final Function<? super T, ? extends V> function3, final BinaryOperator<V> binaryOperator) {
        jse.t(function, "rowFunction");
        jse.t(function2, "columnFunction");
        jse.t(function3, "valueFunction");
        jse.t(binaryOperator, "mergeFunction");
        return Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.ijm
            @Override // java.util.function.Supplier
            public final Object get() {
                return com.google.common.collect.v.d();
            }
        }, new BiConsumer() { // from class: com.oplus.aiunit.vision.jjm
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                v.b bVar = (v.b) obj;
                bVar.b(function.apply(obj2), function2.apply(obj2), function3.apply(obj2), binaryOperator);
            }
        }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.kjm
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((v.b) obj).a((v.b) obj2, binaryOperator);
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.ljm
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((v.b) obj).c();
            }
        }, new Collector.Characteristics[0]);
    }
}
