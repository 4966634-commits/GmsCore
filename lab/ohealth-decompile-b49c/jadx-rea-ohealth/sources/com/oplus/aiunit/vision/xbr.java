package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class xbr extends l2r implements RandomAccess, tcr {
    public static final xbr l = new xbr(new int[0], 0, false);
    public int[] j;
    public int k;

    public xbr() {
        this(new int[10], 0, true);
    }

    public static xbr b() {
        return l;
    }

    public final int a(int i) {
        d(i);
        return this.j[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        zza();
        if (i < 0 || i > (i2 = this.k)) {
            throw new IndexOutOfBoundsException(c(i));
        }
        int i3 = i + 1;
        int[] iArr = this.j;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.j, i, iArr2, i3, this.k - i);
            this.j = iArr2;
        }
        this.j[i] = iIntValue;
        this.k++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zza();
        Charset charset = pdr.a;
        collection.getClass();
        if (!(collection instanceof xbr)) {
            return super.addAll(collection);
        }
        xbr xbrVar = (xbr) collection;
        int i = xbrVar.k;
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
        System.arraycopy(xbrVar.j, 0, this.j, this.k, xbrVar.k);
        this.k = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final String c(int i) {
        return "Index:" + i + ", Size:" + this.k;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i) {
        if (i < 0 || i >= this.k) {
            throw new IndexOutOfBoundsException(c(i));
        }
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xbr)) {
            return super.equals(obj);
        }
        xbr xbrVar = (xbr) obj;
        if (this.k != xbrVar.k) {
            return false;
        }
        int[] iArr = xbrVar.j;
        for (int i = 0; i < this.k; i++) {
            if (this.j[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        d(i);
        return Integer.valueOf(this.j[i]);
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.Collection, java.util.List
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
        int i = this.k;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.j[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        zza();
        d(i);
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
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        zza();
        d(i);
        int[] iArr = this.j;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.odr
    public final /* bridge */ /* synthetic */ odr zzd(int i) {
        if (i >= this.k) {
            return new xbr(Arrays.copyOf(this.j, i), this.k, true);
        }
        throw new IllegalArgumentException();
    }

    public final void zzg(int i) {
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

    public xbr(int[] iArr, int i, boolean z) {
        super(z);
        this.j = iArr;
        this.k = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzg(((Integer) obj).intValue());
        return true;
    }
}
