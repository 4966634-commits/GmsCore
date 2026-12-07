package com.google.common.collect;

import com.google.common.collect.Multimaps;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.mlc;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes4.dex */
public abstract class a<K, V> implements mlc<K, V> {
    private transient Map<K, Collection<V>> asMap;
    private transient Collection<Map.Entry<K, V>> entries;
    private transient Set<K> keySet;
    private transient m<K> keys;
    private transient Collection<V> values;

    /* renamed from: com.google.common.collect.a$a, reason: collision with other inner class name */
    public class C0221a extends Multimaps.b<K, V> {
        public C0221a() {
        }

        @Override // com.google.common.collect.Multimaps.b
        public mlc<K, V> a() {
            return a.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<Map.Entry<K, V>> iterator() {
            return a.this.entryIterator();
        }
    }

    public class b extends a<K, V>.C0221a implements Set<Map.Entry<K, V>> {
        public b() {
            super();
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

    public class c extends AbstractCollection<V> {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return a.this.containsValue(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator<V> iterator() {
            return a.this.valueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a.this.size();
        }
    }

    @Override // com.oplus.aiunit.vision.mlc
    public Map<K, Collection<V>> asMap() {
        Map<K, Collection<V>> map = this.asMap;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapCreateAsMap = createAsMap();
        this.asMap = mapCreateAsMap;
        return mapCreateAsMap;
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean containsEntry(Object obj, Object obj2) {
        Collection<V> collection = asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean containsValue(Object obj) {
        Iterator<Collection<V>> it = asMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map<K, Collection<V>> createAsMap();

    public abstract Collection<Map.Entry<K, V>> createEntries();

    public abstract Set<K> createKeySet();

    public abstract m<K> createKeys();

    public abstract Collection<V> createValues();

    @Override // com.oplus.aiunit.vision.mlc
    public Collection<Map.Entry<K, V>> entries() {
        Collection<Map.Entry<K, V>> collection = this.entries;
        if (collection != null) {
            return collection;
        }
        Collection<Map.Entry<K, V>> collectionCreateEntries = createEntries();
        this.entries = collectionCreateEntries;
        return collectionCreateEntries;
    }

    public abstract Iterator<Map.Entry<K, V>> entryIterator();

    @Override // com.oplus.aiunit.vision.mlc
    public boolean equals(Object obj) {
        return Multimaps.c(this, obj);
    }

    @Override // com.oplus.aiunit.vision.mlc
    public int hashCode() {
        return asMap().hashCode();
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // com.oplus.aiunit.vision.mlc
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<K> setCreateKeySet = createKeySet();
        this.keySet = setCreateKeySet;
        return setCreateKeySet;
    }

    @Override // com.oplus.aiunit.vision.mlc
    public m<K> keys() {
        m<K> mVar = this.keys;
        if (mVar != null) {
            return mVar;
        }
        m<K> mVarCreateKeys = createKeys();
        this.keys = mVarCreateKeys;
        return mVarCreateKeys;
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean put(K k, V v) {
        return get(k).add(v);
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean putAll(K k, Iterable<? extends V> iterable) {
        jse.s(iterable);
        if (iterable instanceof Collection) {
            Collection<? extends V> collection = (Collection) iterable;
            return !collection.isEmpty() && get(k).addAll(collection);
        }
        Iterator<? extends V> it = iterable.iterator();
        return it.hasNext() && Iterators.a(get(k), it);
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean remove(Object obj, Object obj2) {
        Collection<V> collection = asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    public Collection<V> replaceValues(K k, Iterable<? extends V> iterable) {
        jse.s(iterable);
        Collection<V> collectionRemoveAll = removeAll(k);
        putAll(k, iterable);
        return collectionRemoveAll;
    }

    public String toString() {
        return asMap().toString();
    }

    public Iterator<V> valueIterator() {
        return Maps.L(entries().iterator());
    }

    @Override // com.oplus.aiunit.vision.mlc
    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean putAll(mlc<? extends K, ? extends V> mlcVar) {
        boolean zPut = false;
        for (Map.Entry<? extends K, ? extends V> entry : mlcVar.entries()) {
            zPut |= put(entry.getKey(), entry.getValue());
        }
        return zPut;
    }
}
