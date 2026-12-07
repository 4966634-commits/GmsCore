package com.badlogic.gdx.utils;

import com.badlogic.gdx.utils.i;
import com.oplus.aiunit.vision.bn0;
import com.oplus.aiunit.vision.ef3;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class k<K, V> extends i<K, V> {
    public final bn0<K> w;

    public static class a<K, V> extends i.a<K, V> {
        public bn0<K> o;

        public a(k<K, V> kVar) {
            super(kVar);
            this.o = kVar.w;
        }

        @Override // com.badlogic.gdx.utils.i.a, com.badlogic.gdx.utils.i.d
        public void b() {
            this.l = -1;
            this.k = 0;
            this.i = this.j.i > 0;
        }

        @Override // com.badlogic.gdx.utils.i.a, java.util.Iterator
        /* renamed from: d */
        public i.b next() {
            if (!this.i) {
                throw new NoSuchElementException();
            }
            if (!this.m) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            int i = this.k;
            this.l = i;
            this.n.a = this.o.get(i);
            i.b<K, V> bVar = this.n;
            bVar.b = this.j.d(bVar.a);
            int i2 = this.k + 1;
            this.k = i2;
            this.i = i2 < this.j.i;
            return this.n;
        }

        @Override // com.badlogic.gdx.utils.i.a, com.badlogic.gdx.utils.i.d, java.util.Iterator
        public void remove() {
            if (this.l < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            this.j.l(this.n.a);
            this.k--;
            this.l = -1;
        }
    }

    public static class b<K> extends i.c<K> {
        public bn0<K> n;

        public b(k<K, ?> kVar) {
            super(kVar);
            this.n = kVar.w;
        }

        @Override // com.badlogic.gdx.utils.i.c, com.badlogic.gdx.utils.i.d
        public void b() {
            this.l = -1;
            this.k = 0;
            this.i = this.j.i > 0;
        }

        @Override // com.badlogic.gdx.utils.i.c
        public bn0<K> d() {
            return e(new bn0<>(true, this.n.j - this.k));
        }

        @Override // com.badlogic.gdx.utils.i.c
        public bn0<K> e(bn0<K> bn0Var) {
            bn0<K> bn0Var2 = this.n;
            int i = this.k;
            bn0Var.c(bn0Var2, i, bn0Var2.j - i);
            this.k = this.n.j;
            this.i = false;
            return bn0Var;
        }

        @Override // com.badlogic.gdx.utils.i.c, java.util.Iterator
        public K next() {
            if (!this.i) {
                throw new NoSuchElementException();
            }
            if (!this.m) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            K k = this.n.get(this.k);
            int i = this.k;
            this.l = i;
            int i2 = i + 1;
            this.k = i2;
            this.i = i2 < this.j.i;
            return k;
        }

        @Override // com.badlogic.gdx.utils.i.c, com.badlogic.gdx.utils.i.d, java.util.Iterator
        public void remove() {
            int i = this.l;
            if (i < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            ((k) this.j).p(i);
            this.k = this.l;
            this.l = -1;
        }
    }

    public static class c<V> extends i.e<V> {
        public bn0 n;

        public c(k<?, V> kVar) {
            super(kVar);
            this.n = kVar.w;
        }

        @Override // com.badlogic.gdx.utils.i.e, com.badlogic.gdx.utils.i.d
        public void b() {
            this.l = -1;
            this.k = 0;
            this.i = this.j.i > 0;
        }

        @Override // com.badlogic.gdx.utils.i.e, java.util.Iterator
        public V next() {
            if (!this.i) {
                throw new NoSuchElementException();
            }
            if (!this.m) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            V vD = this.j.d(this.n.get(this.k));
            int i = this.k;
            this.l = i;
            int i2 = i + 1;
            this.k = i2;
            this.i = i2 < this.j.i;
            return vD;
        }

        @Override // com.badlogic.gdx.utils.i.e, com.badlogic.gdx.utils.i.d, java.util.Iterator
        public void remove() {
            int i = this.l;
            if (i < 0) {
                throw new IllegalStateException("next must be called before remove.");
            }
            ((k) this.j).p(i);
            this.k = this.l;
            this.l = -1;
        }
    }

    public k() {
        this.w = new bn0<>();
    }

    @Override // com.badlogic.gdx.utils.i
    public void a(int i) {
        this.w.clear();
        super.a(i);
    }

    @Override // com.badlogic.gdx.utils.i
    public i.a<K, V> c() {
        if (ef3.a) {
            return new a(this);
        }
        if (this.p == null) {
            this.p = new a(this);
            this.q = new a(this);
        }
        i.a aVar = this.p;
        if (aVar.m) {
            this.q.b();
            i.a<K, V> aVar2 = this.q;
            aVar2.m = true;
            this.p.m = false;
            return aVar2;
        }
        aVar.b();
        i.a<K, V> aVar3 = this.p;
        aVar3.m = true;
        this.q.m = false;
        return aVar3;
    }

    @Override // com.badlogic.gdx.utils.i
    public void clear() {
        this.w.clear();
        super.clear();
    }

    @Override // com.badlogic.gdx.utils.i, java.lang.Iterable
    /* renamed from: f */
    public i.a<K, V> iterator() {
        return c();
    }

    @Override // com.badlogic.gdx.utils.i
    public i.c<K> g() {
        if (ef3.a) {
            return new b(this);
        }
        if (this.t == null) {
            this.t = new b(this);
            this.u = new b(this);
        }
        i.c cVar = this.t;
        if (cVar.m) {
            this.u.b();
            i.c<K> cVar2 = this.u;
            cVar2.m = true;
            this.t.m = false;
            return cVar2;
        }
        cVar.b();
        i.c<K> cVar3 = this.t;
        cVar3.m = true;
        this.u.m = false;
        return cVar3;
    }

    @Override // com.badlogic.gdx.utils.i
    public V j(K k, V v) {
        int iH = h(k);
        if (iH >= 0) {
            V[] vArr = this.k;
            V v2 = vArr[iH];
            vArr[iH] = v;
            return v2;
        }
        int i = -(iH + 1);
        this.j[i] = k;
        this.k[i] = v;
        this.w.a(k);
        int i2 = this.i + 1;
        this.i = i2;
        if (i2 < this.m) {
            return null;
        }
        m(this.j.length << 1);
        return null;
    }

    @Override // com.badlogic.gdx.utils.i
    public V l(K k) {
        this.w.j(k, false);
        return (V) super.l(k);
    }

    @Override // com.badlogic.gdx.utils.i
    public String n(String str, boolean z) {
        if (this.i == 0) {
            return z ? "{}" : "";
        }
        StringBuilder sb = new StringBuilder(32);
        if (z) {
            sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
        }
        bn0<K> bn0Var = this.w;
        int i = bn0Var.j;
        for (int i2 = 0; i2 < i; i2++) {
            K k = bn0Var.get(i2);
            if (i2 > 0) {
                sb.append(str);
            }
            Object obj = "(this)";
            sb.append(k == this ? "(this)" : k);
            sb.append('=');
            V vD = d(k);
            if (vD != this) {
                obj = vD;
            }
            sb.append(obj);
        }
        if (z) {
            sb.append(AbstractJsonLexerKt.END_OBJ);
        }
        return sb.toString();
    }

    @Override // com.badlogic.gdx.utils.i
    public i.e<V> o() {
        if (ef3.a) {
            return new c(this);
        }
        if (this.r == null) {
            this.r = new c(this);
            this.s = new c(this);
        }
        i.e eVar = this.r;
        if (eVar.m) {
            this.s.b();
            i.e<V> eVar2 = this.s;
            eVar2.m = true;
            this.r.m = false;
            return eVar2;
        }
        eVar.b();
        i.e<V> eVar3 = this.r;
        eVar3.m = true;
        this.s.m = false;
        return eVar3;
    }

    public V p(int i) {
        return (V) super.l(this.w.i(i));
    }

    public k(int i) {
        super(i);
        this.w = new bn0<>(i);
    }
}
