package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;

/* loaded from: classes9.dex */
public class b6f<T> implements Iterable<T> {
    public T[] i;
    public int j;
    public int k;
    public int l;
    public transient a m;

    public static class a<T> implements Iterable<T> {
        public final b6f<T> i;
        public final boolean j;
        public b k;
        public b l;

        public a(b6f<T> b6fVar) {
            this(b6fVar, true);
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            if (ef3.a) {
                return new b(this.i, this.j);
            }
            if (this.k == null) {
                this.k = new b(this.i, this.j);
                this.l = new b(this.i, this.j);
            }
            b bVar = this.k;
            if (!bVar.l) {
                bVar.k = 0;
                bVar.l = true;
                this.l.l = false;
                return bVar;
            }
            b bVar2 = this.l;
            bVar2.k = 0;
            bVar2.l = true;
            bVar.l = false;
            return bVar2;
        }

        public a(b6f<T> b6fVar, boolean z) {
            this.i = b6fVar;
            this.j = z;
        }
    }

    public static class b<T> implements Iterator<T>, Iterable<T> {
        public final b6f<T> i;
        public final boolean j;
        public int k;
        public boolean l = true;

        public b(b6f<T> b6fVar, boolean z) {
            this.i = b6fVar;
            this.j = z;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.l) {
                return this.k < this.i.l;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public T next() {
            int i = this.k;
            b6f<T> b6fVar = this.i;
            if (i >= b6fVar.l) {
                throw new NoSuchElementException(String.valueOf(this.k));
            }
            if (!this.l) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            this.k = i + 1;
            return b6fVar.get(i);
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.j) {
                throw new GdxRuntimeException("Remove not allowed.");
            }
            int i = this.k - 1;
            this.k = i;
            this.i.a(i);
        }
    }

    public b6f() {
        this(16);
    }

    public T a(int i) {
        T t;
        if (i < 0) {
            throw new IndexOutOfBoundsException("index can't be < 0: " + i);
        }
        if (i >= this.l) {
            throw new IndexOutOfBoundsException("index can't be >= size: " + i + " >= " + this.l);
        }
        T[] tArr = this.i;
        int i2 = this.j;
        int i3 = this.k;
        int i4 = i + i2;
        if (i2 < i3) {
            t = tArr[i4];
            System.arraycopy(tArr, i4 + 1, tArr, i4, i3 - i4);
            tArr[i3] = null;
            this.k--;
        } else if (i4 >= tArr.length) {
            int length = i4 - tArr.length;
            t = tArr[length];
            System.arraycopy(tArr, length + 1, tArr, length, i3 - length);
            this.k--;
        } else {
            T t2 = tArr[i4];
            System.arraycopy(tArr, i2, tArr, i2 + 1, i4 - i2);
            tArr[i2] = null;
            int i5 = this.j + 1;
            this.j = i5;
            if (i5 == tArr.length) {
                this.j = 0;
            }
            t = t2;
        }
        this.l--;
        return t;
    }

    public void addLast(T t) {
        T[] tArr = this.i;
        if (this.l == tArr.length) {
            b(tArr.length << 1);
            tArr = this.i;
        }
        int i = this.k;
        int i2 = i + 1;
        this.k = i2;
        tArr[i] = t;
        if (i2 == tArr.length) {
            this.k = 0;
        }
        this.l++;
    }

    public void b(int i) {
        T[] tArr = this.i;
        int i2 = this.j;
        int i3 = this.k;
        T[] tArr2 = (T[]) Arrays.copyOf(tArr, i);
        if (i2 < i3) {
            System.arraycopy(tArr, i2, tArr2, 0, i3 - i2);
        } else if (this.l > 0) {
            int length = tArr.length - i2;
            System.arraycopy(tArr, i2, tArr2, 0, length);
            System.arraycopy(tArr, 0, tArr2, length, i3);
        }
        this.i = tArr2;
        this.j = 0;
        this.k = this.l;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof b6f)) {
            return false;
        }
        b6f b6fVar = (b6f) obj;
        int i = this.l;
        if (b6fVar.l != i) {
            return false;
        }
        T[] tArr = this.i;
        int length = tArr.length;
        T[] tArr2 = b6fVar.i;
        int length2 = tArr2.length;
        int i2 = this.j;
        int i3 = b6fVar.j;
        for (int i4 = 0; i4 < i; i4++) {
            T t = tArr[i2];
            T t2 = tArr2[i3];
            if (t == null) {
                if (t2 != null) {
                    return false;
                }
                i2++;
                i3++;
                if (i2 == length) {
                    i2 = 0;
                }
                if (i3 != length2) {
                    i3 = 0;
                }
            } else {
                if (!t.equals(t2)) {
                    return false;
                }
                i2++;
                i3++;
                if (i2 == length) {
                }
                if (i3 != length2) {
                }
            }
        }
        return true;
    }

    public T get(int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("index can't be < 0: " + i);
        }
        if (i < this.l) {
            T[] tArr = this.i;
            int length = this.j + i;
            if (length >= tArr.length) {
                length -= tArr.length;
            }
            return tArr[length];
        }
        throw new IndexOutOfBoundsException("index can't be >= size: " + i + " >= " + this.l);
    }

    public int hashCode() {
        int i = this.l;
        T[] tArr = this.i;
        int length = tArr.length;
        int i2 = this.j;
        int iHashCode = i + 1;
        for (int i3 = 0; i3 < i; i3++) {
            T t = tArr[i2];
            iHashCode *= 31;
            if (t != null) {
                iHashCode += t.hashCode();
            }
            i2++;
            if (i2 == length) {
                i2 = 0;
            }
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        if (ef3.a) {
            return new b(this, true);
        }
        if (this.m == null) {
            this.m = new a(this);
        }
        return this.m.iterator();
    }

    public String toString() {
        if (this.l == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        T[] tArr = this.i;
        int length = this.j;
        int i = this.k;
        StringBuilder sb = new StringBuilder(64);
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        sb.append(tArr[length]);
        while (true) {
            length = (length + 1) % tArr.length;
            if (length == i) {
                sb.append(AbstractJsonLexerKt.END_LIST);
                return sb.toString();
            }
            sb.append(Consistents.SPLIT_DOS);
            sb.append(tArr[length]);
        }
    }

    public b6f(int i) {
        this(i, in0.b());
    }

    public b6f(int i, in0<T[]> in0Var) {
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.i = in0Var.get(i);
    }
}
