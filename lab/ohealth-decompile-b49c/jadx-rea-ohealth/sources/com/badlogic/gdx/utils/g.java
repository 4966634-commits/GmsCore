package com.badlogic.gdx.utils;

import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ef3;
import com.oplus.aiunit.vision.g3d;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class g<K> implements Iterable<b<K>> {
    public int i;
    public K[] j;
    public float[] k;
    public float l;
    public int m;
    public int n;
    public int o;
    public transient a p;
    public transient a q;

    public static class a<K> extends c<K> implements Iterable<b<K>>, Iterator<b<K>> {
        public b<K> n;

        public a(g<K> gVar) {
            super(gVar);
            this.n = new b<>();
        }

        @Override // com.badlogic.gdx.utils.g.c
        public /* bridge */ /* synthetic */ void b() {
            super.b();
        }

        @Override // java.lang.Iterable
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a<K> iterator() {
            return this;
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public b<K> next() {
            if (!this.i) {
                throw new NoSuchElementException();
            }
            if (!this.m) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            g<K> gVar = this.j;
            K[] kArr = gVar.j;
            b<K> bVar = this.n;
            int i = this.k;
            bVar.a = kArr[i];
            bVar.b = gVar.k[i];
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

        @Override // com.badlogic.gdx.utils.g.c, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public static class b<K> {
        public K a;
        public float b;

        public String toString() {
            return this.a + zzfjs.zzaO + this.b;
        }
    }

    public static class c<K> {
        public boolean i;
        public final g<K> j;
        public int k;
        public int l;
        public boolean m = true;

        public c(g<K> gVar) {
            this.j = gVar;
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
            g<K> gVar = this.j;
            K[] kArr = gVar.j;
            float[] fArr = gVar.k;
            int i2 = gVar.o;
            int i3 = i + 1;
            while (true) {
                int i4 = i3 & i2;
                K k = kArr[i4];
                if (k == null) {
                    break;
                }
                int iF = this.j.f(k);
                if (((i4 - iF) & i2) > ((i - iF) & i2)) {
                    kArr[i] = k;
                    fArr[i] = fArr[i4];
                    i = i4;
                }
                i3 = i4 + 1;
            }
            kArr[i] = null;
            g<K> gVar2 = this.j;
            gVar2.i--;
            if (i != this.l) {
                this.k--;
            }
            this.l = -1;
        }
    }

    public g() {
        this(51, 0.8f);
    }

    public boolean a(K k) {
        return e(k) >= 0;
    }

    public a<K> b() {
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
            a<K> aVar2 = this.q;
            aVar2.m = true;
            this.p.m = false;
            return aVar2;
        }
        aVar.b();
        a<K> aVar3 = this.p;
        aVar3.m = true;
        this.q.m = false;
        return aVar3;
    }

    public float c(K k, float f) {
        int iE = e(k);
        return iE < 0 ? f : this.k[iE];
    }

    @Override // java.lang.Iterable
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public a<K> iterator() {
        return b();
    }

    public int e(K k) {
        if (k == null) {
            throw new IllegalArgumentException("key cannot be null.");
        }
        K[] kArr = this.j;
        int iF = f(k);
        while (true) {
            K k2 = kArr[iF];
            if (k2 == null) {
                return -(iF + 1);
            }
            if (k2.equals(k)) {
                return iF;
            }
            iF = (iF + 1) & this.o;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (gVar.i != this.i) {
            return false;
        }
        K[] kArr = this.j;
        float[] fArr = this.k;
        int length = kArr.length;
        for (int i = 0; i < length; i++) {
            K k = kArr[i];
            if (k != null) {
                float fC = gVar.c(k, 0.0f);
                if ((fC == 0.0f && !gVar.a(k)) || fC != fArr[i]) {
                    return false;
                }
            }
        }
        return true;
    }

    public int f(K k) {
        return (int) ((k.hashCode() * (-7046029254386353131L)) >>> this.n);
    }

    public void g(K k, float f) {
        int iE = e(k);
        if (iE >= 0) {
            this.k[iE] = f;
            return;
        }
        int i = -(iE + 1);
        K[] kArr = this.j;
        kArr[i] = k;
        this.k[i] = f;
        int i2 = this.i + 1;
        this.i = i2;
        if (i2 >= this.m) {
            i(kArr.length << 1);
        }
    }

    public final void h(K k, float f) {
        K[] kArr = this.j;
        int iF = f(k);
        while (kArr[iF] != null) {
            iF = (iF + 1) & this.o;
        }
        kArr[iF] = k;
        this.k[iF] = f;
    }

    public int hashCode() {
        int iHashCode = this.i;
        K[] kArr = this.j;
        float[] fArr = this.k;
        int length = kArr.length;
        for (int i = 0; i < length; i++) {
            K k = kArr[i];
            if (k != null) {
                iHashCode += k.hashCode() + g3d.b(fArr[i]);
            }
        }
        return iHashCode;
    }

    public final void i(int i) {
        int length = this.j.length;
        this.m = (int) (i * this.l);
        int i2 = i - 1;
        this.o = i2;
        this.n = Long.numberOfLeadingZeros(i2);
        K[] kArr = this.j;
        float[] fArr = this.k;
        this.j = (K[]) new Object[i];
        this.k = new float[i];
        if (this.i > 0) {
            for (int i3 = 0; i3 < length; i3++) {
                K k = kArr[i3];
                if (k != null) {
                    h(k, fArr[i3]);
                }
            }
        }
    }

    public final String j(String str, boolean z) {
        int i;
        if (this.i == 0) {
            return z ? "{}" : "";
        }
        StringBuilder sb = new StringBuilder(32);
        if (z) {
            sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
        }
        K[] kArr = this.j;
        float[] fArr = this.k;
        int length = kArr.length;
        while (true) {
            i = length - 1;
            if (length > 0) {
                K k = kArr[i];
                if (k != null) {
                    sb.append(k);
                    sb.append('=');
                    sb.append(fArr[i]);
                    break;
                }
                length = i;
            } else {
                break;
            }
        }
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                break;
            }
            K k2 = kArr[i2];
            if (k2 != null) {
                sb.append(str);
                sb.append(k2);
                sb.append('=');
                sb.append(fArr[i2]);
            }
            i = i2;
        }
        if (z) {
            sb.append(AbstractJsonLexerKt.END_OBJ);
        }
        return sb.toString();
    }

    public String toString() {
        return j(Consistents.SPLIT_DOS, true);
    }

    public g(int i, float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + f);
        }
        this.l = f;
        int iH = j.h(i, f);
        this.m = (int) (iH * f);
        int i2 = iH - 1;
        this.o = i2;
        this.n = Long.numberOfLeadingZeros(i2);
        this.j = (K[]) new Object[iH];
        this.k = new float[iH];
    }
}
