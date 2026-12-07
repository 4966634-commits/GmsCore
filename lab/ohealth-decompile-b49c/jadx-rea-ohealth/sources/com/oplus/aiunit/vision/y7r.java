package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class y7r extends l2r implements RandomAccess, odr {
    public double[] j;
    public int k;

    static {
        new y7r(new double[0], 0, false);
    }

    public y7r() {
        this(new double[10], 0, true);
    }

    private final String c(int i) {
        return "Index:" + i + ", Size:" + this.k;
    }

    private final void d(int i) {
        if (i < 0 || i >= this.k) {
            throw new IndexOutOfBoundsException(c(i));
        }
    }

    public final double a(int i) {
        d(i);
        return this.j[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double dDoubleValue = ((Double) obj).doubleValue();
        zza();
        if (i < 0 || i > (i2 = this.k)) {
            throw new IndexOutOfBoundsException(c(i));
        }
        int i3 = i + 1;
        double[] dArr = this.j;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i3, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.j, i, dArr2, i3, this.k - i);
            this.j = dArr2;
        }
        this.j[i] = dDoubleValue;
        this.k++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zza();
        Charset charset = pdr.a;
        collection.getClass();
        if (!(collection instanceof y7r)) {
            return super.addAll(collection);
        }
        y7r y7rVar = (y7r) collection;
        int i = y7rVar.k;
        if (i == 0) {
            return false;
        }
        int i2 = this.k;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.j;
        if (i3 > dArr.length) {
            this.j = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(y7rVar.j, 0, this.j, this.k, y7rVar.k);
        this.k = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(double d) {
        zza();
        int i = this.k;
        double[] dArr = this.j;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.j = dArr2;
        }
        double[] dArr3 = this.j;
        int i2 = this.k;
        this.k = i2 + 1;
        dArr3[i2] = d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y7r)) {
            return super.equals(obj);
        }
        y7r y7rVar = (y7r) obj;
        if (this.k != y7rVar.k) {
            return false;
        }
        double[] dArr = y7rVar.j;
        for (int i = 0; i < this.k; i++) {
            if (Double.doubleToLongBits(this.j[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        d(i);
        return Double.valueOf(this.j[i]);
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.k; i2++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.j[i2]);
            Charset charset = pdr.a;
            i = (i * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i = this.k;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.j[i2] == dDoubleValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        zza();
        d(i);
        double[] dArr = this.j;
        double d = dArr[i];
        if (i < this.k - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (r3 - i) - 1);
        }
        this.k--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        zza();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.j;
        System.arraycopy(dArr, i2, dArr, i, this.k - i2);
        this.k -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        zza();
        d(i);
        double[] dArr = this.j;
        double d = dArr[i];
        dArr[i] = dDoubleValue;
        return Double.valueOf(d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.odr
    public final /* bridge */ /* synthetic */ odr zzd(int i) {
        if (i >= this.k) {
            return new y7r(Arrays.copyOf(this.j, i), this.k, true);
        }
        throw new IllegalArgumentException();
    }

    public y7r(double[] dArr, int i, boolean z) {
        super(z);
        this.j = dArr;
        this.k = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        b(((Double) obj).doubleValue());
        return true;
    }
}
