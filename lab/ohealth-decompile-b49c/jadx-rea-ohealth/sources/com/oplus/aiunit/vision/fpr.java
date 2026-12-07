package com.oplus.aiunit.vision;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes3.dex */
public class fpr extends AbstractMap {
    public Object[] i;
    public int j;
    public Map k;
    public boolean l;
    public volatile vor m;
    public Map n;

    public fpr() {
        Map map = Collections.EMPTY_MAP;
        this.k = map;
        this.n = map;
    }

    public void a() {
        if (this.l) {
            return;
        }
        this.k = this.k.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.k);
        this.n = this.n.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.n);
        this.l = true;
    }

    public final int c() {
        return this.j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        o();
        if (this.j != 0) {
            this.i = null;
            this.j = 0;
        }
        if (this.k.isEmpty()) {
            return;
        }
        this.k.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return l(comparable) >= 0 || this.k.containsKey(comparable);
    }

    public final Iterable d() {
        return this.k.isEmpty() ? Collections.EMPTY_SET : this.k.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.m == null) {
            this.m = new vor(this, null);
        }
        return this.m;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fpr)) {
            return super.equals(obj);
        }
        fpr fprVar = (fpr) obj;
        int size = size();
        if (size != fprVar.size()) {
            return false;
        }
        int i = this.j;
        if (i != fprVar.j) {
            return entrySet().equals(fprVar.entrySet());
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (!g(i2).equals(fprVar.g(i2))) {
                return false;
            }
        }
        if (i != size) {
            return this.k.equals(fprVar.k);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        o();
        int iL = l(comparable);
        if (iL >= 0) {
            return ((ynr) this.i[iL]).setValue(obj);
        }
        o();
        if (this.i == null) {
            this.i = new Object[16];
        }
        int i = -(iL + 1);
        if (i >= 16) {
            return n().put(comparable, obj);
        }
        if (this.j == 16) {
            ynr ynrVar = (ynr) this.i[15];
            this.j = 15;
            n().put(ynrVar.a(), ynrVar.getValue());
        }
        Object[] objArr = this.i;
        int length = objArr.length;
        System.arraycopy(objArr, i, objArr, i + 1, 15 - i);
        this.i[i] = new ynr(this, comparable, obj);
        this.j++;
        return null;
    }

    public final Map.Entry g(int i) {
        if (i < this.j) {
            return (ynr) this.i[i];
        }
        throw new ArrayIndexOutOfBoundsException(i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iL = l(comparable);
        return iL >= 0 ? ((ynr) this.i[iL]).getValue() : this.k.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i = this.j;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.i[i2].hashCode();
        }
        return this.k.size() > 0 ? iHashCode + this.k.hashCode() : iHashCode;
    }

    public final boolean j() {
        return this.l;
    }

    public final int l(Comparable comparable) {
        int i = this.j;
        int i2 = i - 1;
        int i3 = 0;
        if (i2 >= 0) {
            int iCompareTo = comparable.compareTo(((ynr) this.i[i2]).a());
            if (iCompareTo > 0) {
                return -(i + 1);
            }
            if (iCompareTo == 0) {
                return i2;
            }
        }
        while (i3 <= i2) {
            int i4 = (i3 + i2) / 2;
            int iCompareTo2 = comparable.compareTo(((ynr) this.i[i4]).a());
            if (iCompareTo2 < 0) {
                i2 = i4 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i4;
                }
                i3 = i4 + 1;
            }
        }
        return -(i3 + 1);
    }

    public final Object m(int i) {
        o();
        Object value = ((ynr) this.i[i]).getValue();
        Object[] objArr = this.i;
        System.arraycopy(objArr, i + 1, objArr, i, (this.j - i) - 1);
        this.j--;
        if (!this.k.isEmpty()) {
            Iterator it = n().entrySet().iterator();
            Object[] objArr2 = this.i;
            int i2 = this.j;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i2] = new ynr(this, (Comparable) entry.getKey(), entry.getValue());
            this.j++;
            it.remove();
        }
        return value;
    }

    public final SortedMap n() {
        o();
        if (this.k.isEmpty() && !(this.k instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.k = treeMap;
            this.n = treeMap.descendingMap();
        }
        return (SortedMap) this.k;
    }

    public final void o() {
        if (this.l) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        o();
        Comparable comparable = (Comparable) obj;
        int iL = l(comparable);
        if (iL >= 0) {
            return m(iL);
        }
        if (this.k.isEmpty()) {
            return null;
        }
        return this.k.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.j + this.k.size();
    }

    public /* synthetic */ fpr(apr aprVar) {
        Map map = Collections.EMPTY_MAP;
        this.k = map;
        this.n = map;
    }
}
