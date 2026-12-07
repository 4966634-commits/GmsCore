package com.google.common.collect;

import com.google.common.collect.u;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.c7h;
import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* loaded from: classes4.dex */
public final class Tables {
    public static final f98<? extends Map<?, ?>, ? extends Map<?, ?>> a = new a();

    public static final class ImmutableCell<R, C, V> extends b<R, C, V> implements Serializable {
        private static final long serialVersionUID = 0;
        private final C columnKey;
        private final R rowKey;
        private final V value;

        public ImmutableCell(R r, C c, V v) {
            this.rowKey = r;
            this.columnKey = c;
            this.value = v;
        }

        @Override // com.google.common.collect.u.a
        public C getColumnKey() {
            return this.columnKey;
        }

        @Override // com.google.common.collect.u.a
        public R getRowKey() {
            return this.rowKey;
        }

        @Override // com.google.common.collect.u.a
        public V getValue() {
            return this.value;
        }
    }

    public static final class UnmodifiableRowSortedMap<R, C, V> extends UnmodifiableTable<R, C, V> implements c7h<R, C, V> {
        private static final long serialVersionUID = 0;

        public UnmodifiableRowSortedMap(c7h<R, ? extends C, ? extends V> c7hVar) {
            super(c7hVar);
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.k, com.google.common.collect.u
        public SortedSet<R> rowKeySet() {
            return Collections.unmodifiableSortedSet(delegate().rowKeySet());
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.k, com.google.common.collect.u
        public SortedMap<R, Map<C, V>> rowMap() {
            return Collections.unmodifiableSortedMap(Maps.E(delegate().rowMap(), Tables.d()));
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.k, com.oplus.aiunit.vision.j58
        public c7h<R, C, V> delegate() {
            return (c7h) super.delegate();
        }
    }

    public static class UnmodifiableTable<R, C, V> extends k<R, C, V> implements Serializable {
        private static final long serialVersionUID = 0;
        final u<? extends R, ? extends C, ? extends V> delegate;

        public UnmodifiableTable(u<? extends R, ? extends C, ? extends V> uVar) {
            this.delegate = (u) jse.s(uVar);
        }

        @Override // com.google.common.collect.k, com.google.common.collect.u
        public Set<u.a<R, C, V>> cellSet() {
            return Collections.unmodifiableSet(super.cellSet());
        }

        @Override // com.google.common.collect.k, com.google.common.collect.u
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.k, com.google.common.collect.u
        public Map<R, V> column(C c) {
            return Collections.unmodifiableMap(super.column(c));
        }

        @Override // com.google.common.collect.k, com.google.common.collect.u
        public Set<C> columnKeySet() {
            return Collections.unmodifiableSet(super.columnKeySet());
        }

        @Override // com.google.common.collect.k, com.google.common.collect.u
        public Map<C, Map<R, V>> columnMap() {
            return Collections.unmodifiableMap(Maps.D(super.columnMap(), Tables.d()));
        }

        @Override // com.google.common.collect.k, com.google.common.collect.u
        public V put(R r, C c, V v) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.k, com.google.common.collect.u
        public void putAll(u<? extends R, ? extends C, ? extends V> uVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.k, com.google.common.collect.u
        public V remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.k, com.google.common.collect.u
        public Map<C, V> row(R r) {
            return Collections.unmodifiableMap(super.row(r));
        }

        @Override // com.google.common.collect.k, com.google.common.collect.u
        public Set<R> rowKeySet() {
            return Collections.unmodifiableSet(super.rowKeySet());
        }

        @Override // com.google.common.collect.k, com.google.common.collect.u
        public Map<R, Map<C, V>> rowMap() {
            return Collections.unmodifiableMap(Maps.D(super.rowMap(), Tables.d()));
        }

        @Override // com.google.common.collect.k, com.google.common.collect.u
        public Collection<V> values() {
            return Collections.unmodifiableCollection(super.values());
        }

        @Override // com.google.common.collect.k, com.oplus.aiunit.vision.j58
        public u<R, C, V> delegate() {
            return this.delegate;
        }
    }

    public class a implements f98<Map<Object, Object>, Map<Object, Object>> {
        @Override // com.oplus.aiunit.vision.f98
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<Object, Object> apply(Map<Object, Object> map) {
            return Collections.unmodifiableMap(map);
        }
    }

    public static abstract class b<R, C, V> implements u.a<R, C, V> {
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof u.a) {
                u.a aVar = (u.a) obj;
                if (jcd.a(getRowKey(), aVar.getRowKey()) && jcd.a(getColumnKey(), aVar.getColumnKey()) && jcd.a(getValue(), aVar.getValue())) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return jcd.b(getRowKey(), getColumnKey(), getValue());
        }

        public String toString() {
            return "(" + getRowKey() + Consistents.CONTACT_DOS + getColumnKey() + ")=" + getValue();
        }
    }

    public static boolean b(u<?, ?, ?> uVar, Object obj) {
        if (obj == uVar) {
            return true;
        }
        if (obj instanceof u) {
            return uVar.cellSet().equals(((u) obj).cellSet());
        }
        return false;
    }

    public static <R, C, V> u.a<R, C, V> c(R r, C c, V v) {
        return new ImmutableCell(r, c, v);
    }

    public static <K, V> f98<Map<K, V>, Map<K, V>> d() {
        return (f98<Map<K, V>, Map<K, V>>) a;
    }
}
