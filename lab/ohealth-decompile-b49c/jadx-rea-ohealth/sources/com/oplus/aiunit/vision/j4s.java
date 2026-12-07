package com.oplus.aiunit.vision;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class j4s extends kvr<Integer> implements u4s, cds, RandomAccess {
    public static final j4s l = new j4s(new int[0], 0, false);
    public int[] j;
    public int k;

    public j4s() {
        this(new int[10], 0, true);
    }

    public static j4s b() {
        return l;
    }

    public final int a(int i) {
        e(i);
        return this.j[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        zza();
        if (i < 0 || i > (i2 = this.k)) {
            throw new IndexOutOfBoundsException(d(i));
        }
        int[] iArr = this.j;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.j, i, iArr2, i + 1, this.k - i);
            this.j = iArr2;
        }
        this.j[i] = iIntValue;
        this.k++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        zza();
        p4s.e(collection);
        if (!(collection instanceof j4s)) {
            return super.addAll(collection);
        }
        j4s j4sVar = (j4s) collection;
        int i = j4sVar.k;
        if (i == 0) {
            return false;
        }
        int i2 = this.k;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.j;
        if (i3 > iArr.length) {
            this.j = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(j4sVar.j, 0, this.j, this.k, j4sVar.k);
        this.k = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void c(int i) {
        zza();
        int i2 = this.k;
        int[] iArr = this.j;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.j = iArr2;
        }
        int[] iArr3 = this.j;
        int i3 = this.k;
        this.k = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final String d(int i) {
        return "Index:" + i + ", Size:" + this.k;
    }

    public final void e(int i) {
        if (i < 0 || i >= this.k) {
            throw new IndexOutOfBoundsException(d(i));
        }
    }

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j4s)) {
            return super.equals(obj);
        }
        j4s j4sVar = (j4s) obj;
        if (this.k != j4sVar.k) {
            return false;
        }
        int[] iArr = j4sVar.j;
        for (int i = 0; i < this.k; i++) {
            if (this.j[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Integer.valueOf(a(i));
    }

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.k; i2++) {
            i = (i * 31) + this.j[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.j[i] == iIntValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        zza();
        e(i);
        int[] iArr = this.j;
        int i2 = iArr[i];
        if (i < this.k - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (r2 - i) - 1);
        }
        this.k--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        zza();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.j;
        System.arraycopy(iArr, i2, iArr, i, this.k - i2);
        this.k -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        zza();
        e(i);
        int[] iArr = this.j;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.e5s
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final u4s zza(int i) {
        if (i >= this.k) {
            return new j4s(Arrays.copyOf(this.j, i), this.k, true);
        }
        throw new IllegalArgumentException();
    }

    public j4s(int[] iArr, int i, boolean z) {
        super(z);
        this.j = iArr;
        this.k = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        c(((Integer) obj).intValue());
        return true;
    }
}
