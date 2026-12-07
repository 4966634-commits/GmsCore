package com.google.common.collect;

import com.oplus.aiunit.vision.awa;
import com.oplus.aiunit.vision.cf3;
import com.oplus.aiunit.vision.hxl;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.v5i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* loaded from: classes4.dex */
public abstract class MultimapBuilder<K0, V0> {

    public static final class ArrayListSupplier<V> implements hxl<List<V>>, Serializable {
        private final int expectedValuesPerKey;

        public ArrayListSupplier(int i) {
            this.expectedValuesPerKey = cf3.b(i, "expectedValuesPerKey");
        }

        @Override // com.oplus.aiunit.vision.hxl
        public List<V> get() {
            return new ArrayList(this.expectedValuesPerKey);
        }
    }

    public static final class EnumSetSupplier<V extends Enum<V>> implements hxl<Set<V>>, Serializable {
        private final Class<V> clazz;

        public EnumSetSupplier(Class<V> cls) {
            this.clazz = (Class) jse.s(cls);
        }

        @Override // com.oplus.aiunit.vision.hxl
        public Set<V> get() {
            return EnumSet.noneOf(this.clazz);
        }
    }

    public static final class HashSetSupplier<V> implements hxl<Set<V>>, Serializable {
        private final int expectedValuesPerKey;

        public HashSetSupplier(int i) {
            this.expectedValuesPerKey = cf3.b(i, "expectedValuesPerKey");
        }

        @Override // com.oplus.aiunit.vision.hxl
        public Set<V> get() {
            return o.e(this.expectedValuesPerKey);
        }
    }

    public static final class LinkedHashSetSupplier<V> implements hxl<Set<V>>, Serializable {
        private final int expectedValuesPerKey;

        public LinkedHashSetSupplier(int i) {
            this.expectedValuesPerKey = cf3.b(i, "expectedValuesPerKey");
        }

        @Override // com.oplus.aiunit.vision.hxl
        public Set<V> get() {
            return o.g(this.expectedValuesPerKey);
        }
    }

    public enum LinkedListSupplier implements hxl<List<?>> {
        INSTANCE;

        public static <V> hxl<List<V>> instance() {
            return INSTANCE;
        }

        @Override // com.oplus.aiunit.vision.hxl
        public List<?> get() {
            return new LinkedList();
        }
    }

    public static final class TreeSetSupplier<V> implements hxl<SortedSet<V>>, Serializable {
        private final Comparator<? super V> comparator;

        public TreeSetSupplier(Comparator<? super V> comparator) {
            this.comparator = (Comparator) jse.s(comparator);
        }

        @Override // com.oplus.aiunit.vision.hxl
        public SortedSet<V> get() {
            return new TreeSet(this.comparator);
        }
    }

    public class a extends e<Object> {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // com.google.common.collect.MultimapBuilder.e
        public <K, V> Map<K, Collection<V>> c() {
            return o.d(this.a);
        }
    }

    public class b extends e<Object> {
        public final /* synthetic */ int a;

        public b(int i) {
            this.a = i;
        }

        @Override // com.google.common.collect.MultimapBuilder.e
        public <K, V> Map<K, Collection<V>> c() {
            return o.f(this.a);
        }
    }

    public class c extends e<K0> {
        public final /* synthetic */ Comparator a;

        public c(Comparator comparator) {
            this.a = comparator;
        }

        @Override // com.google.common.collect.MultimapBuilder.e
        public <K extends K0, V> Map<K, Collection<V>> c() {
            return new TreeMap(this.a);
        }
    }

    public static abstract class d<K0, V0> extends MultimapBuilder<K0, V0> {
        public d() {
            super(null);
        }

        public abstract <K extends K0, V extends V0> awa<K, V> g();
    }

    public static abstract class e<K0> {

        public class a extends d<K0, Object> {
            public final /* synthetic */ int a;
            public final /* synthetic */ e b;

            public a(e eVar, int i) {
                this.a = i;
                this.b = eVar;
            }

            @Override // com.google.common.collect.MultimapBuilder.d
            public <K extends K0, V> awa<K, V> g() {
                return Multimaps.d(this.b.c(), new ArrayListSupplier(this.a));
            }
        }

        public class b extends f<K0, Object> {
            public final /* synthetic */ int a;
            public final /* synthetic */ e b;

            public b(e eVar, int i) {
                this.a = i;
                this.b = eVar;
            }

            @Override // com.google.common.collect.MultimapBuilder.f
            public <K extends K0, V> v5i<K, V> g() {
                return Multimaps.e(this.b.c(), new LinkedHashSetSupplier(this.a));
            }
        }

        public d<K0, Object> a() {
            return b(2);
        }

        public d<K0, Object> b(int i) {
            cf3.b(i, "expectedValuesPerKey");
            return new a(this, i);
        }

        public abstract <K extends K0, V> Map<K, Collection<V>> c();

        public f<K0, Object> d() {
            return e(2);
        }

        public f<K0, Object> e(int i) {
            cf3.b(i, "expectedValuesPerKey");
            return new b(this, i);
        }
    }

    public static abstract class f<K0, V0> extends MultimapBuilder<K0, V0> {
        public f() {
            super(null);
        }

        public abstract <K extends K0, V extends V0> v5i<K, V> g();
    }

    public /* synthetic */ MultimapBuilder(a aVar) {
        this();
    }

    public static e<Object> a() {
        return b(8);
    }

    public static e<Object> b(int i) {
        cf3.b(i, "expectedKeys");
        return new a(i);
    }

    public static e<Object> c() {
        return d(8);
    }

    public static e<Object> d(int i) {
        cf3.b(i, "expectedKeys");
        return new b(i);
    }

    public static e<Comparable> e() {
        return f(Ordering.natural());
    }

    public static <K0> e<K0> f(Comparator<K0> comparator) {
        jse.s(comparator);
        return new c(comparator);
    }

    public MultimapBuilder() {
    }
}
