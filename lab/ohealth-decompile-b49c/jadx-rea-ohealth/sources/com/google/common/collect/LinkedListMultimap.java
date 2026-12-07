package com.google.common.collect;

import com.google.common.collect.Multimaps;
import com.google.common.collect.Sets;
import com.oplus.aiunit.vision.awa;
import com.oplus.aiunit.vision.h8;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.jtn;
import com.oplus.aiunit.vision.mlc;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes4.dex */
public class LinkedListMultimap<K, V> extends com.google.common.collect.a<K, V> implements awa<K, V>, Serializable {
    private static final long serialVersionUID = 0;
    private transient g<K, V> head;
    private transient Map<K, f<K, V>> keyToKeyList;
    private transient int modCount;
    private transient int size;
    private transient g<K, V> tail;

    public class a extends AbstractSequentialList<V> {
        public final /* synthetic */ Object i;
        public final /* synthetic */ LinkedListMultimap j;

        public a(LinkedListMultimap linkedListMultimap, Object obj) {
            this.i = obj;
            this.j = linkedListMultimap;
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int i) {
            return new i(this.i, i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            f fVar = (f) this.j.keyToKeyList.get(this.i);
            if (fVar == null) {
                return 0;
            }
            return fVar.c;
        }
    }

    public class b extends AbstractSequentialList<Map.Entry<K, V>> {
        public b() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<Map.Entry<K, V>> listIterator(int i) {
            return new h(i);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.this.size;
        }
    }

    public class c extends Sets.d<K> {
        public c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedListMultimap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new e(LinkedListMultimap.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return !LinkedListMultimap.this.removeAll(obj).isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedListMultimap.this.keyToKeyList.size();
        }
    }

    public class d extends AbstractSequentialList<V> {

        public class a extends jtn<Map.Entry<K, V>, V> {
            public final /* synthetic */ h j;
            public final /* synthetic */ d k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(d dVar, ListIterator listIterator, h hVar) {
                super(listIterator);
                this.j = hVar;
                this.k = dVar;
            }

            @Override // com.oplus.aiunit.vision.itn
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public V a(Map.Entry<K, V> entry) {
                return entry.getValue();
            }

            @Override // com.oplus.aiunit.vision.jtn, java.util.ListIterator
            public void set(V v) {
                this.j.f(v);
            }
        }

        public d() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<V> listIterator(int i) {
            h hVar = new h(i);
            return new a(this, hVar, hVar);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.this.size;
        }
    }

    public static class f<K, V> {
        public g<K, V> a;
        public g<K, V> b;
        public int c;

        public f(g<K, V> gVar) {
            this.a = gVar;
            this.b = gVar;
            gVar.n = null;
            gVar.m = null;
            this.c = 1;
        }
    }

    public static final class g<K, V> extends h8<K, V> {
        public final K i;
        public V j;
        public g<K, V> k;
        public g<K, V> l;
        public g<K, V> m;
        public g<K, V> n;

        public g(K k, V v) {
            this.i = k;
            this.j = v;
        }

        @Override // com.oplus.aiunit.vision.h8, java.util.Map.Entry
        public K getKey() {
            return this.i;
        }

        @Override // com.oplus.aiunit.vision.h8, java.util.Map.Entry
        public V getValue() {
            return this.j;
        }

        @Override // com.oplus.aiunit.vision.h8, java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.j;
            this.j = v;
            return v2;
        }
    }

    public class h implements ListIterator<Map.Entry<K, V>> {
        public int i;
        public g<K, V> j;
        public g<K, V> k;
        public g<K, V> l;
        public int m;

        public h(int i) {
            this.m = LinkedListMultimap.this.modCount;
            int size = LinkedListMultimap.this.size();
            jse.v(i, size);
            if (i < size / 2) {
                this.j = LinkedListMultimap.this.head;
                while (true) {
                    int i2 = i - 1;
                    if (i <= 0) {
                        break;
                    }
                    next();
                    i = i2;
                }
            } else {
                this.l = LinkedListMultimap.this.tail;
                this.i = size;
                while (true) {
                    int i3 = i + 1;
                    if (i >= size) {
                        break;
                    }
                    previous();
                    i = i3;
                }
            }
            this.k = null;
        }

        @Override // java.util.ListIterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        public final void b() {
            if (LinkedListMultimap.this.modCount != this.m) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public g<K, V> next() {
            b();
            g<K, V> gVar = this.j;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.k = gVar;
            this.l = gVar;
            this.j = gVar.k;
            this.i++;
            return gVar;
        }

        @Override // java.util.ListIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public g<K, V> previous() {
            b();
            g<K, V> gVar = this.l;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.k = gVar;
            this.j = gVar;
            this.l = gVar.l;
            this.i--;
            return gVar;
        }

        @Override // java.util.ListIterator
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(Map.Entry<K, V> entry) {
            throw new UnsupportedOperationException();
        }

        public void f(V v) {
            jse.y(this.k != null);
            this.k.j = v;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            b();
            return this.j != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            b();
            return this.l != null;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.i;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.i - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            b();
            jse.z(this.k != null, "no calls to next() since the last call to remove()");
            g<K, V> gVar = this.k;
            if (gVar != this.j) {
                this.l = gVar.l;
                this.i--;
            } else {
                this.j = gVar.k;
            }
            LinkedListMultimap.this.removeNode(gVar);
            this.k = null;
            this.m = LinkedListMultimap.this.modCount;
        }
    }

    public LinkedListMultimap() {
        this(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public g<K, V> addNode(K k, V v, g<K, V> gVar) {
        g<K, V> gVar2 = new g<>(k, v);
        if (this.head == null) {
            this.tail = gVar2;
            this.head = gVar2;
            this.keyToKeyList.put(k, new f<>(gVar2));
            this.modCount++;
        } else if (gVar == null) {
            g<K, V> gVar3 = this.tail;
            Objects.requireNonNull(gVar3);
            gVar3.k = gVar2;
            gVar2.l = this.tail;
            this.tail = gVar2;
            f<K, V> fVar = this.keyToKeyList.get(k);
            if (fVar == null) {
                this.keyToKeyList.put(k, new f<>(gVar2));
                this.modCount++;
            } else {
                fVar.c++;
                g<K, V> gVar4 = fVar.b;
                gVar4.m = gVar2;
                gVar2.n = gVar4;
                fVar.b = gVar2;
            }
        } else {
            f<K, V> fVar2 = this.keyToKeyList.get(k);
            Objects.requireNonNull(fVar2);
            fVar2.c++;
            gVar2.l = gVar.l;
            gVar2.n = gVar.n;
            gVar2.k = gVar;
            gVar2.m = gVar;
            g<K, V> gVar5 = gVar.n;
            if (gVar5 == null) {
                fVar2.a = gVar2;
            } else {
                gVar5.m = gVar2;
            }
            g<K, V> gVar6 = gVar.l;
            if (gVar6 == null) {
                this.head = gVar2;
            } else {
                gVar6.k = gVar2;
            }
            gVar.l = gVar2;
            gVar.n = gVar2;
        }
        this.size++;
        return gVar2;
    }

    public static <K, V> LinkedListMultimap<K, V> create() {
        return new LinkedListMultimap<>();
    }

    private List<V> getCopy(K k) {
        return Collections.unmodifiableList(Lists.l(new i(k)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.keyToKeyList = CompactLinkedHashMap.create();
        int i2 = objectInputStream.readInt();
        for (int i3 = 0; i3 < i2; i3++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAllNodes(K k) {
        Iterators.d(new i(k));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeNode(g<K, V> gVar) {
        g<K, V> gVar2 = gVar.l;
        if (gVar2 != null) {
            gVar2.k = gVar.k;
        } else {
            this.head = gVar.k;
        }
        g<K, V> gVar3 = gVar.k;
        if (gVar3 != null) {
            gVar3.l = gVar2;
        } else {
            this.tail = gVar2;
        }
        if (gVar.n == null && gVar.m == null) {
            f<K, V> fVarRemove = this.keyToKeyList.remove(gVar.i);
            Objects.requireNonNull(fVarRemove);
            fVarRemove.c = 0;
            this.modCount++;
        } else {
            f<K, V> fVar = this.keyToKeyList.get(gVar.i);
            Objects.requireNonNull(fVar);
            fVar.c--;
            g<K, V> gVar4 = gVar.n;
            if (gVar4 == null) {
                g<K, V> gVar5 = gVar.m;
                Objects.requireNonNull(gVar5);
                fVar.a = gVar5;
            } else {
                gVar4.m = gVar.m;
            }
            g<K, V> gVar6 = gVar.m;
            if (gVar6 == null) {
                g<K, V> gVar7 = gVar.n;
                Objects.requireNonNull(gVar7);
                fVar.b = gVar7;
            } else {
                gVar6.n = gVar.n;
            }
        }
        this.size--;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.oplus.aiunit.vision.mlc
    public void clear() {
        this.head = null;
        this.tail = null;
        this.keyToKeyList.clear();
        this.size = 0;
        this.modCount++;
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public /* bridge */ /* synthetic */ boolean containsEntry(Object obj, Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.oplus.aiunit.vision.mlc
    public boolean containsKey(Object obj) {
        return this.keyToKeyList.containsKey(obj);
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public boolean containsValue(Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.a
    public Map<K, Collection<V>> createAsMap() {
        return new Multimaps.a(this);
    }

    @Override // com.google.common.collect.a
    public Set<K> createKeySet() {
        return new c();
    }

    @Override // com.google.common.collect.a
    public m<K> createKeys() {
        return new Multimaps.c(this);
    }

    @Override // com.google.common.collect.a
    public Iterator<Map.Entry<K, V>> entryIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    public /* bridge */ /* synthetic */ Collection get(Object obj) {
        return get((LinkedListMultimap<K, V>) obj);
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public boolean isEmpty() {
        return this.head == null;
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public /* bridge */ /* synthetic */ m keys() {
        return super.keys();
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public boolean put(K k, V v) {
        addNode(k, v, null);
        return true;
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public /* bridge */ /* synthetic */ boolean putAll(mlc mlcVar) {
        return super.putAll(mlcVar);
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public /* bridge */ /* synthetic */ boolean remove(Object obj, Object obj2) {
        return super.remove(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues((LinkedListMultimap<K, V>) obj, iterable);
    }

    @Override // com.oplus.aiunit.vision.mlc
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.a
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private LinkedListMultimap(int i2) {
        this.keyToKeyList = o.d(i2);
    }

    public static <K, V> LinkedListMultimap<K, V> create(int i2) {
        return new LinkedListMultimap<>(i2);
    }

    @Override // com.google.common.collect.a
    public List<Map.Entry<K, V>> createEntries() {
        return new b();
    }

    @Override // com.google.common.collect.a
    public List<V> createValues() {
        return new d();
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    public List<V> get(K k) {
        return new a(this, k);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public /* bridge */ /* synthetic */ boolean putAll(Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    public List<V> removeAll(Object obj) {
        List<V> copy = getCopy(obj);
        removeAllNodes(obj);
        return copy;
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc, com.oplus.aiunit.vision.awa
    public List<V> replaceValues(K k, Iterable<? extends V> iterable) {
        List<V> copy = getCopy(k);
        i iVar = new i(k);
        Iterator<? extends V> it = iterable.iterator();
        while (iVar.hasNext() && it.hasNext()) {
            iVar.next();
            iVar.set(it.next());
        }
        while (iVar.hasNext()) {
            iVar.next();
            iVar.remove();
        }
        while (it.hasNext()) {
            iVar.add(it.next());
        }
        return copy;
    }

    @Override // com.google.common.collect.a, com.oplus.aiunit.vision.mlc
    public List<V> values() {
        return (List) super.values();
    }

    public static <K, V> LinkedListMultimap<K, V> create(mlc<? extends K, ? extends V> mlcVar) {
        return new LinkedListMultimap<>(mlcVar);
    }

    public class e implements Iterator<K> {
        public final Set<K> i;
        public g<K, V> j;
        public g<K, V> k;
        public int l;

        public e() {
            this.i = Sets.h(LinkedListMultimap.this.keySet().size());
            this.j = LinkedListMultimap.this.head;
            this.l = LinkedListMultimap.this.modCount;
        }

        public final void a() {
            if (LinkedListMultimap.this.modCount != this.l) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            a();
            return this.j != null;
        }

        @Override // java.util.Iterator
        public K next() {
            g<K, V> gVar;
            a();
            g<K, V> gVar2 = this.j;
            if (gVar2 == null) {
                throw new NoSuchElementException();
            }
            this.k = gVar2;
            this.i.add(gVar2.i);
            do {
                gVar = this.j.k;
                this.j = gVar;
                if (gVar == null) {
                    break;
                }
            } while (!this.i.add(gVar.i));
            return this.k.i;
        }

        @Override // java.util.Iterator
        public void remove() {
            a();
            jse.z(this.k != null, "no calls to next() since the last call to remove()");
            LinkedListMultimap.this.removeAllNodes(this.k.i);
            this.k = null;
            this.l = LinkedListMultimap.this.modCount;
        }

        public /* synthetic */ e(LinkedListMultimap linkedListMultimap, a aVar) {
            this();
        }
    }

    public class i implements ListIterator<V> {
        public final K i;
        public int j;
        public g<K, V> k;
        public g<K, V> l;
        public g<K, V> m;

        public i(K k) {
            this.i = k;
            f fVar = (f) LinkedListMultimap.this.keyToKeyList.get(k);
            this.k = fVar == null ? null : fVar.a;
        }

        @Override // java.util.ListIterator
        public void add(V v) {
            this.m = LinkedListMultimap.this.addNode(this.i, v, this.k);
            this.j++;
            this.l = null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.k != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.m != null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public V next() {
            g<K, V> gVar = this.k;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.l = gVar;
            this.m = gVar;
            this.k = gVar.m;
            this.j++;
            return gVar.j;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.j;
        }

        @Override // java.util.ListIterator
        public V previous() {
            g<K, V> gVar = this.m;
            if (gVar == null) {
                throw new NoSuchElementException();
            }
            this.l = gVar;
            this.k = gVar;
            this.m = gVar.n;
            this.j--;
            return gVar.j;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.j - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            jse.z(this.l != null, "no calls to next() since the last call to remove()");
            g<K, V> gVar = this.l;
            if (gVar != this.k) {
                this.m = gVar.n;
                this.j--;
            } else {
                this.k = gVar.m;
            }
            LinkedListMultimap.this.removeNode(gVar);
            this.l = null;
        }

        @Override // java.util.ListIterator
        public void set(V v) {
            jse.y(this.l != null);
            this.l.j = v;
        }

        public i(K k, int i) {
            f fVar = (f) LinkedListMultimap.this.keyToKeyList.get(k);
            int i2 = fVar == null ? 0 : fVar.c;
            jse.v(i, i2);
            if (i >= i2 / 2) {
                this.m = fVar == null ? null : fVar.b;
                this.j = i2;
                while (true) {
                    int i3 = i + 1;
                    if (i >= i2) {
                        break;
                    }
                    previous();
                    i = i3;
                }
            } else {
                this.k = fVar == null ? null : fVar.a;
                while (true) {
                    int i4 = i - 1;
                    if (i <= 0) {
                        break;
                    }
                    next();
                    i = i4;
                }
            }
            this.i = k;
            this.l = null;
        }
    }

    private LinkedListMultimap(mlc<? extends K, ? extends V> mlcVar) {
        this(mlcVar.keySet().size());
        putAll(mlcVar);
    }
}
