package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;

/* loaded from: classes9.dex */
public class bn0<T> implements Iterable<T> {
    public T[] i;
    public int j;
    public boolean k;
    public transient a<T> l;

    public static class a<T> implements Iterable<T> {
        public final bn0<T> i;
        public final boolean j;
        public transient b<T> k;
        public transient b<T> l;

        public a(bn0<T> bn0Var) {
            this(bn0Var, true);
        }

        @Override // java.lang.Iterable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b<T> iterator() {
            if (ef3.a) {
                return new b<>(this.i, this.j);
            }
            if (this.k == null) {
                this.k = new b<>(this.i, this.j);
                this.l = new b<>(this.i, this.j);
            }
            b<T> bVar = this.k;
            if (!bVar.l) {
                bVar.k = 0;
                bVar.l = true;
                this.l.l = false;
                return bVar;
            }
            b<T> bVar2 = this.l;
            bVar2.k = 0;
            bVar2.l = true;
            bVar.l = false;
            return bVar2;
        }

        public a(bn0<T> bn0Var, boolean z) {
            this.i = bn0Var;
            this.j = z;
        }
    }

    public static class b<T> implements Iterator<T>, Iterable<T> {
        public final bn0<T> i;
        public final boolean j;
        public int k;
        public boolean l = true;

        public b(bn0<T> bn0Var, boolean z) {
            this.i = bn0Var;
            this.j = z;
        }

        @Override // java.lang.Iterable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b<T> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.l) {
                return this.k < this.i.j;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.util.Iterator
        public T next() {
            int i = this.k;
            bn0<T> bn0Var = this.i;
            if (i >= bn0Var.j) {
                throw new NoSuchElementException(String.valueOf(this.k));
            }
            if (!this.l) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            T[] tArr = bn0Var.i;
            this.k = i + 1;
            return tArr[i];
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.j) {
                throw new GdxRuntimeException("Remove not allowed.");
            }
            int i = this.k - 1;
            this.k = i;
            this.i.i(i);
        }
    }

    public bn0() {
        this(true, 16);
    }

    public static <T> bn0<T> o(T... tArr) {
        return new bn0<>(tArr);
    }

    public void a(T t) {
        T[] tArrK = this.i;
        int i = this.j;
        if (i == tArrK.length) {
            tArrK = k(Math.max(8, (int) (i * 1.75f)));
        }
        int i2 = this.j;
        this.j = i2 + 1;
        tArrK[i2] = t;
    }

    public void b(bn0<? extends T> bn0Var) {
        d(bn0Var.i, 0, bn0Var.j);
    }

    public void c(bn0<? extends T> bn0Var, int i, int i2) {
        if (i + i2 <= bn0Var.j) {
            d(bn0Var.i, i, i2);
            return;
        }
        throw new IllegalArgumentException("start + count must be <= size: " + i + " + " + i2 + " <= " + bn0Var.j);
    }

    public void clear() {
        Arrays.fill(this.i, 0, this.j, (Object) null);
        this.j = 0;
    }

    public void d(T[] tArr, int i, int i2) {
        T[] tArrK = this.i;
        int i3 = this.j + i2;
        if (i3 > tArrK.length) {
            tArrK = k(Math.max(Math.max(8, i3), (int) (this.j * 1.75f)));
        }
        System.arraycopy(tArr, i, tArrK, this.j, i2);
        this.j = i3;
    }

    public T[] e(int i) {
        if (i >= 0) {
            int i2 = this.j + i;
            if (i2 > this.i.length) {
                k(Math.max(Math.max(8, i2), (int) (this.j * 1.75f)));
            }
            return this.i;
        }
        throw new IllegalArgumentException("additionalCapacity must be >= 0: " + i);
    }

    public boolean equals(Object obj) {
        int i;
        if (obj == this) {
            return true;
        }
        if (!this.k || !(obj instanceof bn0)) {
            return false;
        }
        bn0 bn0Var = (bn0) obj;
        if (!bn0Var.k || (i = this.j) != bn0Var.j) {
            return false;
        }
        T[] tArr = this.i;
        T[] tArr2 = bn0Var.i;
        for (int i2 = 0; i2 < i; i2++) {
            T t = tArr[i2];
            T t2 = tArr2[i2];
            if (t == null) {
                if (t2 != null) {
                    return false;
                }
            } else {
                if (!t.equals(t2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public void f(int i, T t) {
        int i2 = this.j;
        if (i > i2) {
            throw new IndexOutOfBoundsException("index can't be > size: " + i + " > " + this.j);
        }
        T[] tArrK = this.i;
        if (i2 == tArrK.length) {
            tArrK = k(Math.max(8, (int) (i2 * 1.75f)));
        }
        if (this.k) {
            System.arraycopy(tArrK, i, tArrK, i + 1, this.j - i);
        } else {
            tArrK[this.j] = tArrK[i];
        }
        this.j++;
        tArrK[i] = t;
    }

    public T first() {
        if (this.j != 0) {
            return this.i[0];
        }
        throw new IllegalStateException("Array is empty.");
    }

    @Override // java.lang.Iterable
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public b<T> iterator() {
        if (ef3.a) {
            return new b<>(this, true);
        }
        if (this.l == null) {
            this.l = new a<>(this);
        }
        return this.l.iterator();
    }

    public T get(int i) {
        if (i < this.j) {
            return this.i[i];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i + " >= " + this.j);
    }

    public boolean h(bn0<? extends T> bn0Var, boolean z) {
        int i;
        int i2 = this.j;
        T[] tArr = this.i;
        if (z) {
            int i3 = bn0Var.j;
            i = i2;
            for (int i4 = 0; i4 < i3; i4++) {
                T t = bn0Var.get(i4);
                int i5 = 0;
                while (true) {
                    if (i5 >= i) {
                        break;
                    }
                    if (t == tArr[i5]) {
                        i(i5);
                        i--;
                        break;
                    }
                    i5++;
                }
            }
        } else {
            int i6 = bn0Var.j;
            i = i2;
            for (int i7 = 0; i7 < i6; i7++) {
                T t2 = bn0Var.get(i7);
                int i8 = 0;
                while (true) {
                    if (i8 >= i) {
                        break;
                    }
                    if (t2.equals(tArr[i8])) {
                        i(i8);
                        i--;
                        break;
                    }
                    i8++;
                }
            }
        }
        return i != i2;
    }

    public int hashCode() {
        if (!this.k) {
            return super.hashCode();
        }
        T[] tArr = this.i;
        int i = this.j;
        int iHashCode = 1;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode *= 31;
            T t = tArr[i2];
            if (t != null) {
                iHashCode += t.hashCode();
            }
        }
        return iHashCode;
    }

    public T i(int i) {
        int i2 = this.j;
        if (i >= i2) {
            throw new IndexOutOfBoundsException("index can't be >= size: " + i + " >= " + this.j);
        }
        T[] tArr = this.i;
        T t = tArr[i];
        int i3 = i2 - 1;
        this.j = i3;
        if (this.k) {
            System.arraycopy(tArr, i + 1, tArr, i, i3 - i);
        } else {
            tArr[i] = tArr[i3];
        }
        tArr[this.j] = null;
        return t;
    }

    public boolean isEmpty() {
        return this.j == 0;
    }

    public boolean j(T t, boolean z) {
        T[] tArr = this.i;
        if (z || t == null) {
            int i = this.j;
            for (int i2 = 0; i2 < i; i2++) {
                if (tArr[i2] == t) {
                    i(i2);
                    return true;
                }
            }
        } else {
            int i3 = this.j;
            for (int i4 = 0; i4 < i3; i4++) {
                if (t.equals(tArr[i4])) {
                    i(i4);
                    return true;
                }
            }
        }
        return false;
    }

    public T[] k(int i) {
        T[] tArr = (T[]) Arrays.copyOf(this.i, i);
        this.i = tArr;
        return tArr;
    }

    public void l(int i, T t) {
        if (i < this.j) {
            this.i[i] = t;
            return;
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i + " >= " + this.j);
    }

    public void m() {
        qtj.a().b(this.i, 0, this.j);
    }

    public T[] n(in0<T[]> in0Var) {
        T[] tArr = in0Var.get(this.j);
        System.arraycopy(this.i, 0, tArr, 0, this.j);
        return tArr;
    }

    public T peek() {
        int i = this.j;
        if (i != 0) {
            return this.i[i - 1];
        }
        throw new IllegalStateException("Array is empty.");
    }

    public T pop() {
        int i = this.j;
        if (i == 0) {
            throw new IllegalStateException("Array is empty.");
        }
        int i2 = i - 1;
        this.j = i2;
        T[] tArr = this.i;
        T t = tArr[i2];
        tArr[i2] = null;
        return t;
    }

    public void sort(Comparator<? super T> comparator) {
        qtj.a().c(this.i, comparator, 0, this.j);
    }

    public String toString() {
        if (this.j == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        T[] tArr = this.i;
        StringBuilder sb = new StringBuilder(32);
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append(tArr[0]);
        for (int i = 1; i < this.j; i++) {
            sb.append(Consistents.SPLIT_DOS);
            sb.append(tArr[i]);
        }
        sb.append(AbstractJsonLexerKt.END_LIST);
        return sb.toString();
    }

    public bn0(int i) {
        this(true, i);
    }

    public bn0(boolean z, int i) {
        this(z, i, in0.b());
    }

    public bn0(boolean z, int i, in0<T[]> in0Var) {
        this.k = z;
        this.i = in0Var.get(i);
    }

    public bn0(in0<T[]> in0Var) {
        this(true, 16, in0Var);
    }

    public bn0(bn0<? extends T> bn0Var) {
        this.i = (T[]) Arrays.copyOf(bn0Var.i, bn0Var.j);
        this.k = bn0Var.k;
        this.j = bn0Var.j;
    }

    public bn0(T[] tArr) {
        this(true, tArr, 0, tArr.length);
    }

    public bn0(boolean z, T[] tArr, int i, int i2) {
        this.i = (T[]) Arrays.copyOfRange(tArr, i, i + i2);
        this.k = z;
        this.j = i2;
    }
}
