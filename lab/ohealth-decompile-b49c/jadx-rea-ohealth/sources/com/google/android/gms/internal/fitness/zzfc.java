package com.google.android.gms.internal.fitness;

import com.oplus.aiunit.vision.ajr;
import com.oplus.aiunit.vision.kjr;
import com.oplus.aiunit.vision.mir;
import com.oplus.aiunit.vision.ser;
import com.oplus.aiunit.vision.vhr;
import com.oplus.aiunit.vision.xfr;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* loaded from: classes3.dex */
public abstract class zzfc<E> extends zzfd<E> implements List<E>, RandomAccess {
    private static final kjr<Object> zztf = new vhr(zzfi.zztm, 0);

    public static <E> zzfc<E> zza(Collection<? extends E> collection) {
        if (!(collection instanceof zzfd)) {
            Object[] array = collection.toArray();
            Object[] objArrB = mir.b(array, array.length);
            return zza(objArrB, objArrB.length);
        }
        zzfc<E> zzfcVarZzaf = ((zzfd) collection).zzaf();
        if (!zzfcVarZzaf.zzaj()) {
            return zzfcVarZzaf;
        }
        Object[] array2 = zzfcVarZzaf.toArray();
        return zza(array2, array2.length);
    }

    public static <E> zzfc<E> zzad() {
        return (zzfc<E>) zzfi.zztm;
    }

    public static <E> zzfc<E> zzb(E e) {
        Object[] objArrB = mir.b(new Object[]{e}, 1);
        return zza(objArrB, objArrB.length);
    }

    @Override // java.util.List
    @Deprecated
    public final void add(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final boolean addAll(int i, Collection<? extends E> collection) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.fitness.zzfd, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(@NullableDecl Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.Collection, java.util.List
    public boolean equals(@NullableDecl Object obj) {
        if (obj == xfr.a(this)) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = size();
            if (size == list.size()) {
                if (list instanceof RandomAccess) {
                    for (int i = 0; i < size; i++) {
                        if (ser.a(get(i), list.get(i))) {
                        }
                    }
                    return true;
                }
                int size2 = size();
                Iterator<E> it = list.iterator();
                int i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        if (!it.hasNext()) {
                            break;
                        }
                        E e = get(i2);
                        i2++;
                        if (!ser.a(e, it.next())) {
                            break;
                        }
                    } else if (!it.hasNext()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public int hashCode() {
        int size = size();
        int i = 1;
        for (int i2 = 0; i2 < size; i2++) {
            i = ~(~((i * 31) + get(i2).hashCode()));
        }
        return i;
    }

    @Override // java.util.List
    public int indexOf(@NullableDecl Object obj) {
        if (obj == null) {
            return -1;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (obj.equals(get(i))) {
                return i;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.fitness.zzfd, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // java.util.List
    public int lastIndexOf(@NullableDecl Object obj) {
        if (obj == null) {
            return -1;
        }
        for (int size = size() - 1; size >= 0; size--) {
            if (obj.equals(get(size))) {
                return size;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public /* synthetic */ ListIterator listIterator(int i) {
        xfr.e(i, size());
        return isEmpty() ? zztf : new vhr(this, i);
    }

    @Override // java.util.List
    @Deprecated
    public final E remove(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @Deprecated
    public final E set(int i, E e) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.fitness.zzfd
    /* renamed from: zzae */
    public final ajr<E> iterator() {
        return (kjr) listIterator();
    }

    @Override // com.google.android.gms.internal.fitness.zzfd
    public final zzfc<E> zzaf() {
        return this;
    }

    @Override // java.util.List
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public zzfc<E> subList(int i, int i2) {
        xfr.d(i, i2, size());
        int i3 = i2 - i;
        return i3 == size() ? this : i3 == 0 ? (zzfc<E>) zzfi.zztm : new zzfe(this, i, i3);
    }

    @Override // com.google.android.gms.internal.fitness.zzfd
    public int zzb(Object[] objArr, int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = get(i2);
        }
        return size;
    }

    @Override // java.util.List
    public /* synthetic */ ListIterator listIterator() {
        return (kjr) listIterator(0);
    }

    public static <E> zzfc<E> zza(Object[] objArr) {
        return zza(objArr, objArr.length);
    }

    public static <E> zzfc<E> zza(Object[] objArr, int i) {
        if (i == 0) {
            return (zzfc<E>) zzfi.zztm;
        }
        return new zzfi(objArr, i);
    }
}
