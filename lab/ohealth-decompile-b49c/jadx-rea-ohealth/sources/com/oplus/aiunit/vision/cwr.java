package com.oplus.aiunit.vision;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class cwr extends kvr<Boolean> implements e5s<Boolean>, cds, RandomAccess {
    public boolean[] j;
    public int k;

    static {
        new cwr(new boolean[0], 0, false);
    }

    public cwr() {
        this(new boolean[10], 0, true);
    }

    private final void d(int i) {
        if (i < 0 || i >= this.k) {
            throw new IndexOutOfBoundsException(c(i));
        }
    }

    public final void a(boolean z) {
        zza();
        int i = this.k;
        boolean[] zArr = this.j;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.j = zArr2;
        }
        boolean[] zArr3 = this.j;
        int i2 = this.k;
        this.k = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zza();
        if (i < 0 || i > (i2 = this.k)) {
            throw new IndexOutOfBoundsException(c(i));
        }
        boolean[] zArr = this.j;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.j, i, zArr2, i + 1, this.k - i);
            this.j = zArr2;
        }
        this.j[i] = zBooleanValue;
        this.k++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        zza();
        p4s.e(collection);
        if (!(collection instanceof cwr)) {
            return super.addAll(collection);
        }
        cwr cwrVar = (cwr) collection;
        int i = cwrVar.k;
        if (i == 0) {
            return false;
        }
        int i2 = this.k;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.j;
        if (i3 > zArr.length) {
            this.j = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(cwrVar.j, 0, this.j, this.k, cwrVar.k);
        this.k = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final boolean b(int i) {
        d(i);
        return this.j[i];
    }

    public final String c(int i) {
        return "Index:" + i + ", Size:" + this.k;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cwr)) {
            return super.equals(obj);
        }
        cwr cwrVar = (cwr) obj;
        if (this.k != cwrVar.k) {
            return false;
        }
        boolean[] zArr = cwrVar.j;
        for (int i = 0; i < this.k; i++) {
            if (this.j[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Boolean.valueOf(b(i));
    }

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iC = 1;
        for (int i = 0; i < this.k; i++) {
            iC = (iC * 31) + p4s.c(this.j[i]);
        }
        return iC;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.j[i] == zBooleanValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        zza();
        d(i);
        boolean[] zArr = this.j;
        boolean z = zArr[i];
        if (i < this.k - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (r2 - i) - 1);
        }
        this.k--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        zza();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.j;
        System.arraycopy(zArr, i2, zArr, i, this.k - i2);
        this.k -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        zza();
        d(i);
        boolean[] zArr = this.j;
        boolean z = zArr[i];
        zArr[i] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.e5s
    public final /* synthetic */ e5s<Boolean> zza(int i) {
        if (i >= this.k) {
            return new cwr(Arrays.copyOf(this.j, i), this.k, true);
        }
        throw new IllegalArgumentException();
    }

    public cwr(boolean[] zArr, int i, boolean z) {
        super(z);
        this.j = zArr;
        this.k = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        a(((Boolean) obj).booleanValue());
        return true;
    }
}
