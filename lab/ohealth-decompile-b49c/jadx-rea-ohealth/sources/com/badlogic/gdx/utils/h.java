package com.badlogic.gdx.utils;

import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ef3;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class h<K> implements Iterable<b<K>> {
    public int i;
    public K[] j;
    public int[] k;
    public float l;
    public int m;
    public int n;
    public int o;
    public transient a p;
    public transient a q;

    public static class a<K> extends c<K> implements Iterable<b<K>>, Iterator<b<K>> {
        public b<K> n;

        public a(h<K> hVar) {
            super(hVar);
            this.n = new b<>();
        }

        @Override // com.badlogic.gdx.utils.h.c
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
            h<K> hVar = this.j;
            K[] kArr = hVar.j;
            b<K> bVar = this.n;
            int i = this.k;
            bVar.a = kArr[i];
            bVar.b = hVar.k[i];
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

        @Override // com.badlogic.gdx.utils.h.c, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public static class b<K> {
        public K a;
        public int b;

        public String toString() {
            return this.a + zzfjs.zzaO + this.b;
        }
    }

    public static class c<K> {
        public boolean i;
        public final h<K> j;
        public int k;
        public int l;
        public boolean m = true;

        public c(h<K> hVar) {
            this.j = hVar;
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
            h<K> hVar = this.j;
            K[] kArr = hVar.j;
            int[] iArr = hVar.k;
            int i2 = hVar.o;
            int i3 = i + 1;
            while (true) {
                int i4 = i3 & i2;
                K k = kArr[i4];
                if (k == null) {
                    break;
                }
                int iH = this.j.h(k);
                if (((i4 - iH) & i2) > ((i - iH) & i2)) {
                    kArr[i] = k;
                    iArr[i] = iArr[i4];
                    i = i4;
                }
                i3 = i4 + 1;
            }
            kArr[i] = null;
            h<K> hVar2 = this.j;
            hVar2.i--;
            if (i != this.l) {
                this.k--;
            }
            this.l = -1;
        }
    }

    public h() {
        this(51, 0.8f);
    }

    public void a(int i) {
        int iH = j.h(i, this.l);
        if (this.j.length <= iH) {
            clear();
        } else {
            this.i = 0;
            k(iH);
        }
    }

    public boolean b(K k) {
        return g(k) >= 0;
    }

    public a<K> c() {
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

    public void clear() {
        if (this.i == 0) {
            return;
        }
        this.i = 0;
        Arrays.fill(this.j, (Object) null);
    }

    public int d(K k, int i) {
        int iG = g(k);
        return iG < 0 ? i : this.k[iG];
    }

    public int e(K k, int i, int i2) {
        int iG = g(k);
        if (iG >= 0) {
            int[] iArr = this.k;
            int i3 = iArr[iG];
            iArr[iG] = i2 + i3;
            return i3;
        }
        int i4 = -(iG + 1);
        K[] kArr = this.j;
        kArr[i4] = k;
        this.k[i4] = i2 + i;
        int i5 = this.i + 1;
        this.i = i5;
        if (i5 >= this.m) {
            k(kArr.length << 1);
        }
        return i;
    }

    public boolean equals(Object obj) {
        int iD;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (hVar.i != this.i) {
            return false;
        }
        K[] kArr = this.j;
        int[] iArr = this.k;
        int length = kArr.length;
        for (int i = 0; i < length; i++) {
            K k = kArr[i];
            if (k != null && (((iD = hVar.d(k, 0)) == 0 && !hVar.b(k)) || iD != iArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public a<K> iterator() {
        return c();
    }

    public int g(K k) {
        if (k == null) {
            throw new IllegalArgumentException("key cannot be null.");
        }
        K[] kArr = this.j;
        int iH = h(k);
        while (true) {
            K k2 = kArr[iH];
            if (k2 == null) {
                return -(iH + 1);
            }
            if (k2.equals(k)) {
                return iH;
            }
            iH = (iH + 1) & this.o;
        }
    }

    public int h(K k) {
        return (int) ((k.hashCode() * (-7046029254386353131L)) >>> this.n);
    }

    public int hashCode() {
        int iHashCode = this.i;
        K[] kArr = this.j;
        int[] iArr = this.k;
        int length = kArr.length;
        for (int i = 0; i < length; i++) {
            K k = kArr[i];
            if (k != null) {
                iHashCode += k.hashCode() + iArr[i];
            }
        }
        return iHashCode;
    }

    public void i(K k, int i) {
        int iG = g(k);
        if (iG >= 0) {
            this.k[iG] = i;
            return;
        }
        int i2 = -(iG + 1);
        K[] kArr = this.j;
        kArr[i2] = k;
        this.k[i2] = i;
        int i3 = this.i + 1;
        this.i = i3;
        if (i3 >= this.m) {
            k(kArr.length << 1);
        }
    }

    public final void j(K k, int i) {
        K[] kArr = this.j;
        int iH = h(k);
        while (kArr[iH] != null) {
            iH = (iH + 1) & this.o;
        }
        kArr[iH] = k;
        this.k[iH] = i;
    }

    public final void k(int i) {
        int length = this.j.length;
        this.m = (int) (i * this.l);
        int i2 = i - 1;
        this.o = i2;
        this.n = Long.numberOfLeadingZeros(i2);
        K[] kArr = this.j;
        int[] iArr = this.k;
        this.j = (K[]) new Object[i];
        this.k = new int[i];
        if (this.i > 0) {
            for (int i3 = 0; i3 < length; i3++) {
                K k = kArr[i3];
                if (k != null) {
                    j(k, iArr[i3]);
                }
            }
        }
    }

    public final String l(String str, boolean z) {
        int i;
        if (this.i == 0) {
            return z ? "{}" : "";
        }
        StringBuilder sb = new StringBuilder(32);
        if (z) {
            sb.append(AbstractJsonLexerKt.BEGIN_OBJ);
        }
        K[] kArr = this.j;
        int[] iArr = this.k;
        int length = kArr.length;
        while (true) {
            i = length - 1;
            if (length > 0) {
                K k = kArr[i];
                if (k != null) {
                    sb.append(k);
                    sb.append('=');
                    sb.append(iArr[i]);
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
                sb.append(iArr[i2]);
            }
            i = i2;
        }
        if (z) {
            sb.append(AbstractJsonLexerKt.END_OBJ);
        }
        return sb.toString();
    }

    public String toString() {
        return l(Consistents.SPLIT_DOS, true);
    }

    public h(int i, float f) {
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
        this.k = new int[iH];
    }
}
