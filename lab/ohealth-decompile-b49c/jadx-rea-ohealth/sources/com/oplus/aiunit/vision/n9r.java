package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class n9r extends l2r implements RandomAccess, ncr {
    public static final n9r l = new n9r(new float[0], 0, false);
    public float[] j;
    public int k;

    public n9r() {
        this(new float[10], 0, true);
    }

    public static n9r b() {
        return l;
    }

    public final float a(int i) {
        d(i);
        return this.j[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        zza();
        if (i < 0 || i > (i2 = this.k)) {
            throw new IndexOutOfBoundsException(c(i));
        }
        int i3 = i + 1;
        float[] fArr = this.j;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i3, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.j, i, fArr2, i3, this.k - i);
            this.j = fArr2;
        }
        this.j[i] = fFloatValue;
        this.k++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        zza();
        Charset charset = pdr.a;
        collection.getClass();
        if (!(collection instanceof n9r)) {
            return super.addAll(collection);
        }
        n9r n9rVar = (n9r) collection;
        int i = n9rVar.k;
        if (i == 0) {
            return false;
        }
        int i2 = this.k;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.j;
        if (i3 > fArr.length) {
            this.j = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(n9rVar.j, 0, this.j, this.k, n9rVar.k);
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
        if (!(obj instanceof n9r)) {
            return super.equals(obj);
        }
        n9r n9rVar = (n9r) obj;
        if (this.k != n9rVar.k) {
            return false;
        }
        float[] fArr = n9rVar.j;
        for (int i = 0; i < this.k; i++) {
            if (Float.floatToIntBits(this.j[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        d(i);
        return Float.valueOf(this.j[i]);
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.k; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.j[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.k;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.j[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.oplus.aiunit.vision.l2r, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        zza();
        d(i);
        float[] fArr = this.j;
        float f = fArr[i];
        if (i < this.k - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (r2 - i) - 1);
        }
        this.k--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        zza();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.j;
        System.arraycopy(fArr, i2, fArr, i, this.k - i2);
        this.k -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        zza();
        d(i);
        float[] fArr = this.j;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.odr
    /* renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final ncr zzd(int i) {
        if (i >= this.k) {
            return new n9r(Arrays.copyOf(this.j, i), this.k, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.oplus.aiunit.vision.ncr
    public final void zzh(float f) {
        zza();
        int i = this.k;
        float[] fArr = this.j;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.j = fArr2;
        }
        float[] fArr3 = this.j;
        int i2 = this.k;
        this.k = i2 + 1;
        fArr3[i2] = f;
    }

    public n9r(float[] fArr, int i, boolean z) {
        super(z);
        this.j = fArr;
        this.k = i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        zzh(((Float) obj).floatValue());
        return true;
    }
}
