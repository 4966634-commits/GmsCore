package com.oplus.aiunit.vision;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class fkr extends l2r implements RandomAccess {
    public static final fkr l = new fkr(new Object[0], 0, false);
    public Object[] j;
    public int k;

    public fkr(Object[] objArr, int i, boolean z) {
        super(z);
        this.j = objArr;
        this.k = i;
    }

    public static fkr a() {
        return l;
    }

    private final void zzg(int i) {
        if (i < 0 || i >= this.k) {
            throw new IndexOutOfBoundsException(b(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        zza();
        if (i < 0 || i > (i2 = this.k)) {
            throw new IndexOutOfBoundsException(b(i));
        }
        int i3 = i + 1;
        Object[] objArr = this.j;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i3, i2 - i);
        } else {
            Object[] objArr2 = new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.j, i, objArr2, i3, this.k - i);
            this.j = objArr2;
        }
        this.j[i] = obj;
        this.k++;
        ((AbstractList) this).modCount++;
    }

    public final String b(int i) {
        return "Index:" + i + ", Size:" + this.k;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        zzg(i);
        return this.j[i];
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        zza();
        zzg(i);
        Object[] objArr = this.j;
        Object obj = objArr[i];
        if (i < this.k - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (r2 - i) - 1);
        }
        this.k--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        zza();
        zzg(i);
        Object[] objArr = this.j;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.odr
    public final /* bridge */ /* synthetic */ odr zzd(int i) {
        if (i >= this.k) {
            return new fkr(Arrays.copyOf(this.j, i), this.k, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        zza();
        int i = this.k;
        Object[] objArr = this.j;
        if (i == objArr.length) {
            this.j = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.j;
        int i2 = this.k;
        this.k = i2 + 1;
        objArr2[i2] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
