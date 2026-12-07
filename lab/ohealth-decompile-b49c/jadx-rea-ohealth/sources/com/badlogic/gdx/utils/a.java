package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.i;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ef3;
import com.oplus.aiunit.vision.in0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class a<K, V> implements Iterable<i.b<K, V>> {
    public K[] i;
    public V[] j;
    public int k;
    public boolean l;
    public transient C0149a m;
    public transient C0149a n;

    /* renamed from: com.badlogic.gdx.utils.a$a, reason: collision with other inner class name */
    public static class C0149a<K, V> implements Iterable<i.b<K, V>>, Iterator<i.b<K, V>> {
        public final a<K, V> i;
        public int k;
        public i.b<K, V> j = new i.b<>();
        public boolean l = true;

        public C0149a(a<K, V> aVar) {
            this.i = aVar;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public i.b<K, V> next() {
            int i = this.k;
            a<K, V> aVar = this.i;
            if (i >= aVar.k) {
                throw new NoSuchElementException(String.valueOf(this.k));
            }
            if (!this.l) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            i.b<K, V> bVar = this.j;
            bVar.a = aVar.i[i];
            V[] vArr = aVar.j;
            this.k = i + 1;
            bVar.b = vArr[i];
            return bVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.l) {
                return this.k < this.i.k;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.lang.Iterable
        public Iterator<i.b<K, V>> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public void remove() {
            int i = this.k - 1;
            this.k = i;
            this.i.f(i);
        }
    }

    public a() {
        this(true, 16);
    }

    public C0149a<K, V> a() {
        if (ef3.a) {
            return new C0149a<>(this);
        }
        if (this.m == null) {
            this.m = new C0149a(this);
            this.n = new C0149a(this);
        }
        C0149a<K, V> c0149a = this.m;
        if (!c0149a.l) {
            c0149a.k = 0;
            c0149a.l = true;
            this.n.l = false;
            return c0149a;
        }
        C0149a<K, V> c0149a2 = this.n;
        c0149a2.k = 0;
        c0149a2.l = true;
        c0149a.l = false;
        return c0149a2;
    }

    public V b(K k) {
        return c(k, null);
    }

    public V c(K k, V v) {
        K[] kArr = this.i;
        int i = this.k - 1;
        if (k == null) {
            while (i >= 0) {
                if (kArr[i] == k) {
                    return this.j[i];
                }
                i--;
            }
        } else {
            while (i >= 0) {
                if (k.equals(kArr[i])) {
                    return this.j[i];
                }
                i--;
            }
        }
        return v;
    }

    public void clear() {
        Arrays.fill(this.i, 0, this.k, (Object) null);
        Arrays.fill(this.j, 0, this.k, (Object) null);
        this.k = 0;
    }

    public int d(K k) {
        K[] kArr = this.i;
        int i = 0;
        if (k == null) {
            int i2 = this.k;
            while (i < i2) {
                if (kArr[i] == k) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int i3 = this.k;
        while (i < i3) {
            if (k.equals(kArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public int e(K k, V v) {
        int iD = d(k);
        if (iD == -1) {
            int i = this.k;
            if (i == this.i.length) {
                g(Math.max(8, (int) (i * 1.75f)));
            }
            iD = this.k;
            this.k = iD + 1;
        }
        this.i[iD] = k;
        this.j[iD] = v;
        return iD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        int i = aVar.k;
        int i2 = this.k;
        if (i != i2) {
            return false;
        }
        K[] kArr = this.i;
        V[] vArr = this.j;
        for (int i3 = 0; i3 < i2; i3++) {
            K k = kArr[i3];
            V v = vArr[i3];
            if (v == null) {
                if (aVar.c(k, i.v) != null) {
                    return false;
                }
            } else if (!v.equals(aVar.b(k))) {
                return false;
            }
        }
        return true;
    }

    public void f(int i) {
        int i2 = this.k;
        if (i >= i2) {
            throw new IndexOutOfBoundsException(String.valueOf(i));
        }
        K[] kArr = this.i;
        int i3 = i2 - 1;
        this.k = i3;
        if (this.l) {
            int i4 = i + 1;
            System.arraycopy(kArr, i4, kArr, i, i3 - i);
            V[] vArr = this.j;
            System.arraycopy(vArr, i4, vArr, i, this.k - i);
        } else {
            kArr[i] = kArr[i3];
            V[] vArr2 = this.j;
            vArr2[i] = vArr2[i3];
        }
        int i5 = this.k;
        kArr[i5] = null;
        this.j[i5] = null;
    }

    public void g(int i) {
        this.i = (K[]) Arrays.copyOf(this.i, i);
        this.j = (V[]) Arrays.copyOf(this.j, i);
    }

    public int hashCode() {
        K[] kArr = this.i;
        V[] vArr = this.j;
        int i = this.k;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            K k = kArr[i2];
            V v = vArr[i2];
            if (k != null) {
                iHashCode += k.hashCode() * 31;
            }
            if (v != null) {
                iHashCode += v.hashCode();
            }
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator<i.b<K, V>> iterator() {
        return a();
    }

    public String toString() {
        if (this.k == 0) {
            return "{}";
        }
        K[] kArr = this.i;
        V[] vArr = this.j;
        StringBuilder sb = new StringBuilder(32);
        sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
        sb.append(kArr[0]);
        sb.append('=');
        sb.append(vArr[0]);
        for (int i = 1; i < this.k; i++) {
            sb.append(Consistents.SPLIT_DOS);
            sb.append(kArr[i]);
            sb.append('=');
            sb.append(vArr[i]);
        }
        sb.append(AbstractJsonLexerKt.END_OBJ);
        return sb.toString();
    }

    public a(boolean z, int i) {
        this(z, i, in0.b(), in0.b());
    }

    public a(boolean z, int i, in0<K[]> in0Var, in0<V[]> in0Var2) {
        this.l = z;
        this.i = in0Var.get(i);
        this.j = in0Var2.get(i);
    }

    public a(in0<K[]> in0Var, in0<V[]> in0Var2) {
        this(false, 16, in0Var, in0Var2);
    }
}
