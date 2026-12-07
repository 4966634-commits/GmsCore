package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class chr extends l2r implements RandomAccess, odr {
    public long[] j;
    public int k;

    static {
        new chr(new long[0], 0, false);
    }

    public chr() {
        this(new long[10], 0, true);
    }

    private final String c(int i) {
        return "Index:" + i + ", Size:" + this.k;
    }

    private final void d(int i) {
        if (i < 0 || i >= this.k) {
            throw new IndexOutOfBoundsException(c(i));
        }
    }

    public final long a(int i) {
        d(i);
        return this.j[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        zza();
        if (i < 0 || i > (i2 = this.k)) {
            throw new IndexOutOfBoundsException(c(i));
        }
        int i3 = i + 1;
        long[] jArr = this.j;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i3, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.j, i, jArr2, i3, this.k - i);
            this.j = jArr2;
        }
        this.j[i] = jLongValue;
        this.k++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zza();
        Charset charset = pdr.a;
        collection.getClass();
        if (!(collection instanceof chr)) {
            return super.addAll(collection);
        }
        chr chrVar = (chr) collection;
        int i = chrVar.k;
        if (i == 0) {
            return false;
        }
        int i2 = this.k;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.j;
        if (i3 > jArr.length) {
            this.j = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(chrVar.j, 0, this.j, this.k, chrVar.k);
        this.k = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    public final void b(long j) {
        zza();
        int i = this.k;
        long[] jArr = this.j;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.j = jArr2;
        }
        long[] jArr3 = this.j;
        int i2 = this.k;
        this.k = i2 + 1;
        jArr3[i2] = j;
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
        if (!(obj instanceof chr)) {
            return super.equals(obj);
        }
        chr chrVar = (chr) obj;
        if (this.k != chrVar.k) {
            return false;
        }
        long[] jArr = chrVar.j;
        for (int i = 0; i < this.k; i++) {
            if (this.j[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        d(i);
        return Long.valueOf(this.j[i]);
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.k; i2++) {
            long j = this.j[i2];
            Charset charset = pdr.a;
            i = (i * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.k;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.j[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        zza();
        d(i);
        long[] jArr = this.j;
        long j = jArr[i];
        if (i < this.k - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (r3 - i) - 1);
        }
        this.k--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        zza();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.j;
        System.arraycopy(jArr, i2, jArr, i, this.k - i2);
        this.k -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        zza();
        d(i);
        long[] jArr = this.j;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.odr
    public final /* bridge */ /* synthetic */ odr zzd(int i) {
        if (i >= this.k) {
            return new chr(Arrays.copyOf(this.j, i), this.k, true);
        }
        throw new IllegalArgumentException();
    }

    public chr(long[] jArr, int i, boolean z) {
        super(z);
        this.j = jArr;
        this.k = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        b(((Long) obj).longValue());
        return true;
    }
}
