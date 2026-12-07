package com.google.common.collect;

import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.ImmutableRangeMap;
import com.google.common.collect.ImmutableRangeSet;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSetMultimap;
import com.google.common.collect.ImmutableSortedMap;
import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.LinkedHashMultiset;
import com.google.common.collect.MultimapBuilder;
import com.google.common.collect.Range;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.mlc;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* loaded from: classes4.dex */
public final class g {
    public static final Collector<Object, ?, ImmutableList<Object>> a = Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.wc3
        @Override // java.util.function.Supplier
        public final Object get() {
            return ImmutableList.builder();
        }
    }, new BiConsumer() { // from class: com.oplus.aiunit.vision.zc3
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((ImmutableList.a) obj).a(obj2);
        }
    }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.ad3
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((ImmutableList.a) obj).p((ImmutableList.a) obj2);
        }
    }, new Function() { // from class: com.oplus.aiunit.vision.bd3
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((ImmutableList.a) obj).e();
        }
    }, new Collector.Characteristics[0]);
    public static final Collector<Object, ?, ImmutableSet<Object>> b = Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.cd3
        @Override // java.util.function.Supplier
        public final Object get() {
            return ImmutableSet.builder();
        }
    }, new BiConsumer() { // from class: com.oplus.aiunit.vision.dd3
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((ImmutableSet.a) obj).a(obj2);
        }
    }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.fd3
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((ImmutableSet.a) obj).p((ImmutableSet.a) obj2);
        }
    }, new Function() { // from class: com.oplus.aiunit.vision.gd3
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((ImmutableSet.a) obj).e();
        }
    }, new Collector.Characteristics[0]);
    public static final Collector<Range<Comparable<?>>, ?, ImmutableRangeSet<Comparable<?>>> c = Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.hd3
        @Override // java.util.function.Supplier
        public final Object get() {
            return ImmutableRangeSet.builder();
        }
    }, new BiConsumer() { // from class: com.oplus.aiunit.vision.id3
        @Override // java.util.function.BiConsumer
        public final void accept(Object obj, Object obj2) {
            ((ImmutableRangeSet.a) obj).a((Range) obj2);
        }
    }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.xc3
        @Override // java.util.function.BiFunction
        public final Object apply(Object obj, Object obj2) {
            return ((ImmutableRangeSet.a) obj).d((ImmutableRangeSet.a) obj2);
        }
    }, new Function() { // from class: com.oplus.aiunit.vision.yc3
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((ImmutableRangeSet.a) obj).c();
        }
    }, new Collector.Characteristics[0]);

    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> A(final Function<? super T, ? extends E> function, final ToIntFunction<? super T> toIntFunction) {
        jse.s(function);
        jse.s(toIntFunction);
        return Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.nd3
            @Override // java.util.function.Supplier
            public final Object get() {
                return LinkedHashMultiset.create();
            }
        }, new BiConsumer() { // from class: com.oplus.aiunit.vision.od3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((com.google.common.collect.m) obj).add(jse.s(function.apply(obj2)), toIntFunction.applyAsInt(obj2));
            }
        }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.qd3
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return com.google.common.collect.g.j((com.google.common.collect.m) obj, (com.google.common.collect.m) obj2);
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.rd3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImmutableMultiset.copyFromEntries(((com.google.common.collect.m) obj).entrySet());
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, K extends Comparable<? super K>, V> Collector<T, ?, ImmutableRangeMap<K, V>> B(final Function<? super T, Range<K>> function, final Function<? super T, ? extends V> function2) {
        jse.s(function);
        jse.s(function2);
        return Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.tc3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ImmutableRangeMap.builder();
            }
        }, new BiConsumer() { // from class: com.oplus.aiunit.vision.ed3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableRangeMap.a) obj).c((Range) function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.pd3
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableRangeMap.a) obj).b((ImmutableRangeMap.a) obj2);
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.ae3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableRangeMap.a) obj).a();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <E extends Comparable<? super E>> Collector<Range<E>, ?, ImmutableRangeSet<E>> C() {
        return (Collector<Range<E>, ?, ImmutableRangeSet<E>>) c;
    }

    public static <E> Collector<E, ?, ImmutableSet<E>> D() {
        return (Collector<E, ?, ImmutableSet<E>>) b;
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> E(final Function<? super T, ? extends K> function, final Function<? super T, ? extends V> function2) {
        jse.t(function, "keyFunction");
        jse.t(function2, "valueFunction");
        return Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.me3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ImmutableSetMultimap.builder();
            }
        }, new BiConsumer() { // from class: com.oplus.aiunit.vision.ne3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableSetMultimap.a) obj).f(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.oe3
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableSetMultimap.a) obj).k((ImmutableSetMultimap.a) obj2);
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.pe3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableSetMultimap.a) obj).j();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, K, V> Collector<T, ?, ImmutableSortedMap<K, V>> F(final Comparator<? super K> comparator, final Function<? super T, ? extends K> function, final Function<? super T, ? extends V> function2) {
        jse.s(comparator);
        jse.s(function);
        jse.s(function2);
        return Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.le3
            @Override // java.util.function.Supplier
            public final Object get() {
                return com.google.common.collect.g.b(comparator);
            }
        }, new BiConsumer() { // from class: com.oplus.aiunit.vision.we3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableSortedMap.a) obj).h(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.xe3
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableSortedMap.a) obj).p((ImmutableSortedMap.a) obj2);
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.ye3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableSortedMap.a) obj).d();
            }
        }, Collector.Characteristics.UNORDERED);
    }

    public static <T, K, V> Collector<T, ?, ImmutableSortedMap<K, V>> G(final Comparator<? super K> comparator, Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        jse.s(comparator);
        jse.s(function);
        jse.s(function2);
        jse.s(binaryOperator);
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new Supplier() { // from class: com.oplus.aiunit.vision.wd3
            @Override // java.util.function.Supplier
            public final Object get() {
                return com.google.common.collect.g.k(comparator);
            }
        }), new Function() { // from class: com.oplus.aiunit.vision.xd3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImmutableSortedMap.copyOfSorted((TreeMap) obj);
            }
        });
    }

    public static <E> Collector<E, ?, ImmutableSortedSet<E>> H(final Comparator<? super E> comparator) {
        jse.s(comparator);
        return Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.de3
            @Override // java.util.function.Supplier
            public final Object get() {
                return com.google.common.collect.g.f(comparator);
            }
        }, new BiConsumer() { // from class: com.oplus.aiunit.vision.ee3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableSortedSet.a) obj).a(obj2);
            }
        }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.fe3
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableSortedSet.a) obj).p((ImmutableSortedSet.a) obj2);
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.ge3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableSortedSet.a) obj).e();
            }
        }, new Collector.Characteristics[0]);
    }

    public static /* synthetic */ ImmutableSortedMap.a b(Comparator comparator) {
        return new ImmutableSortedMap.a(comparator);
    }

    public static /* synthetic */ ImmutableSortedSet.a f(Comparator comparator) {
        return new ImmutableSortedSet.a(comparator);
    }

    public static /* synthetic */ m j(m mVar, m mVar2) {
        mVar.addAll(mVar2);
        return mVar;
    }

    public static /* synthetic */ TreeMap k(Comparator comparator) {
        return new TreeMap(comparator);
    }

    public static /* synthetic */ void n(Function function, Function function2, mlc mlcVar, Object obj) {
        final Collection collection = mlcVar.get(function.apply(obj));
        Stream stream = (Stream) function2.apply(obj);
        Objects.requireNonNull(collection);
        stream.forEachOrdered(new Consumer() { // from class: com.oplus.aiunit.vision.ve3
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                collection.add(obj2);
            }
        });
    }

    public static /* synthetic */ mlc r(mlc mlcVar, mlc mlcVar2) {
        mlcVar.putAll(mlcVar2);
        return mlcVar;
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> s(final Function<? super T, ? extends K> function, final Function<? super T, ? extends Stream<? extends V>> function2) {
        jse.s(function);
        jse.s(function2);
        Function function3 = new Function() { // from class: com.oplus.aiunit.vision.jd3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return jse.s(function.apply(obj));
            }
        };
        Function function4 = new Function() { // from class: com.oplus.aiunit.vision.kd3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Stream) function2.apply(obj)).peek(new ue3());
            }
        };
        final MultimapBuilder.d<Object, Object> dVarA = MultimapBuilder.c().a();
        Objects.requireNonNull(dVarA);
        return Collectors.collectingAndThen(u(function3, function4, new Supplier() { // from class: com.oplus.aiunit.vision.ld3
            @Override // java.util.function.Supplier
            public final Object get() {
                return dVarA.g();
            }
        }), new Function() { // from class: com.oplus.aiunit.vision.md3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImmutableListMultimap.copyOf((mlc) obj);
            }
        });
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> t(final Function<? super T, ? extends K> function, final Function<? super T, ? extends Stream<? extends V>> function2) {
        jse.s(function);
        jse.s(function2);
        Function function3 = new Function() { // from class: com.oplus.aiunit.vision.sd3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return jse.s(function.apply(obj));
            }
        };
        Function function4 = new Function() { // from class: com.oplus.aiunit.vision.td3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((Stream) function2.apply(obj)).peek(new ue3());
            }
        };
        final MultimapBuilder.f<Object, Object> fVarD = MultimapBuilder.c().d();
        Objects.requireNonNull(fVarD);
        return Collectors.collectingAndThen(u(function3, function4, new Supplier() { // from class: com.oplus.aiunit.vision.ud3
            @Override // java.util.function.Supplier
            public final Object get() {
                return fVarD.g();
            }
        }), new Function() { // from class: com.oplus.aiunit.vision.vd3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImmutableSetMultimap.copyOf((mlc) obj);
            }
        });
    }

    public static <T, K, V, M extends mlc<K, V>> Collector<T, ?, M> u(final Function<? super T, ? extends K> function, final Function<? super T, ? extends Stream<? extends V>> function2, Supplier<M> supplier) {
        jse.s(function);
        jse.s(function2);
        jse.s(supplier);
        return Collector.of(supplier, new BiConsumer() { // from class: com.oplus.aiunit.vision.se3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                com.google.common.collect.g.n(function, function2, (mlc) obj, obj2);
            }
        }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.te3
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return com.google.common.collect.g.r((mlc) obj, (mlc) obj2);
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, K, V> Collector<T, ?, ImmutableBiMap<K, V>> v(final Function<? super T, ? extends K> function, final Function<? super T, ? extends V> function2) {
        jse.s(function);
        jse.s(function2);
        return Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.ze3
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ImmutableBiMap.a();
            }
        }, new BiConsumer() { // from class: com.oplus.aiunit.vision.af3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableBiMap.a) obj).h(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.uc3
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableBiMap.a) obj).e((ImmutableBiMap.a) obj2);
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.vc3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableBiMap.a) obj).d();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <E> Collector<E, ?, ImmutableList<E>> w() {
        return (Collector<E, ?, ImmutableList<E>>) a;
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> x(final Function<? super T, ? extends K> function, final Function<? super T, ? extends V> function2) {
        jse.t(function, "keyFunction");
        jse.t(function2, "valueFunction");
        return Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.he3
            @Override // java.util.function.Supplier
            public final Object get() {
                return ImmutableListMultimap.builder();
            }
        }, new BiConsumer() { // from class: com.oplus.aiunit.vision.ie3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableListMultimap.a) obj).f(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.je3
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableListMultimap.a) obj).k((ImmutableListMultimap.a) obj2);
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.ke3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableListMultimap.a) obj).j();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> y(final Function<? super T, ? extends K> function, final Function<? super T, ? extends V> function2) {
        jse.s(function);
        jse.s(function2);
        return Collector.of(new Supplier() { // from class: com.oplus.aiunit.vision.yd3
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ImmutableMap.b();
            }
        }, new BiConsumer() { // from class: com.oplus.aiunit.vision.zd3
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((ImmutableMap.b) obj).h(function.apply(obj2), function2.apply(obj2));
            }
        }, new BinaryOperator() { // from class: com.oplus.aiunit.vision.be3
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return ((ImmutableMap.b) obj).e((ImmutableMap.b) obj2);
            }
        }, new Function() { // from class: com.oplus.aiunit.vision.ce3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((ImmutableMap.b) obj).d();
            }
        }, new Collector.Characteristics[0]);
    }

    public static <T, K, V> Collector<T, ?, ImmutableMap<K, V>> z(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2, BinaryOperator<V> binaryOperator) {
        jse.s(function);
        jse.s(function2);
        jse.s(binaryOperator);
        return Collectors.collectingAndThen(Collectors.toMap(function, function2, binaryOperator, new Supplier() { // from class: com.oplus.aiunit.vision.qe3
            @Override // java.util.function.Supplier
            public final Object get() {
                return new LinkedHashMap();
            }
        }), new Function() { // from class: com.oplus.aiunit.vision.re3
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ImmutableMap.copyOf((Map) obj);
            }
        });
    }
}
