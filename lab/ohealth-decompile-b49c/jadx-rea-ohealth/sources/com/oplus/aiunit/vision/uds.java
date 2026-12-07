package com.oplus.aiunit.vision;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class uds<E> extends kvr<E> implements RandomAccess {
    public static final uds<Object> l = new uds<>(new Object[0], 0, false);
    public E[] j;
    public int k;

    public uds(E[] eArr, int i, boolean z) {
        super(z);
        this.j = eArr;
        this.k = i;
    }

    public static <E> uds<E> c() {
        return (uds<E>) l;
    }

    public final String a(int i) {
        return "Index:" + i + ", Size:" + this.k;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        int i2;
        zza();
        if (i < 0 || i > (i2 = this.k)) {
            throw new IndexOutOfBoundsException(a(i));
        }
        E[] eArr = this.j;
        if (i2 < eArr.length) {
            System.arraycopy(eArr, i, eArr, i + 1, i2 - i);
        } else {
            E[] eArr2 = (E[]) new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(eArr, 0, eArr2, 0, i);
            System.arraycopy(this.j, i, eArr2, i + 1, this.k - i);
            this.j = eArr2;
        }
        this.j[i] = e;
        this.k++;
        ((AbstractList) this).modCount++;
    }

    public final void b(int i) {
        if (i < 0 || i >= this.k) {
            throw new IndexOutOfBoundsException(a(i));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        b(i);
        return this.j[i];
    }

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractList, java.util.List
    public final E remove(int i) {
        zza();
        b(i);
        E[] eArr = this.j;
        E e = eArr[i];
        if (i < this.k - 1) {
            System.arraycopy(eArr, i + 1, eArr, i, (r2 - i) - 1);
        }
        this.k--;
        ((AbstractList) this).modCount++;
        return e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        zza();
        b(i);
        E[] eArr = this.j;
        E e2 = eArr[i];
        eArr[i] = e;
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.e5s
    public final /* synthetic */ e5s zza(int i) {
        if (i >= this.k) {
            return new uds(Arrays.copyOf(this.j, i), this.k, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        zza();
        int i = this.k;
        E[] eArr = this.j;
        if (i == eArr.length) {
            this.j = (E[]) Arrays.copyOf(eArr, ((i * 3) / 2) + 1);
        }
        E[] eArr2 = this.j;
        int i2 = this.k;
        this.k = i2 + 1;
        eArr2[i2] = e;
        ((AbstractList) this).modCount++;
        return true;
    }
}
