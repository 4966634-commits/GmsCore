package com.oplus.aiunit.vision;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public class res<K extends Comparable<K>, V> extends AbstractMap<K, V> {
    public final int i;
    public List<pfs> j;
    public Map<K, V> k;
    public boolean l;
    public volatile tfs m;
    public Map<K, V> n;
    public volatile hfs o;

    public static <FieldDescriptorType extends x2s<FieldDescriptorType>> res<FieldDescriptorType, Object> b(int i) {
        return new nes(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(K k) {
        int i;
        int i2;
        int size = this.j.size();
        int i3 = size - 1;
        if (i3 < 0) {
            i = 0;
            while (i <= i3) {
                int i4 = (i + i3) / 2;
                int iCompareTo = k.compareTo((Comparable) this.j.get(i4).getKey());
                if (iCompareTo < 0) {
                    i3 = i4 - 1;
                } else {
                    if (iCompareTo <= 0) {
                        return i4;
                    }
                    i = i4 + 1;
                }
            }
            i2 = i + 1;
        } else {
            int iCompareTo2 = k.compareTo((Comparable) this.j.get(i3).getKey());
            if (iCompareTo2 > 0) {
                i2 = size + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i3;
                }
                i = 0;
                while (i <= i3) {
                }
                i2 = i + 1;
            }
        }
        return -i2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        q();
        if (!this.j.isEmpty()) {
            this.j.clear();
        }
        if (this.k.isEmpty()) {
            return;
        }
        this.k.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.k.containsKey(comparable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final V put(K k, V v) {
        q();
        int iA = a(k);
        if (iA >= 0) {
            return (V) this.j.get(iA).setValue(v);
        }
        q();
        if (this.j.isEmpty() && !(this.j instanceof ArrayList)) {
            this.j = new ArrayList(this.i);
        }
        int i = -(iA + 1);
        if (i >= this.i) {
            return p().put(k, v);
        }
        int size = this.j.size();
        int i2 = this.i;
        if (size == i2) {
            pfs pfsVarRemove = this.j.remove(i2 - 1);
            p().put((Comparable) pfsVarRemove.getKey(), pfsVarRemove.getValue());
        }
        this.j.add(i, new pfs(this, k, v));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.m == null) {
            this.m = new tfs(this);
        }
        return this.m;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof res)) {
            return super.equals(obj);
        }
        res resVar = (res) obj;
        int size = size();
        if (size != resVar.size()) {
            return false;
        }
        int iG = g();
        if (iG != resVar.g()) {
            return entrySet().equals(resVar.entrySet());
        }
        for (int i = 0; i < iG; i++) {
            if (!h(i).equals(resVar.h(i))) {
                return false;
            }
        }
        if (iG != size) {
            return this.k.equals(resVar.k);
        }
        return true;
    }

    public void f() {
        if (this.l) {
            return;
        }
        this.k = this.k.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.k);
        this.n = this.n.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.n);
        this.l = true;
    }

    public final int g() {
        return this.j.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? (V) this.j.get(iA).getValue() : this.k.get(comparable);
    }

    public final Map.Entry<K, V> h(int i) {
        return this.j.get(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iG = g();
        int iHashCode = 0;
        for (int i = 0; i < iG; i++) {
            iHashCode += this.j.get(i).hashCode();
        }
        return this.k.size() > 0 ? iHashCode + this.k.hashCode() : iHashCode;
    }

    public final Iterable<Map.Entry<K, V>> j() {
        return this.k.isEmpty() ? Collections.EMPTY_SET : this.k.entrySet();
    }

    public final V k(int i) {
        q();
        V v = (V) this.j.remove(i).getValue();
        if (!this.k.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = p().entrySet().iterator();
            this.j.add(new pfs(this, it.next()));
            it.remove();
        }
        return v;
    }

    public final Set<Map.Entry<K, V>> m() {
        if (this.o == null) {
            this.o = new hfs(this);
        }
        return this.o;
    }

    public final boolean o() {
        return this.l;
    }

    public final SortedMap<K, V> p() {
        q();
        if (this.k.isEmpty() && !(this.k instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.k = treeMap;
            this.n = treeMap.descendingMap();
        }
        return (SortedMap) this.k;
    }

    public final void q() {
        if (this.l) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        q();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return k(iA);
        }
        if (this.k.isEmpty()) {
            return null;
        }
        return this.k.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.j.size() + this.k.size();
    }

    public res(int i) {
        this.i = i;
        this.j = Collections.EMPTY_LIST;
        Map<K, V> map = Collections.EMPTY_MAP;
        this.k = map;
        this.n = map;
    }
}
