package com.google.common.collect;

import com.google.common.collect.u;
import com.oplus.aiunit.vision.itn;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public abstract class e<R, C, V> implements u<R, C, V> {
    private transient Set<u.a<R, C, V>> cellSet;
    private transient Collection<V> values;

    public class a extends itn<u.a<R, C, V>, V> {
        public a(Iterator it) {
            super(it);
        }

        @Override // com.oplus.aiunit.vision.itn
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public V a(u.a<R, C, V> aVar) {
            return aVar.getValue();
        }
    }

    public class b extends AbstractSet<u.a<R, C, V>> {
        public b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            e.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof u.a) {
                u.a aVar = (u.a) obj;
                Map map = (Map) Maps.x(e.this.rowMap(), aVar.getRowKey());
                if (map != null && h.c(map.entrySet(), Maps.j(aVar.getColumnKey(), aVar.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<u.a<R, C, V>> iterator() {
            return e.this.cellIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (obj instanceof u.a) {
                u.a aVar = (u.a) obj;
                Map map = (Map) Maps.x(e.this.rowMap(), aVar.getRowKey());
                if (map != null && h.d(map.entrySet(), Maps.j(aVar.getColumnKey(), aVar.getValue()))) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return e.this.size();
        }
    }

    public class c extends AbstractCollection<V> {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            e.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return e.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return e.this.valuesIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return e.this.size();
        }
    }

    public abstract Iterator<u.a<R, C, V>> cellIterator();

    @Override // com.google.common.collect.u
    public Set<u.a<R, C, V>> cellSet() {
        Set<u.a<R, C, V>> set = this.cellSet;
        if (set != null) {
            return set;
        }
        Set<u.a<R, C, V>> setCreateCellSet = createCellSet();
        this.cellSet = setCreateCellSet;
        return setCreateCellSet;
    }

    @Override // com.google.common.collect.u
    public void clear() {
        Iterators.d(cellSet().iterator());
    }

    @Override // com.google.common.collect.u
    public Set<C> columnKeySet() {
        return columnMap().keySet();
    }

    @Override // com.google.common.collect.u
    public boolean contains(Object obj, Object obj2) {
        Map map = (Map) Maps.x(rowMap(), obj);
        return map != null && Maps.w(map, obj2);
    }

    @Override // com.google.common.collect.u
    public boolean containsColumn(Object obj) {
        return Maps.w(columnMap(), obj);
    }

    @Override // com.google.common.collect.u
    public boolean containsRow(Object obj) {
        return Maps.w(rowMap(), obj);
    }

    @Override // com.google.common.collect.u
    public boolean containsValue(Object obj) {
        Iterator<Map<C, V>> it = rowMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().containsValue(obj)) {
                return true;
            }
        }
        return false;
    }

    public Set<u.a<R, C, V>> createCellSet() {
        return new b();
    }

    public Collection<V> createValues() {
        return new c();
    }

    @Override // com.google.common.collect.u
    public boolean equals(Object obj) {
        return Tables.b(this, obj);
    }

    @Override // com.google.common.collect.u
    public V get(Object obj, Object obj2) {
        Map map = (Map) Maps.x(rowMap(), obj);
        if (map == null) {
            return null;
        }
        return (V) Maps.x(map, obj2);
    }

    @Override // com.google.common.collect.u
    public int hashCode() {
        return cellSet().hashCode();
    }

    @Override // com.google.common.collect.u
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.google.common.collect.u
    public V put(R r, C c2, V v) {
        return row(r).put(c2, v);
    }

    @Override // com.google.common.collect.u
    public void putAll(u<? extends R, ? extends C, ? extends V> uVar) {
        for (u.a<? extends R, ? extends C, ? extends V> aVar : uVar.cellSet()) {
            put(aVar.getRowKey(), aVar.getColumnKey(), aVar.getValue());
        }
    }

    @Override // com.google.common.collect.u
    public V remove(Object obj, Object obj2) {
        Map map = (Map) Maps.x(rowMap(), obj);
        if (map == null) {
            return null;
        }
        return (V) Maps.y(map, obj2);
    }

    @Override // com.google.common.collect.u
    public Set<R> rowKeySet() {
        return rowMap().keySet();
    }

    public String toString() {
        return rowMap().toString();
    }

    @Override // com.google.common.collect.u
    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<V> valuesIterator() {
        return new a(cellSet().iterator());
    }
}
