package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* loaded from: classes9.dex */
public final class dco implements Iterable<cco>, Comparable<dco> {
    public final cco[] i;
    public final int j;
    public long k = -1;
    public int l = -1;
    public int m = -1;
    public a<cco> n;

    public static class a<T> implements Iterable<T> {
        public final T[] i;
        public b j;
        public b k;

        public a(T[] tArr) {
            this.i = tArr;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            if (ef3.a) {
                return new b(this.i);
            }
            if (this.j == null) {
                this.j = new b(this.i);
                this.k = new b(this.i);
            }
            b bVar = this.j;
            if (!bVar.k) {
                bVar.j = 0;
                bVar.k = true;
                this.k.k = false;
                return bVar;
            }
            b bVar2 = this.k;
            bVar2.j = 0;
            bVar2.k = true;
            bVar.k = false;
            return bVar2;
        }
    }

    public static class b<T> implements Iterator<T>, Iterable<T> {
        public final T[] i;
        public int j;
        public boolean k = true;

        public b(T[] tArr) {
            this.i = tArr;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.k) {
                return this.j < this.i.length;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public T next() {
            int i = this.j;
            T[] tArr = this.i;
            if (i >= tArr.length) {
                throw new NoSuchElementException(String.valueOf(this.j));
            }
            if (!this.k) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            this.j = i + 1;
            return tArr[i];
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new GdxRuntimeException("Remove not allowed.");
        }
    }

    public dco(cco... ccoVarArr) {
        if (ccoVarArr.length == 0) {
            throw new IllegalArgumentException("attributes must be >= 1");
        }
        cco[] ccoVarArr2 = new cco[ccoVarArr.length];
        for (int i = 0; i < ccoVarArr.length; i++) {
            ccoVarArr2[i] = ccoVarArr[i];
        }
        this.i = ccoVarArr2;
        this.j = a();
    }

    public final int a() {
        int i = 0;
        int iK = 0;
        while (true) {
            cco[] ccoVarArr = this.i;
            if (i >= ccoVarArr.length) {
                return iK;
            }
            cco ccoVar = ccoVarArr[i];
            ccoVar.e = iK;
            iK += ccoVar.k();
            i++;
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(dco dcoVar) {
        cco[] ccoVarArr = this.i;
        int length = ccoVarArr.length;
        cco[] ccoVarArr2 = dcoVar.i;
        if (length != ccoVarArr2.length) {
            return ccoVarArr.length - ccoVarArr2.length;
        }
        long jH = h();
        long jH2 = dcoVar.h();
        if (jH != jH2) {
            return jH < jH2 ? -1 : 1;
        }
        for (int length2 = this.i.length - 1; length2 >= 0; length2--) {
            cco ccoVar = this.i[length2];
            cco ccoVar2 = dcoVar.i[length2];
            int i = ccoVar.a;
            int i2 = ccoVar2.a;
            if (i != i2) {
                return i - i2;
            }
            int i3 = ccoVar.g;
            int i4 = ccoVar2.g;
            if (i3 != i4) {
                return i3 - i4;
            }
            int i5 = ccoVar.b;
            int i6 = ccoVar2.b;
            if (i5 != i6) {
                return i5 - i6;
            }
            boolean z = ccoVar.c;
            if (z != ccoVar2.c) {
                return z ? 1 : -1;
            }
            int i7 = ccoVar.d;
            int i8 = ccoVar2.d;
            if (i7 != i8) {
                return i7 - i8;
            }
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof dco)) {
            return false;
        }
        dco dcoVar = (dco) obj;
        if (this.i.length != dcoVar.i.length) {
            return false;
        }
        int i = 0;
        while (true) {
            cco[] ccoVarArr = this.i;
            if (i >= ccoVarArr.length) {
                return true;
            }
            if (!ccoVarArr[i].i(dcoVar.i[i])) {
                return false;
            }
            i++;
        }
    }

    public cco f(int i) {
        return this.i[i];
    }

    public long h() {
        if (this.k == -1) {
            long j = 0;
            int i = 0;
            while (true) {
                if (i >= this.i.length) {
                    break;
                }
                j |= r3[i].a;
                i++;
            }
            this.k = j;
        }
        return this.k;
    }

    public int hashCode() {
        long length = this.i.length * 61;
        int i = 0;
        while (true) {
            if (i >= this.i.length) {
                return (int) (length ^ (length >> 32));
            }
            length = (length * 61) + r3[i].hashCode();
            i++;
        }
    }

    @Override // java.lang.Iterable
    public Iterator<cco> iterator() {
        if (this.n == null) {
            this.n = new a<>(this.i);
        }
        return this.n.iterator();
    }

    public int size() {
        return this.i.length;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < this.i.length; i++) {
            sb.append("(");
            sb.append(this.i[i].f);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(this.i[i].a);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(this.i[i].b);
            sb.append(Consistents.SPLIT_DOS);
            sb.append(this.i[i].e);
            sb.append(")");
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }
}
