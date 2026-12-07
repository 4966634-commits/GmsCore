package com.badlogic.gdx.utils;

import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.ef3;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import okhttp3.HttpUrl;

/* loaded from: classes9.dex */
public class f<V> implements Iterable<b<V>> {
    public int i;
    public long[] j;
    public V[] k;
    public V l;
    public boolean m;
    public final float n;
    public int o;
    public int p;
    public int q;
    public transient a r;
    public transient a s;

    public static class a<V> extends c<V> implements Iterable<b<V>>, Iterator<b<V>> {
        public final b<V> n;

        public a(f fVar) {
            super(fVar);
            this.n = new b<>();
        }

        @Override // com.badlogic.gdx.utils.f.c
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
            f<V> fVar = this.j;
            long[] jArr = fVar.j;
            int i = this.k;
            if (i == -1) {
                b<V> bVar = this.n;
                bVar.a = 0L;
                bVar.b = fVar.l;
            } else {
                b<V> bVar2 = this.n;
                bVar2.a = jArr[i];
                bVar2.b = fVar.k[i];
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

        @Override // com.badlogic.gdx.utils.f.c, java.util.Iterator
        public /* bridge */ /* synthetic */ void remove() {
            super.remove();
        }
    }

    public static class b<V> {
        public long a;
        public V b;

        public String toString() {
            return this.a + zzfjs.zzaO + this.b;
        }
    }

    public static class c<V> {
        public boolean i;
        public final f<V> j;
        public int k;
        public int l;
        public boolean m = true;

        public c(f<V> fVar) {
            this.j = fVar;
            b();
        }

        public void a() {
            int i;
            long[] jArr = this.j.j;
            int length = jArr.length;
            do {
                i = this.k + 1;
                this.k = i;
                if (i >= length) {
                    this.i = false;
                    return;
                }
            } while (jArr[i] == 0);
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
                f<V> fVar = this.j;
                if (fVar.m) {
                    fVar.m = false;
                    fVar.l = null;
                } else {
                    if (i < 0) {
                        throw new IllegalStateException("next must be called before remove.");
                    }
                    f<V> fVar2 = this.j;
                    long[] jArr = fVar2.j;
                    V[] vArr = fVar2.k;
                    int i2 = fVar2.q;
                    int i3 = i + 1;
                    while (true) {
                        int i4 = i3 & i2;
                        long j = jArr[i4];
                        if (j == 0) {
                            break;
                        }
                        int iE = this.j.e(j);
                        if (((i4 - iE) & i2) > ((i - iE) & i2)) {
                            jArr[i] = j;
                            vArr[i] = vArr[i4];
                            i = i4;
                        }
                        i3 = i4 + 1;
                    }
                    jArr[i] = 0;
                    vArr[i] = null;
                    if (i != this.l) {
                        this.k--;
                    }
                }
            }
            this.l = -2;
            f<V> fVar3 = this.j;
            fVar3.i--;
        }
    }

    public f() {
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

    public V b(long j) {
        if (j == 0) {
            if (this.m) {
                return this.l;
            }
            return null;
        }
        int iD = d(j);
        if (iD >= 0) {
            return this.k[iD];
        }
        return null;
    }

    public V c(long j, V v) {
        if (j != 0) {
            int iD = d(j);
            if (iD >= 0) {
                return this.k[iD];
            }
        } else if (this.m) {
            return this.l;
        }
        return v;
    }

    public final int d(long j) {
        long[] jArr = this.j;
        int iE = e(j);
        while (true) {
            long j2 = jArr[iE];
            if (j2 == 0) {
                return -(iE + 1);
            }
            if (j2 == j) {
                return iE;
            }
            iE = (iE + 1) & this.q;
        }
    }

    public int e(long j) {
        return (int) (((j ^ (j >>> 32)) * (-7046029254386353131L)) >>> this.p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (fVar.i != this.i) {
            return false;
        }
        boolean z = fVar.m;
        boolean z2 = this.m;
        if (z != z2) {
            return false;
        }
        if (z2) {
            V v = fVar.l;
            if (v == null) {
                if (this.l != null) {
                    return false;
                }
            } else if (!v.equals(this.l)) {
                return false;
            }
        }
        long[] jArr = this.j;
        V[] vArr = this.k;
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            long j = jArr[i];
            if (j != 0) {
                V v2 = vArr[i];
                if (v2 == null) {
                    if (fVar.c(j, i.v) != null) {
                        return false;
                    }
                } else if (!v2.equals(fVar.b(j))) {
                    return false;
                }
            }
        }
        return true;
    }

    public V f(long j, V v) {
        if (j == 0) {
            V v2 = this.l;
            this.l = v;
            if (!this.m) {
                this.m = true;
                this.i++;
            }
            return v2;
        }
        int iD = d(j);
        if (iD >= 0) {
            V[] vArr = this.k;
            V v3 = vArr[iD];
            vArr[iD] = v;
            return v3;
        }
        int i = -(iD + 1);
        long[] jArr = this.j;
        jArr[i] = j;
        this.k[i] = v;
        int i2 = this.i + 1;
        this.i = i2;
        if (i2 < this.o) {
            return null;
        }
        i(jArr.length << 1);
        return null;
    }

    public final void g(long j, V v) {
        long[] jArr = this.j;
        int iE = e(j);
        while (jArr[iE] != 0) {
            iE = (iE + 1) & this.q;
        }
        jArr[iE] = j;
        this.k[iE] = v;
    }

    public V h(long j) {
        if (j == 0) {
            if (!this.m) {
                return null;
            }
            this.m = false;
            V v = this.l;
            this.l = null;
            this.i--;
            return v;
        }
        int iD = d(j);
        if (iD < 0) {
            return null;
        }
        long[] jArr = this.j;
        V[] vArr = this.k;
        V v2 = vArr[iD];
        int i = this.q;
        int i2 = iD + 1;
        while (true) {
            int i3 = i2 & i;
            long j2 = jArr[i3];
            if (j2 == 0) {
                jArr[iD] = 0;
                vArr[iD] = null;
                this.i--;
                return v2;
            }
            int iE = e(j2);
            if (((i3 - iE) & i) > ((iD - iE) & i)) {
                jArr[iD] = j2;
                vArr[iD] = vArr[i3];
                iD = i3;
            }
            i2 = i3 + 1;
        }
    }

    public int hashCode() {
        V v;
        int iHashCode = this.i;
        if (this.m && (v = this.l) != null) {
            iHashCode += v.hashCode();
        }
        long[] jArr = this.j;
        V[] vArr = this.k;
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            long j = jArr[i];
            if (j != 0) {
                iHashCode = (int) (iHashCode + (j * 31));
                V v2 = vArr[i];
                if (v2 != null) {
                    iHashCode += v2.hashCode();
                }
            }
        }
        return iHashCode;
    }

    public final void i(int i) {
        int length = this.j.length;
        this.o = (int) (i * this.n);
        int i2 = i - 1;
        this.q = i2;
        this.p = Long.numberOfLeadingZeros(i2);
        long[] jArr = this.j;
        V[] vArr = this.k;
        this.j = new long[i];
        this.k = (V[]) new Object[i];
        if (this.i > 0) {
            for (int i3 = 0; i3 < length; i3++) {
                long j = jArr[i3];
                if (j != 0) {
                    g(j, vArr[i3]);
                }
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<b<V>> iterator() {
        return a();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0042 -> B:16:0x0043). Please report as a decompilation issue!!! */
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
        long[] jArr = this.j;
        V[] vArr = this.k;
        int length = jArr.length;
        if (this.m) {
            sb.append("0=");
            sb.append(this.l);
            i = length - 1;
            if (length > 0) {
                long j = jArr[i];
                if (j != 0) {
                    sb.append(Consistents.SPLIT_DOS);
                    sb.append(j);
                    sb.append('=');
                    sb.append(vArr[i]);
                }
                length = i;
                i = length - 1;
                if (length > 0) {
                    sb.append(AbstractJsonLexerKt.END_LIST);
                    return sb.toString();
                }
            }
        } else {
            while (true) {
                i = length - 1;
                if (length <= 0) {
                    break;
                }
                long j2 = jArr[i];
                if (j2 != 0) {
                    sb.append(j2);
                    sb.append('=');
                    sb.append(vArr[i]);
                    break;
                }
                length = i;
            }
            length = i;
            i = length - 1;
            if (length > 0) {
            }
        }
    }

    public f(int i) {
        this(i, 0.8f);
    }

    public f(int i, float f) {
        if (f > 0.0f && f < 1.0f) {
            this.n = f;
            int iH = j.h(i, f);
            this.o = (int) (iH * f);
            int i2 = iH - 1;
            this.q = i2;
            this.p = Long.numberOfLeadingZeros(i2);
            this.j = new long[iH];
            this.k = (V[]) new Object[iH];
            return;
        }
        throw new IllegalArgumentException("loadFactor must be > 0 and < 1: " + f);
    }
}
