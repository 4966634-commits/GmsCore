package com.badlogic.gdx.utils;

import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ef3;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;

/* loaded from: classes9.dex */
public class c<V> implements Iterable<b<V>> {
    public int i;
    public int[] j;
    public V[] k;
    public V l;
    public boolean m;
    public final float n;
    public int o;
    public int p;
    public int q;
    public transient a r;
    public transient a s;

    public static class a<V> extends C0150c<V> implements Iterable<b<V>>, Iterator<b<V>> {
        public final b<V> n;

        public a(c cVar) {
            super(cVar);
            this.n = new b<>();
        }

        @Override // com.badlogic.gdx.utils.c.C0150c
        public /* bridge */ /* synthetic */ void b() {
            super.b();
        }

        @Override // java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public b<V> next() {
            if (!this.i) {
                throw new NoSuchElementException();
            }
            if (!this.m) {
                throw new GdxRuntimeException("#iterator() cannot be used nested.");
            }
            c<V> cVar = this.j;
            int[] iArr = cVar.j;
            int i = this.k;
            if (i == -1) {
                b<V> bVar = this.n;
                bVar.a = 0;
                bVar.b = cVar.l;
            } else {
                b<V> bVar2 = this.n;
                bVar2.a = iArr[i];
                bVar2.b = cVar.k[i];
            }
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

        @Override // java.lang.Iterable
        public Iterator<b<V>> iterator() {
            return this;
        }

        @Override // com.badlogic.gdx.utils.c.C0150c, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public static class b<V> {
        public int a;
        public V b;

        public String toString() {
            return this.a + zzfjs.zzaO + this.b;
        }
    }

    /* renamed from: com.badlogic.gdx.utils.c$c, reason: collision with other inner class name */
    public static class C0150c<V> {
        public boolean i;
        public final c<V> j;
        public int k;
        public int l;
        public boolean m = true;

        public C0150c(c<V> cVar) {
            this.j = cVar;
            b();
        }

        public void a() {
            int i;
            int[] iArr = this.j.j;
            int length = iArr.length;
            do {
                i = this.k + 1;
                this.k = i;
                if (i >= length) {
                    this.i = false;
                    return;
                }
            } while (iArr[i] == 0);
            this.i = true;
        }

        public void b() {
            this.l = -2;
            this.k = -1;
            if (this.j.m) {
                this.i = true;
            } else {
                a();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void remove() {
            int i = this.l;
            if (i == -1) {
                c<V> cVar = this.j;
                if (cVar.m) {
                    cVar.m = false;
                    cVar.l = null;
                } else {
                    if (i < 0) {
                        throw new IllegalStateException("next must be called before remove.");
                    }
                    c<V> cVar2 = this.j;
                    int[] iArr = cVar2.j;
                    V[] vArr = cVar2.k;
                    int i2 = cVar2.q;
                    int i3 = i + 1;
                    while (true) {
                        int i4 = i3 & i2;
                        int i5 = iArr[i4];
                        if (i5 == 0) {
                            break;
                        }
                        int iD = this.j.d(i5);
                        if (((i4 - iD) & i2) > ((i - iD) & i2)) {
                            iArr[i] = i5;
                            vArr[i] = vArr[i4];
                            i = i4;
                        }
                        i3 = i4 + 1;
                    }
                    iArr[i] = 0;
                    vArr[i] = null;
                    if (i != this.l) {
                        this.k--;
                    }
                }
            }
            this.l = -2;
            c<V> cVar3 = this.j;
            cVar3.i--;
        }
    }

    public c() {
        this(51, 0.8f);
    }

    public a<V> a() {
        if (ef3.a) {
            return new a<>(this);
        }
        if (this.r == null) {
            this.r = new a(this);
            this.s = new a(this);
        }
        a aVar = this.r;
        if (aVar.m) {
            this.s.b();
            a<V> aVar2 = this.s;
            aVar2.m = true;
            this.r.m = false;
            return aVar2;
        }
        aVar.b();
        a<V> aVar3 = this.r;
        aVar3.m = true;
        this.s.m = false;
        return aVar3;
    }

    public V b(int i, V v) {
        if (i != 0) {
            int iC = c(i);
            if (iC >= 0) {
                return this.k[iC];
            }
        } else if (this.m) {
            return this.l;
        }
        return v;
    }

    public final int c(int i) {
        int[] iArr = this.j;
        int iD = d(i);
        while (true) {
            int i2 = iArr[iD];
            if (i2 == 0) {
                return -(iD + 1);
            }
            if (i2 == i) {
                return iD;
            }
            iD = (iD + 1) & this.q;
        }
    }

    public int d(int i) {
        return (int) ((i * (-7046029254386353131L)) >>> this.p);
    }

    public V e(int i, V v) {
        if (i == 0) {
            V v2 = this.l;
            this.l = v;
            if (!this.m) {
                this.m = true;
                this.i++;
            }
            return v2;
        }
        int iC = c(i);
        if (iC >= 0) {
            V[] vArr = this.k;
            V v3 = vArr[iC];
            vArr[iC] = v;
            return v3;
        }
        int i2 = -(iC + 1);
        int[] iArr = this.j;
        iArr[i2] = i;
        this.k[i2] = v;
        int i3 = this.i + 1;
        this.i = i3;
        if (i3 < this.o) {
            return null;
        }
        g(iArr.length << 1);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (cVar.i != this.i) {
            return false;
        }
        boolean z = cVar.m;
        boolean z2 = this.m;
        if (z != z2) {
            return false;
        }
        if (z2) {
            V v = cVar.l;
            if (v == null) {
                if (this.l != null) {
                    return false;
                }
            } else if (!v.equals(this.l)) {
                return false;
            }
        }
        int[] iArr = this.j;
        V[] vArr = this.k;
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                V v2 = vArr[i];
                if (v2 == null) {
                    if (cVar.b(i2, i.v) != null) {
                        return false;
                    }
                } else if (!v2.equals(cVar.get(i2))) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void f(int i, V v) {
        int[] iArr = this.j;
        int iD = d(i);
        while (iArr[iD] != 0) {
            iD = (iD + 1) & this.q;
        }
        iArr[iD] = i;
        this.k[iD] = v;
    }

    public final void g(int i) {
        int length = this.j.length;
        this.o = (int) (i * this.n);
        int i2 = i - 1;
        this.q = i2;
        this.p = Long.numberOfLeadingZeros(i2);
        int[] iArr = this.j;
        V[] vArr = this.k;
        this.j = new int[i];
        this.k = (V[]) new Object[i];
        if (this.i > 0) {
            for (int i3 = 0; i3 < length; i3++) {
                int i4 = iArr[i3];
                if (i4 != 0) {
                    f(i4, vArr[i3]);
                }
            }
        }
    }

    public V get(int i) {
        if (i == 0) {
            if (this.m) {
                return this.l;
            }
            return null;
        }
        int iC = c(i);
        if (iC >= 0) {
            return this.k[iC];
        }
        return null;
    }

    public int hashCode() {
        V v;
        int iHashCode = this.i;
        if (this.m && (v = this.l) != null) {
            iHashCode += v.hashCode();
        }
        int[] iArr = this.j;
        V[] vArr = this.k;
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                iHashCode += i2 * 31;
                V v2 = vArr[i];
                if (v2 != null) {
                    iHashCode += v2.hashCode();
                }
            }
        }
        return iHashCode;
    }

    @Override // java.lang.Iterable
    public Iterator<b<V>> iterator() {
        return a();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x003e -> B:16:0x003f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        int i;
        if (this.i == 0) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        StringBuilder sb = new StringBuilder(32);
        sb.append(AbstractJsonLexerKt.BEGIN_LIST);
        int[] iArr = this.j;
        V[] vArr = this.k;
        int length = iArr.length;
        if (this.m) {
            sb.append("0=");
            sb.append(this.l);
            i = length - 1;
            if (length <= 0) {
                sb.append(AbstractJsonLexerKt.END_LIST);
                return sb.toString();
            }
            int i2 = iArr[i];
            if (i2 != 0) {
                sb.append(Consistents.SPLIT_DOS);
                sb.append(i2);
                sb.append('=');
                sb.append(vArr[i]);
            }
            length = i;
            i = length - 1;
            if (length <= 0) {
            }
        } else {
            while (true) {
                i = length - 1;
                if (length > 0) {
                    int i3 = iArr[i];
                    if (i3 != 0) {
                        sb.append(i3);
                        sb.append('=');
                        sb.append(vArr[i]);
                        break;
                    }
                    length = i;
                } else {
                    break;
                }
            }
            length = i;
            i = length - 1;
            if (length <= 0) {
            }
        }
    }

    public c(int i, float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + f);
        }
        this.n = f;
        int iH = j.h(i, f);
        this.o = (int) (iH * f);
        int i2 = iH - 1;
        this.q = i2;
        this.p = Long.numberOfLeadingZeros(i2);
        this.j = new int[iH];
        this.k = (V[]) new Object[iH];
    }
}
