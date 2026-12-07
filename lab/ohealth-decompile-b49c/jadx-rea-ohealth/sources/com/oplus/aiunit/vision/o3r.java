package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class o3r extends l2r implements RandomAccess, odr {
    public boolean[] j;
    public int k;

    static {
        new o3r(new boolean[0], 0, false);
    }

    public o3r() {
        this(new boolean[10], 0, true);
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
        int i3 = i + 1;
        boolean[] zArr = this.j;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i3, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.j, i, zArr2, i3, this.k - i);
            this.j = zArr2;
        }
        this.j[i] = zBooleanValue;
        this.k++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zza();
        Charset charset = pdr.a;
        collection.getClass();
        if (!(collection instanceof o3r)) {
            return super.addAll(collection);
        }
        o3r o3rVar = (o3r) collection;
        int i = o3rVar.k;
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
        System.arraycopy(o3rVar.j, 0, this.j, this.k, o3rVar.k);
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
        if (!(obj instanceof o3r)) {
            return super.equals(obj);
        }
        o3r o3rVar = (o3r) obj;
        if (this.k != o3rVar.k) {
            return false;
        }
        boolean[] zArr = o3rVar.j;
        for (int i = 0; i < this.k; i++) {
            if (this.j[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        d(i);
        return Boolean.valueOf(this.j[i]);
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.k; i++) {
            iA = (iA * 31) + pdr.a(this.j[i]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = this.k;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.j[i2] == zBooleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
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
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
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

    @Override // com.oplus.aiunit.vision.odr
    public final /* bridge */ /* synthetic */ odr zzd(int i) {
        if (i >= this.k) {
            return new o3r(Arrays.copyOf(this.j, i), this.k, true);
        }
        throw new IllegalArgumentException();
    }

    public o3r(boolean[] zArr, int i, boolean z) {
        super(z);
        this.j = zArr;
        this.k = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        a(((Boolean) obj).booleanValue());
        return true;
    }
}
