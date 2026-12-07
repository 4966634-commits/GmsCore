package com.google.common.collect;

import com.google.common.collect.AbstractMapBasedMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimaps;
import com.google.common.collect.Multisets;
import com.google.common.collect.Sets;
import com.google.common.collect.m;
import com.oplus.aiunit.vision.awa;
import com.oplus.aiunit.vision.cf3;
import com.oplus.aiunit.vision.f98;
import com.oplus.aiunit.vision.h58;
import com.oplus.aiunit.vision.hxl;
import com.oplus.aiunit.vision.itn;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.mlc;
import com.oplus.aiunit.vision.ttj;
import com.oplus.aiunit.vision.v5i;
import com.oplus.aiunit.vision.y2d;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes4.dex */
public final class Multimaps {

    public static class CustomListMultimap<K, V> extends AbstractListMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient hxl<? extends List<V>> factory;

        public CustomListMultimap(Map<K, Collection<V>> map, hxl<? extends List<V>> hxlVar) {
            super(map);
            this.factory = (hxl) jse.s(hxlVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.factory = (hxl) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            setMap((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.a
        public Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.a
        public Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractListMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public List<V> createCollection() {
            return this.factory.get();
        }
    }

    public static class CustomMultimap<K, V> extends AbstractMapBasedMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient hxl<? extends Collection<V>> factory;

        public CustomMultimap(Map<K, Collection<V>> map, hxl<? extends Collection<V>> hxlVar) {
            super(map);
            this.factory = (hxl) jse.s(hxlVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.factory = (hxl) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            setMap((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.a
        public Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        public Collection<V> createCollection() {
            return this.factory.get();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.a
        public Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
            return collection instanceof NavigableSet ? Sets.n((NavigableSet) collection) : collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : collection instanceof Set ? Collections.unmodifiableSet((Set) collection) : collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap
        public Collection<V> wrapCollection(K k, Collection<V> collection) {
            return collection instanceof List ? wrapList(k, (List) collection, null) : collection instanceof NavigableSet ? new AbstractMapBasedMultimap.m(k, (NavigableSet) collection, null) : collection instanceof SortedSet ? new AbstractMapBasedMultimap.o(k, (SortedSet) collection, null) : collection instanceof Set ? new AbstractMapBasedMultimap.n(k, (Set) collection) : new AbstractMapBasedMultimap.k(k, collection, null);
        }
    }

    public static class CustomSetMultimap<K, V> extends AbstractSetMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient hxl<? extends Set<V>> factory;

        public CustomSetMultimap(Map<K, Collection<V>> map, hxl<? extends Set<V>> hxlVar) {
            super(map);
            this.factory = (hxl) jse.s(hxlVar);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            this.factory = (hxl) object;
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            setMap((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.a
        public Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.a
        public Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
            return collection instanceof NavigableSet ? Sets.n((NavigableSet) collection) : collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : Collections.unmodifiableSet((Set) collection);
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public Collection<V> wrapCollection(K k, Collection<V> collection) {
            return collection instanceof NavigableSet ? new AbstractMapBasedMultimap.m(k, (NavigableSet) collection, null) : collection instanceof SortedSet ? new AbstractMapBasedMultimap.o(k, (SortedSet) collection, null) : new AbstractMapBasedMultimap.n(k, (Set) collection);
        }

        @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public Set<V> createCollection() {
            return this.factory.get();
        }
    }

    public static class MapMultimap<K, V> extends com.google.common.collect.a<K, V> implements v5i<K, V>, Serializable {
        private static final long serialVersionUID = 7845222491160860175L;
        final Map<K, V> map;

        public class a extends Sets.d<V> {
            public final /* synthetic */ Object i;
            public final /* synthetic */ MapMultimap j;

            /* renamed from: com.google.common.collect.Multimaps$MapMultimap$a$a, reason: collision with other inner class name */
            public class C0213a implements Iterator<V> {
                public int i;

                public C0213a() {
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (this.i != 0) {
                        return false;
                    }
                    a aVar = a.this;
                    return aVar.j.map.containsKey(aVar.i);
                }

                @Override // java.util.Iterator
                public V next() {
                    if (!hasNext()) {
                        throw new NoSuchElementException();
                    }
                    this.i++;
                    a aVar = a.this;
                    return (V) y2d.a(aVar.j.map.get(aVar.i));
                }

                @Override // java.util.Iterator
                public void remove() {
                    cf3.e(this.i == 1);
                    this.i = -1;
                    a aVar = a.this;
                    aVar.j.map.remove(aVar.i);
                }
            }

            public a(MapMultimap mapMultimap, Object obj) {
                this.i = obj;
                this.j = mapMultimap;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<V> iterator() {
                return new C0213a();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return this.j.map.containsKey(this.i) ? 1 : 0;
            }
        }

        public MapMultimap(Map<K, V> map) {
            this.map = (Map) jse.s(map);
        }

        @Override // com.oplus.aiunit.vision.mlc
        public void clear() {
            this.map.clear();
        }

        @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
        public boolean containsEntry(Object obj, Object obj2) {
            return this.map.entrySet().contains(Maps.j(obj, obj2));
        }

        @Override // com.oplus.aiunit.vision.mlc
        public boolean containsKey(Object obj) {
            return this.map.containsKey(obj);
        }

        @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
        public boolean containsValue(Object obj) {
            return this.map.containsValue(obj);
        }

        @Override // com.google.common.collect.a
        public Map<K, Collection<V>> createAsMap() {
            return new a(this);
        }

        @Override // com.google.common.collect.a
        public Collection<Map.Entry<K, V>> createEntries() {
            throw new AssertionError("unreachable");
        }

        @Override // com.google.common.collect.a
        public Set<K> createKeySet() {
            return this.map.keySet();
        }

        @Override // com.google.common.collect.a
        public m<K> createKeys() {
            return new c(this);
        }

        @Override // com.google.common.collect.a
        public Collection<V> createValues() {
            return this.map.values();
        }

        @Override // com.google.common.collect.a
        public Iterator<Map.Entry<K, V>> entryIterator() {
            return this.map.entrySet().iterator();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public /* bridge */ /* synthetic */ Collection get(Object obj) {
            return get((MapMultimap<K, V>) obj);
        }

        @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
        public int hashCode() {
            return this.map.hashCode();
        }

        @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
        public boolean put(K k, V v) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
        public boolean putAll(K k, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
        public boolean remove(Object obj, Object obj2) {
            return this.map.entrySet().remove(Maps.j(obj, obj2));
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
            return replaceValues((MapMultimap<K, V>) obj, iterable);
        }

        @Override // com.oplus.aiunit.vision.mlc
        public int size() {
            return this.map.size();
        }

        @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
        public Set<Map.Entry<K, V>> entries() {
            return this.map.entrySet();
        }

        @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public Set<V> get(K k) {
            return new a(this, k);
        }

        @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
        public boolean putAll(mlc<? extends K, ? extends V> mlcVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public Set<V> removeAll(Object obj) {
            HashSet hashSet = new HashSet(2);
            if (!this.map.containsKey(obj)) {
                return hashSet;
            }
            hashSet.add(this.map.remove(obj));
            return hashSet;
        }

        @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public Set<V> replaceValues(K k, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }
    }

    public static class UnmodifiableListMultimap<K, V> extends UnmodifiableMultimap<K, V> implements awa<K, V> {
        private static final long serialVersionUID = 0;

        public UnmodifiableListMultimap(awa<K, V> awaVar) {
            super(awaVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public /* bridge */ /* synthetic */ Collection get(Object obj) {
            return get((UnmodifiableListMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
            return replaceValues((UnmodifiableListMultimap<K, V>) obj, iterable);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public List<V> get(K k) {
            return Collections.unmodifiableList(delegate().get((awa<K, V>) k));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public List<V> removeAll(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public List<V> replaceValues(K k, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.j58
        public awa<K, V> delegate() {
            return (awa) super.delegate();
        }
    }

    public static class UnmodifiableMultimap<K, V> extends h58<K, V> implements Serializable {
        private static final long serialVersionUID = 0;
        final mlc<K, V> delegate;
        transient Collection<Map.Entry<K, V>> entries;
        transient Set<K> keySet;
        transient m<K> keys;
        transient Map<K, Collection<V>> map;
        transient Collection<V> values;

        public UnmodifiableMultimap(mlc<K, V> mlcVar) {
            this.delegate = (mlc) jse.s(mlcVar);
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc
        public Map<K, Collection<V>> asMap() {
            Map<K, Collection<V>> map = this.map;
            if (map != null) {
                return map;
            }
            Map<K, Collection<V>> mapUnmodifiableMap = Collections.unmodifiableMap(Maps.D(this.delegate.asMap(), new f98() { // from class: com.google.common.collect.l
                @Override // com.oplus.aiunit.vision.f98
                public final Object apply(Object obj) {
                    return Multimaps.g((Collection) obj);
                }
            }));
            this.map = mapUnmodifiableMap;
            return mapUnmodifiableMap;
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc
        public Collection<Map.Entry<K, V>> entries() {
            Collection<Map.Entry<K, V>> collection = this.entries;
            if (collection != null) {
                return collection;
            }
            Collection<Map.Entry<K, V>> collectionF = Multimaps.f(this.delegate.entries());
            this.entries = collectionF;
            return collectionF;
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public Collection<V> get(K k) {
            return Multimaps.g(this.delegate.get(k));
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc
        public Set<K> keySet() {
            Set<K> set = this.keySet;
            if (set != null) {
                return set;
            }
            Set<K> setUnmodifiableSet = Collections.unmodifiableSet(this.delegate.keySet());
            this.keySet = setUnmodifiableSet;
            return setUnmodifiableSet;
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc
        public m<K> keys() {
            m<K> mVar = this.keys;
            if (mVar != null) {
                return mVar;
            }
            m<K> mVarO = Multisets.o(this.delegate.keys());
            this.keys = mVarO;
            return mVarO;
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc
        public boolean put(K k, V v) {
            throw new UnsupportedOperationException();
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc
        public boolean putAll(K k, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc
        public boolean remove(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public Collection<V> removeAll(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public Collection<V> replaceValues(K k, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc
        public Collection<V> values() {
            Collection<V> collection = this.values;
            if (collection != null) {
                return collection;
            }
            Collection<V> collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.delegate.values());
            this.values = collectionUnmodifiableCollection;
            return collectionUnmodifiableCollection;
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.j58
        public mlc<K, V> delegate() {
            return this.delegate;
        }

        @Override // com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc
        public boolean putAll(mlc<? extends K, ? extends V> mlcVar) {
            throw new UnsupportedOperationException();
        }
    }

    public static class UnmodifiableSetMultimap<K, V> extends UnmodifiableMultimap<K, V> implements v5i<K, V> {
        private static final long serialVersionUID = 0;

        public UnmodifiableSetMultimap(v5i<K, V> v5iVar) {
            super(v5iVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public /* bridge */ /* synthetic */ Collection get(Object obj) {
            return get((UnmodifiableSetMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
            return replaceValues((UnmodifiableSetMultimap<K, V>) obj, iterable);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc
        public Set<Map.Entry<K, V>> entries() {
            return Maps.H(delegate().entries());
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public Set<V> get(K k) {
            return Collections.unmodifiableSet(delegate().get((v5i<K, V>) k));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public Set<V> removeAll(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public Set<V> replaceValues(K k, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.j58
        public v5i<K, V> delegate() {
            return (v5i) super.delegate();
        }
    }

    public static class UnmodifiableSortedSetMultimap<K, V> extends UnmodifiableSetMultimap<K, V> implements ttj<K, V> {
        private static final long serialVersionUID = 0;

        public UnmodifiableSortedSetMultimap(ttj<K, V> ttjVar) {
            super(ttjVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public /* bridge */ /* synthetic */ Collection get(Object obj) {
            return get((UnmodifiableSortedSetMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
            return replaceValues((UnmodifiableSortedSetMultimap<K, V>) obj, iterable);
        }

        @Override // com.oplus.aiunit.vision.ttj
        public Comparator<? super V> valueComparator() {
            return delegate().valueComparator();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public /* bridge */ /* synthetic */ Set get(Object obj) {
            return get((UnmodifiableSortedSetMultimap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public /* bridge */ /* synthetic */ Set replaceValues(Object obj, Iterable iterable) {
            return replaceValues((UnmodifiableSortedSetMultimap<K, V>) obj, iterable);
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public SortedSet<V> get(K k) {
            return Collections.unmodifiableSortedSet(delegate().get((ttj<K, V>) k));
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public SortedSet<V> removeAll(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
        public SortedSet<V> replaceValues(K k, Iterable<? extends V> iterable) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.Multimaps.UnmodifiableSetMultimap, com.google.common.collect.Multimaps.UnmodifiableMultimap, com.oplus.aiunit.vision.h58, com.oplus.aiunit.vision.j58
        public ttj<K, V> delegate() {
            return (ttj) super.delegate();
        }
    }

    public static final class a<K, V> extends Maps.u<K, Collection<V>> {
        public final mlc<K, V> l;

        /* renamed from: com.google.common.collect.Multimaps$a$a, reason: collision with other inner class name */
        public class C0214a extends Maps.j<K, Collection<V>> {
            public C0214a() {
            }

            @Override // com.google.common.collect.Maps.j
            public Map<K, Collection<V>> a() {
                return a.this;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, Collection<V>>> iterator() {
                return Maps.d(a.this.l.keySet(), new f98() { // from class: com.oplus.aiunit.vision.nlc
                    @Override // com.oplus.aiunit.vision.f98
                    public final Object apply(Object obj) {
                        return Multimaps.a.this.l.get(obj);
                    }
                });
            }

            @Override // com.google.common.collect.Maps.j, java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object obj) {
                if (!contains(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Objects.requireNonNull(entry);
                a.this.g(entry.getKey());
                return true;
            }
        }

        public a(mlc<K, V> mlcVar) {
            this.l = (mlc) jse.s(mlcVar);
        }

        @Override // com.google.common.collect.Maps.u
        public Set<Map.Entry<K, Collection<V>>> a() {
            return new C0214a();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.l.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.l.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Collection<V> get(Object obj) {
            if (containsKey(obj)) {
                return this.l.get(obj);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public Collection<V> remove(Object obj) {
            if (containsKey(obj)) {
                return this.l.removeAll(obj);
            }
            return null;
        }

        public void g(Object obj) {
            this.l.keySet().remove(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.l.isEmpty();
        }

        @Override // com.google.common.collect.Maps.u, java.util.AbstractMap, java.util.Map
        /* renamed from: keySet */
        public Set<K> h() {
            return this.l.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.l.keySet().size();
        }
    }

    public static abstract class b<K, V> extends AbstractCollection<Map.Entry<K, V>> {
        public abstract mlc<K, V> a();

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            a().clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return a().containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return a().remove(entry.getKey(), entry.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            return a().size();
        }
    }

    public static class c<K, V> extends com.google.common.collect.b<K> {
        public final mlc<K, V> i;

        public class a extends itn<Map.Entry<K, Collection<V>>, m.a<K>> {

            /* renamed from: com.google.common.collect.Multimaps$c$a$a, reason: collision with other inner class name */
            public class C0215a extends Multisets.b<K> {
                public final /* synthetic */ Map.Entry i;
                public final /* synthetic */ a j;

                public C0215a(a aVar, Map.Entry entry) {
                    this.i = entry;
                    this.j = aVar;
                }

                @Override // com.google.common.collect.m.a
                public int getCount() {
                    return ((Collection) this.i.getValue()).size();
                }

                @Override // com.google.common.collect.m.a
                public K getElement() {
                    return (K) this.i.getKey();
                }
            }

            public a(Iterator it) {
                super(it);
            }

            @Override // com.oplus.aiunit.vision.itn
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public m.a<K> a(Map.Entry<K, Collection<V>> entry) {
                return new C0215a(this, entry);
            }
        }

        public c(mlc<K, V> mlcVar) {
            this.i = mlcVar;
        }

        @Override // com.google.common.collect.b, java.util.AbstractCollection, java.util.Collection
        public void clear() {
            this.i.clear();
        }

        @Override // com.google.common.collect.b, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.m
        public boolean contains(Object obj) {
            return this.i.containsKey(obj);
        }

        @Override // com.google.common.collect.m
        public int count(Object obj) {
            Collection collection = (Collection) Maps.x(this.i.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            return collection.size();
        }

        @Override // com.google.common.collect.b
        public int distinctElements() {
            return this.i.asMap().size();
        }

        @Override // com.google.common.collect.b
        public Iterator<K> elementIterator() {
            throw new AssertionError("should never be called");
        }

        @Override // com.google.common.collect.b, com.google.common.collect.m
        public Set<K> elementSet() {
            return this.i.keySet();
        }

        @Override // com.google.common.collect.b
        public Iterator<m.a<K>> entryIterator() {
            return new a(this.i.asMap().entrySet().iterator());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.m
        public Iterator<K> iterator() {
            return Maps.m(this.i.entries().iterator());
        }

        @Override // com.google.common.collect.b, com.google.common.collect.m
        public int remove(Object obj, int i) {
            cf3.b(i, "occurrences");
            if (i == 0) {
                return count(obj);
            }
            Collection collection = (Collection) Maps.x(this.i.asMap(), obj);
            if (collection == null) {
                return 0;
            }
            int size = collection.size();
            if (i >= size) {
                collection.clear();
                return size;
            }
            Iterator it = collection.iterator();
            for (int i2 = 0; i2 < i; i2++) {
                it.next();
                it.remove();
            }
            return size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.m
        public int size() {
            return this.i.size();
        }
    }

    public static boolean c(mlc<?, ?> mlcVar, Object obj) {
        if (obj == mlcVar) {
            return true;
        }
        if (obj instanceof mlc) {
            return mlcVar.asMap().equals(((mlc) obj).asMap());
        }
        return false;
    }

    public static <K, V> awa<K, V> d(Map<K, Collection<V>> map, hxl<? extends List<V>> hxlVar) {
        return new CustomListMultimap(map, hxlVar);
    }

    public static <K, V> v5i<K, V> e(Map<K, Collection<V>> map, hxl<? extends Set<V>> hxlVar) {
        return new CustomSetMultimap(map, hxlVar);
    }

    public static <K, V> Collection<Map.Entry<K, V>> f(Collection<Map.Entry<K, V>> collection) {
        return collection instanceof Set ? Maps.H((Set) collection) : new Maps.r(Collections.unmodifiableCollection(collection));
    }

    public static <V> Collection<V> g(Collection<V> collection) {
        return collection instanceof SortedSet ? Collections.unmodifiableSortedSet((SortedSet) collection) : collection instanceof Set ? Collections.unmodifiableSet((Set) collection) : collection instanceof List ? Collections.unmodifiableList((List) collection) : Collections.unmodifiableCollection(collection);
    }

    public static class CustomSortedSetMultimap<K, V> extends AbstractSortedSetMultimap<K, V> {
        private static final long serialVersionUID = 0;
        transient hxl<? extends SortedSet<V>> factory;
        transient Comparator<? super V> valueComparator;

        public CustomSortedSetMultimap(Map<K, Collection<V>> map, hxl<? extends SortedSet<V>> hxlVar) {
            super(map);
            this.factory = (hxl) jse.s(hxlVar);
            this.valueComparator = hxlVar.get().comparator();
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            hxl<? extends SortedSet<V>> hxlVar = (hxl) object;
            this.factory = hxlVar;
            this.valueComparator = hxlVar.get().comparator();
            Object object2 = objectInputStream.readObject();
            Objects.requireNonNull(object2);
            setMap((Map) object2);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(this.factory);
            objectOutputStream.writeObject(backingMap());
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.a
        public Map<K, Collection<V>> createAsMap() {
            return createMaybeNavigableAsMap();
        }

        @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.a
        public Set<K> createKeySet() {
            return createMaybeNavigableKeySet();
        }

        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.oplus.aiunit.vision.ttj
        public Comparator<? super V> valueComparator() {
            return this.valueComparator;
        }

        @Override // com.google.common.collect.AbstractSortedSetMultimap, com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
        public SortedSet<V> createCollection() {
            return this.factory.get();
        }
    }
}
