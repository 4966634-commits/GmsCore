package com.oplus.aiunit.vision;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class r8s extends kvr<Long> implements o5s, cds, RandomAccess {
    public static final r8s l = new r8s(new long[0], 0, false);
    public long[] j;
    public int k;

    public r8s() {
        this(new long[10], 0, true);
    }

    public static r8s b() {
        return l;
    }

    public final void a(long j) {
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

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        zza();
        if (i < 0 || i > (i2 = this.k)) {
            throw new IndexOutOfBoundsException(c(i));
        }
        long[] jArr = this.j;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.j, i, jArr2, i + 1, this.k - i);
            this.j = jArr2;
        }
        this.j[i] = jLongValue;
        this.k++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        zza();
        p4s.e(collection);
        if (!(collection instanceof r8s)) {
            return super.addAll(collection);
        }
        r8s r8sVar = (r8s) collection;
        int i = r8sVar.k;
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
        System.arraycopy(r8sVar.j, 0, this.j, this.k, r8sVar.k);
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

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r8s)) {
            return super.equals(obj);
        }
        r8s r8sVar = (r8s) obj;
        if (this.k != r8sVar.k) {
            return false;
        }
        long[] jArr = r8sVar.j;
        for (int i = 0; i < this.k; i++) {
            if (this.j[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Long.valueOf(zzb(i));
    }

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iB = 1;
        for (int i = 0; i < this.k; i++) {
            iB = (iB * 31) + p4s.b(this.j[i]);
        }
        return iB;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.j[i] == jLongValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.kvr, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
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
    public final /* synthetic */ Object set(int i, Object obj) {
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

    @Override // com.oplus.aiunit.vision.o5s
    public final long zzb(int i) {
        d(i);
        return this.j[i];
    }

    @Override // com.oplus.aiunit.vision.e5s
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final o5s zza(int i) {
        if (i >= this.k) {
            return new r8s(Arrays.copyOf(this.j, i), this.k, true);
        }
        throw new IllegalArgumentException();
    }

    public r8s(long[] jArr, int i, boolean z) {
        super(z);
        this.j = jArr;
        this.k = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        a(((Long) obj).longValue());
        return true;
    }
}
