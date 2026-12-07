package com.badlogic.gdx.utils;

import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.ef3;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class i<K, V> implements Iterable<b<K, V>> {
    public static final Object v = new Object();
    public int i;
    public K[] j;
    public V[] k;
    public float l;
    public int m;
    public int n;
    public int o;
    public transient a p;
    public transient a q;
    public transient e r;
    public transient e s;
    public transient c t;
    public transient c u;

    public static class a<K, V> extends d<K, V, b<K, V>> {
        public b<K, V> n;

        public a(i<K, V> iVar) {
            super(iVar);
            this.n = new b<>();
        }

        @Override // com.badlogic.gdx.utils.i.d
        public /* bridge */ /* synthetic */ void b() {
            super.b();
        }

        @Override // java.lang.Iterable
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a<K, V> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b<K, V> next() {
            if (!this.i) {
                throw new NoSuchElementException();
            }
            if (!this.m) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            i<K, V> iVar = this.j;
            K[] kArr = iVar.j;
            b<K, V> bVar = this.n;
            int i = this.k;
            bVar.a = kArr[i];
            bVar.b = iVar.k[i];
            this.l = i;
            a();
            return this.n;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.m) {
                return this.i;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // com.badlogic.gdx.utils.i.d, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public static class b<K, V> {
        public K a;
        public V b;

        public String toString() {
            return this.a + zzfjs.zzaO + this.b;
        }
    }

    public static class c<K> extends d<K, Object, K> {
        public c(i<K, ?> iVar) {
            super(iVar);
        }

        @Override // com.badlogic.gdx.utils.i.d
        public /* bridge */ /* synthetic */ void b() {
            super.b();
        }

        @Override // java.lang.Iterable
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public c<K> iterator() {
            return this;
        }

        public bn0<K> d() {
            return e(new bn0<>(true, this.j.i));
        }

        public bn0<K> e(bn0<K> bn0Var) {
            while (this.i) {
                bn0Var.a(next());
            }
            return bn0Var;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.m) {
                return this.i;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.util.Iterator
        public K next() {
            if (!this.i) {
                throw new NoSuchElementException();
            }
            if (!this.m) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            K[] kArr = this.j.j;
            int i = this.k;
            K k = kArr[i];
            this.l = i;
            a();
            return k;
        }

        @Override // com.badlogic.gdx.utils.i.d, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public static abstract class d<K, V, I> implements Iterable<I>, Iterator<I> {
        public boolean i;
        public final i<K, V> j;
        public int k;
        public int l;
        public boolean m = true;

        public d(i<K, V> iVar) {
            this.j = iVar;
            b();
        }

        public void a() {
            int i;
            K[] kArr = this.j.j;
            int length = kArr.length;
            do {
                i = this.k + 1;
                this.k = i;
                if (i >= length) {
                    this.i = false;
                    return;
                }
            } while (kArr[i] == null);
            this.i = true;
        }

        public void b() {
            this.l = -1;
            this.k = -1;
            a();
        }

        public void remove() {
            int i = this.l;
            if (i < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            i<K, V> iVar = this.j;
            K[] kArr = iVar.j;
            V[] vArr = iVar.k;
            int i2 = iVar.o;
            int i3 = i + 1;
            while (true) {
                int i4 = i3 & i2;
                K k = kArr[i4];
                if (k == null) {
                    break;
                }
                int i5 = this.j.i(k);
                if (((i4 - i5) & i2) > ((i - i5) & i2)) {
                    kArr[i] = k;
                    vArr[i] = vArr[i4];
                    i = i4;
                }
                i3 = i4 + 1;
            }
            kArr[i] = null;
            vArr[i] = null;
            i<K, V> iVar2 = this.j;
            iVar2.i--;
            if (i != this.l) {
                this.k--;
            }
            this.l = -1;
        }
    }

    public static class e<V> extends d<Object, V, V> {
        public e(i<?, V> iVar) {
            super(iVar);
        }

        @Override // com.badlogic.gdx.utils.i.d
        public /* bridge */ /* synthetic */ void b() {
            super.b();
        }

        @Override // java.lang.Iterable
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public e<V> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.m) {
                return this.i;
            }
            throw new GdxRuntimeException("#iterator() cannot be used nested.");
        }

        @Override // java.util.Iterator
        public V next() {
            if (!this.i) {
                throw new NoSuchElementException();
            }
            if (!this.m) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            V[] vArr = this.j.k;
            int i = this.k;
            V v = vArr[i];
            this.l = i;
            a();
            return v;
        }

        @Override // com.badlogic.gdx.utils.i.d, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public i() {
        this(51, 0.8f);
    }

    public void a(int i) {
        int iH = j.h(i, this.l);
        if (this.j.length <= iH) {
            clear();
        } else {
            this.i = 0;
            m(iH);
        }
    }

    public boolean b(K k) {
        return h(k) >= 0;
    }

    public a<K, V> c() {
        if (ef3.a) {
            return new a<>(this);
        }
        if (this.p == null) {
            this.p = new a(this);
            this.q = new a(this);
        }
        a aVar = this.p;
        if (aVar.m) {
            this.q.b();
            a<K, V> aVar2 = this.q;
            aVar2.m = true;
            this.p.m = false;
            return aVar2;
        }
        aVar.b();
        a<K, V> aVar3 = this.p;
        aVar3.m = true;
        this.q.m = false;
        return aVar3;
    }

    public void clear() {
        if (this.i == 0) {
            return;
        }
        this.i = 0;
        Arrays.fill(this.j, (Object) null);
        Arrays.fill(this.k, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends K> V d(T t) {
        int iH = h(t);
        if (iH < 0) {
            return null;
        }
        return this.k[iH];
    }

    public V e(K k, V v2) {
        int iH = h(k);
        return iH < 0 ? v2 : this.k[iH];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (iVar.i != this.i) {
            return false;
        }
        K[] kArr = this.j;
        V[] vArr = this.k;
        int length = kArr.length;
        for (int i = 0; i < length; i++) {
            K k = kArr[i];
            if (k != null) {
                V v2 = vArr[i];
                if (v2 == null) {
                    if (iVar.e(k, v) != null) {
                        return false;
                    }
                } else if (!v2.equals(iVar.d(k))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public a<K, V> iterator() {
        return c();
    }

    public c<K> g() {
        if (ef3.a) {
            return new c<>(this);
        }
        if (this.t == null) {
            this.t = new c(this);
            this.u = new c(this);
        }
        c cVar = this.t;
        if (cVar.m) {
            this.u.b();
            c<K> cVar2 = this.u;
            cVar2.m = true;
            this.t.m = false;
            return cVar2;
        }
        cVar.b();
        c<K> cVar3 = this.t;
        cVar3.m = true;
        this.u.m = false;
        return cVar3;
    }

    public int h(K k) {
        if (k == null) {
            throw new IllegalArgumentException("key cannot be null.");
        }
        K[] kArr = this.j;
        int i = i(k);
        while (true) {
            K k2 = kArr[i];
            if (k2 == null) {
                return -(i + 1);
            }
            if (k2.equals(k)) {
                return i;
            }
            i = (i + 1) & this.o;
        }
    }

    public int hashCode() {
        int iHashCode = this.i;
        K[] kArr = this.j;
        V[] vArr = this.k;
        int length = kArr.length;
        for (int i = 0; i < length; i++) {
            K k = kArr[i];
            if (k != null) {
                iHashCode += k.hashCode();
                V v2 = vArr[i];
                if (v2 != null) {
                    iHashCode += v2.hashCode();
                }
            }
        }
        return iHashCode;
    }

    public int i(K k) {
        return (int) ((k.hashCode() * (-7046029254386353131L)) >>> this.n);
    }

    public V j(K k, V v2) {
        int iH = h(k);
        if (iH >= 0) {
            V[] vArr = this.k;
            V v3 = vArr[iH];
            vArr[iH] = v2;
            return v3;
        }
        int i = -(iH + 1);
        K[] kArr = this.j;
        kArr[i] = k;
        this.k[i] = v2;
        int i2 = this.i + 1;
        this.i = i2;
        if (i2 < this.m) {
            return null;
        }
        m(kArr.length << 1);
        return null;
    }

    public final void k(K k, V v2) {
        K[] kArr = this.j;
        int i = i(k);
        while (kArr[i] != null) {
            i = (i + 1) & this.o;
        }
        kArr[i] = k;
        this.k[i] = v2;
    }

    public V l(K k) {
        int iH = h(k);
        if (iH < 0) {
            return null;
        }
        K[] kArr = this.j;
        V[] vArr = this.k;
        V v2 = vArr[iH];
        int i = this.o;
        int i2 = iH + 1;
        while (true) {
            int i3 = i2 & i;
            K k2 = kArr[i3];
            if (k2 == null) {
                kArr[iH] = null;
                vArr[iH] = null;
                this.i--;
                return v2;
            }
            int i4 = i(k2);
            if (((i3 - i4) & i) > ((iH - i4) & i)) {
                kArr[iH] = k2;
                vArr[iH] = vArr[i3];
                iH = i3;
            }
            i2 = i3 + 1;
        }
    }

    public final void m(int i) {
        int length = this.j.length;
        this.m = (int) (i * this.l);
        int i2 = i - 1;
        this.o = i2;
        this.n = Long.numberOfLeadingZeros(i2);
        K[] kArr = this.j;
        V[] vArr = this.k;
        this.j = (K[]) new Object[i];
        this.k = (V[]) new Object[i];
        if (this.i > 0) {
            for (int i3 = 0; i3 < length; i3++) {
                K k = kArr[i3];
                if (k != null) {
                    k(k, vArr[i3]);
                }
            }
        }
    }

    public String n(String str, boolean z) {
        int i;
        if (this.i == 0) {
            return z ? "{}" : "";
        }
        StringBuilder sb = new StringBuilder(32);
        if (z) {
            sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
        }
        Object[] objArr = this.j;
        Object[] objArr2 = this.k;
        int length = objArr.length;
        while (true) {
            i = length - 1;
            if (length <= 0) {
                break;
            }
            Object obj = objArr[i];
            if (obj == null) {
                length = i;
            } else {
                if (obj == this) {
                    obj = "(this)";
                }
                sb.append(obj);
                sb.append('=');
                Object obj2 = objArr2[i];
                if (obj2 == this) {
                    obj2 = "(this)";
                }
                sb.append(obj2);
            }
        }
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                break;
            }
            Object obj3 = objArr[i2];
            if (obj3 != null) {
                sb.append(str);
                if (obj3 == this) {
                    obj3 = "(this)";
                }
                sb.append(obj3);
                sb.append('=');
                Object obj4 = objArr2[i2];
                if (obj4 == this) {
                    obj4 = "(this)";
                }
                sb.append(obj4);
            }
            i = i2;
        }
        if (z) {
            sb.append(AbstractJsonLexerKt.END_OBJ);
        }
        return sb.toString();
    }

    public e<V> o() {
        if (ef3.a) {
            return new e<>(this);
        }
        if (this.r == null) {
            this.r = new e(this);
            this.s = new e(this);
        }
        e eVar = this.r;
        if (eVar.m) {
            this.s.b();
            e<V> eVar2 = this.s;
            eVar2.m = true;
            this.r.m = false;
            return eVar2;
        }
        eVar.b();
        e<V> eVar3 = this.r;
        eVar3.m = true;
        this.s.m = false;
        return eVar3;
    }

    public String toString() {
        return n(Consistents.SPLIT_DOS, true);
    }

    public i(int i) {
        this(i, 0.8f);
    }

    public i(int i, float f) {
        if (f > 0.0f && f < 1.0f) {
            this.l = f;
            int iH = j.h(i, f);
            this.m = (int) (iH * f);
            int i2 = iH - 1;
            this.o = i2;
            this.n = Long.numberOfLeadingZeros(i2);
            this.j = (K[]) new Object[iH];
            this.k = (V[]) new Object[iH];
            return;
        }
        throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + f);
    }
}
