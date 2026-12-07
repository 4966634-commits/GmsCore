package com.google.common.collect;

import com.oplus.aiunit.vision.f58;
import com.oplus.aiunit.vision.g58;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.l58;
import com.oplus.aiunit.vision.nk1;
import com.oplus.aiunit.vision.y2d;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes4.dex */
abstract class AbstractBiMap<K, V> extends f58<K, V> implements nk1<K, V>, Serializable {
    private static final long serialVersionUID = 0;
    private transient Map<K, V> delegate;
    private transient Set<Map.Entry<K, V>> entrySet;
    transient AbstractBiMap<V, K> inverse;
    private transient Set<K> keySet;
    private transient Set<V> valueSet;

    public static class Inverse<K, V> extends AbstractBiMap<K, V> {
        private static final long serialVersionUID = 0;

        public Inverse(Map<K, V> map, AbstractBiMap<V, K> abstractBiMap) {
            super(map, abstractBiMap, null);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            setInverse((AbstractBiMap) object);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(inverse());
        }

        @Override // com.google.common.collect.AbstractBiMap
        public K checkKey(K k) {
            return this.inverse.checkValue(k);
        }

        @Override // com.google.common.collect.AbstractBiMap
        public V checkValue(V v) {
            return this.inverse.checkKey(v);
        }

        @Override // com.google.common.collect.AbstractBiMap, com.oplus.aiunit.vision.f58, com.oplus.aiunit.vision.j58
        public /* bridge */ /* synthetic */ Object delegate() {
            return super.delegate();
        }

        public Object readResolve() {
            return inverse().inverse();
        }

        @Override // com.google.common.collect.AbstractBiMap, com.oplus.aiunit.vision.f58, java.util.Map, com.oplus.aiunit.vision.nk1
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    public class a implements Iterator<Map.Entry<K, V>> {
        public Map.Entry<K, V> i;
        public final /* synthetic */ Iterator j;
        public final /* synthetic */ AbstractBiMap k;

        public a(AbstractBiMap abstractBiMap, Iterator it) {
            this.j = it;
            this.k = abstractBiMap;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            Map.Entry<K, V> entry = (Map.Entry) this.j.next();
            this.i = entry;
            return new b(entry);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.j.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            Map.Entry<K, V> entry = this.i;
            if (entry == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            V value = entry.getValue();
            this.j.remove();
            this.k.removeFromInverseMap(value);
            this.i = null;
        }
    }

    public class b extends g58<K, V> {
        public final Map.Entry<K, V> i;

        public b(Map.Entry<K, V> entry) {
            this.i = entry;
        }

        @Override // com.oplus.aiunit.vision.j58
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> delegate() {
            return this.i;
        }

        @Override // com.oplus.aiunit.vision.g58, java.util.Map.Entry
        public V setValue(V v) {
            AbstractBiMap.this.checkValue(v);
            jse.z(AbstractBiMap.this.entrySet().contains(this), "entry no longer in map");
            if (jcd.a(v, getValue())) {
                return v;
            }
            jse.m(!AbstractBiMap.this.containsValue(v), "value already present: %s", v);
            V value = this.i.setValue(v);
            jse.z(jcd.a(v, AbstractBiMap.this.get(getKey())), "entry no longer in map");
            AbstractBiMap.this.updateInverseMap(getKey(), true, value, v);
            return value;
        }
    }

    public class c extends l58<Map.Entry<K, V>> {
        public final Set<Map.Entry<K, V>> i;

        public c() {
            this.i = AbstractBiMap.this.delegate.entrySet();
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public void clear() {
            AbstractBiMap.this.clear();
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return Maps.f(delegate(), obj);
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return standardContainsAll(collection);
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return AbstractBiMap.this.entrySetIterator();
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!this.i.contains(obj) || !(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            ((AbstractBiMap) AbstractBiMap.this.inverse).delegate.remove(entry.getValue());
            this.i.remove(entry);
            return true;
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return standardRemoveAll(collection);
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return standardRetainAll(collection);
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) standardToArray(tArr);
        }

        public /* synthetic */ c(AbstractBiMap abstractBiMap, a aVar) {
            this();
        }

        @Override // com.oplus.aiunit.vision.l58, com.oplus.aiunit.vision.w48, com.oplus.aiunit.vision.j58
        public Set<Map.Entry<K, V>> delegate() {
            return this.i;
        }
    }

    public class d extends l58<K> {
        public d() {
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public void clear() {
            AbstractBiMap.this.clear();
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return Maps.m(AbstractBiMap.this.entrySet().iterator());
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            AbstractBiMap.this.removeFromBothMaps(obj);
            return true;
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public boolean removeAll(Collection<?> collection) {
            return standardRemoveAll(collection);
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public boolean retainAll(Collection<?> collection) {
            return standardRetainAll(collection);
        }

        public /* synthetic */ d(AbstractBiMap abstractBiMap, a aVar) {
            this();
        }

        @Override // com.oplus.aiunit.vision.l58, com.oplus.aiunit.vision.w48, com.oplus.aiunit.vision.j58
        public Set<K> delegate() {
            return AbstractBiMap.this.delegate.keySet();
        }
    }

    public class e extends l58<V> {
        public final Set<V> i;

        public e() {
            this.i = AbstractBiMap.this.inverse.keySet();
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return Maps.L(AbstractBiMap.this.entrySet().iterator());
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.oplus.aiunit.vision.j58
        public String toString() {
            return standardToString();
        }

        @Override // com.oplus.aiunit.vision.w48, java.util.Collection, java.util.Set
        public <T> T[] toArray(T[] tArr) {
            return (T[]) standardToArray(tArr);
        }

        public /* synthetic */ e(AbstractBiMap abstractBiMap, a aVar) {
            this();
        }

        @Override // com.oplus.aiunit.vision.l58, com.oplus.aiunit.vision.w48, com.oplus.aiunit.vision.j58
        public Set<V> delegate() {
            return this.i;
        }
    }

    public /* synthetic */ AbstractBiMap(Map map, AbstractBiMap abstractBiMap, a aVar) {
        this(map, abstractBiMap);
    }

    private V putInBothMaps(K k, V v, boolean z) {
        checkKey(k);
        checkValue(v);
        boolean zContainsKey = containsKey(k);
        if (zContainsKey && jcd.a(v, get(k))) {
            return v;
        }
        if (z) {
            inverse().remove(v);
        } else {
            jse.m(!containsValue(v), "value already present: %s", v);
        }
        V vPut = this.delegate.put(k, v);
        updateInverseMap(k, zContainsKey, vPut, v);
        return vPut;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V removeFromBothMaps(Object obj) {
        V v = (V) y2d.a(this.delegate.remove(obj));
        removeFromInverseMap(v);
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFromInverseMap(V v) {
        this.inverse.delegate.remove(v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateInverseMap(K k, boolean z, V v, V v2) {
        if (z) {
            removeFromInverseMap(y2d.a(v));
        }
        this.inverse.delegate.put(v2, k);
    }

    public K checkKey(K k) {
        return k;
    }

    public V checkValue(V v) {
        return v;
    }

    @Override // com.oplus.aiunit.vision.f58, java.util.Map
    public void clear() {
        this.delegate.clear();
        this.inverse.delegate.clear();
    }

    @Override // com.oplus.aiunit.vision.f58, java.util.Map
    public boolean containsValue(Object obj) {
        return this.inverse.containsKey(obj);
    }

    @Override // com.oplus.aiunit.vision.f58, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        c cVar = new c(this, null);
        this.entrySet = cVar;
        return cVar;
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        return new a(this, this.delegate.entrySet().iterator());
    }

    @Override // com.oplus.aiunit.vision.nk1
    public V forcePut(K k, V v) {
        return putInBothMaps(k, v, true);
    }

    @Override // com.oplus.aiunit.vision.nk1
    public nk1<V, K> inverse() {
        return this.inverse;
    }

    @Override // com.oplus.aiunit.vision.f58, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        d dVar = new d(this, null);
        this.keySet = dVar;
        return dVar;
    }

    public AbstractBiMap<V, K> makeInverse(Map<V, K> map) {
        return new Inverse(map, this);
    }

    @Override // com.oplus.aiunit.vision.f58, java.util.Map
    public V put(K k, V v) {
        return putInBothMaps(k, v, false);
    }

    @Override // com.oplus.aiunit.vision.f58, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.oplus.aiunit.vision.f58, java.util.Map
    public V remove(Object obj) {
        if (containsKey(obj)) {
            return removeFromBothMaps(obj);
        }
        return null;
    }

    public void setDelegates(Map<K, V> map, Map<V, K> map2) {
        jse.y(this.delegate == null);
        jse.y(this.inverse == null);
        jse.d(map.isEmpty());
        jse.d(map2.isEmpty());
        jse.d(map != map2);
        this.delegate = map;
        this.inverse = makeInverse(map2);
    }

    public void setInverse(AbstractBiMap<V, K> abstractBiMap) {
        this.inverse = abstractBiMap;
    }

    public AbstractBiMap(Map<K, V> map, Map<V, K> map2) {
        setDelegates(map, map2);
    }

    @Override // com.oplus.aiunit.vision.f58, com.oplus.aiunit.vision.j58
    public Map<K, V> delegate() {
        return this.delegate;
    }

    @Override // com.oplus.aiunit.vision.f58, java.util.Map, com.oplus.aiunit.vision.nk1
    public Set<V> values() {
        Set<V> set = this.valueSet;
        if (set != null) {
            return set;
        }
        e eVar = new e(this, null);
        this.valueSet = eVar;
        return eVar;
    }

    private AbstractBiMap(Map<K, V> map, AbstractBiMap<V, K> abstractBiMap) {
        this.delegate = map;
        this.inverse = abstractBiMap;
    }
}
