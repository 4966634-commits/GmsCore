package com.google.common.cache;

import com.google.common.base.Equivalence;
import com.google.common.base.Suppliers;
import com.google.common.base.a;
import com.google.common.cache.LocalCache;
import com.oplus.aiunit.vision.chp;
import com.oplus.aiunit.vision.gk2;
import com.oplus.aiunit.vision.hxl;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.jwg;
import com.oplus.aiunit.vision.nn0;
import com.oplus.aiunit.vision.ocn;
import com.oplus.aiunit.vision.pk2;
import com.oplus.aiunit.vision.q7;
import com.oplus.aiunit.vision.r7;
import com.oplus.aiunit.vision.vxa;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes4.dex */
public final class CacheBuilder<K, V> {
    public static final hxl<? extends r7> q = Suppliers.b(new a());
    public static final pk2 r = new pk2(0, 0, 0, 0, 0, 0);
    public static final hxl<r7> s = new b();
    public static final ocn t = new c();
    public chp<? super K, ? super V> f;
    public LocalCache.Strength g;
    public LocalCache.Strength h;
    public Equivalence<Object> l;
    public Equivalence<Object> m;
    public jwg<? super K, ? super V> n;
    public ocn o;
    public boolean a = true;
    public int b = -1;
    public int c = -1;
    public long d = -1;
    public long e = -1;
    public long i = -1;
    public long j = -1;
    public long k = -1;
    public hxl<? extends r7> p = q;

    public enum NullListener implements jwg<Object, Object> {
        INSTANCE;

        @Override // com.oplus.aiunit.vision.jwg
        public void onRemoval(RemovalNotification<Object, Object> removalNotification) {
        }
    }

    public enum OneWeigher implements chp<Object, Object> {
        INSTANCE;

        @Override // com.oplus.aiunit.vision.chp
        public int weigh(Object obj, Object obj2) {
            return 1;
        }
    }

    public class a implements r7 {
        @Override // com.oplus.aiunit.vision.r7
        public void a(int i) {
        }

        @Override // com.oplus.aiunit.vision.r7
        public void b() {
        }

        @Override // com.oplus.aiunit.vision.r7
        public void c(long j) {
        }

        @Override // com.oplus.aiunit.vision.r7
        public void d(int i) {
        }

        @Override // com.oplus.aiunit.vision.r7
        public void e(long j) {
        }

        @Override // com.oplus.aiunit.vision.r7
        public pk2 f() {
            return CacheBuilder.r;
        }
    }

    public class b implements hxl<r7> {
        @Override // com.oplus.aiunit.vision.hxl
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public r7 get() {
            return new q7();
        }
    }

    public class c extends ocn {
        @Override // com.oplus.aiunit.vision.ocn
        public long a() {
            return 0L;
        }
    }

    public static final class d {
        public static final Logger a = Logger.getLogger(CacheBuilder.class.getName());
    }

    public static CacheBuilder<Object, Object> y() {
        return new CacheBuilder<>();
    }

    public CacheBuilder<K, V> A(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.g;
        jse.C(strength2 == null, "Key strength was already set to %s", strength2);
        this.g = (LocalCache.Strength) jse.s(strength);
        return this;
    }

    public CacheBuilder<K, V> B(LocalCache.Strength strength) {
        LocalCache.Strength strength2 = this.h;
        jse.C(strength2 == null, "Value strength was already set to %s", strength2);
        this.h = (LocalCache.Strength) jse.s(strength);
        return this;
    }

    public CacheBuilder<K, V> C(ocn ocnVar) {
        jse.y(this.o == null);
        this.o = (ocn) jse.s(ocnVar);
        return this;
    }

    public CacheBuilder<K, V> D(Equivalence<Object> equivalence) {
        Equivalence<Object> equivalence2 = this.m;
        jse.C(equivalence2 == null, "value equivalence was already set to %s", equivalence2);
        this.m = (Equivalence) jse.s(equivalence);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K1 extends K, V1 extends V> CacheBuilder<K1, V1> E(chp<? super K1, ? super V1> chpVar) {
        jse.y(this.f == null);
        if (this.a) {
            long j = this.d;
            jse.B(j == -1, "weigher can not be combined with maximum size (%s provided)", j);
        }
        this.f = (chp) jse.s(chpVar);
        return this;
    }

    public <K1 extends K, V1 extends V> gk2<K1, V1> a() {
        d();
        c();
        return new LocalCache.LocalManualCache(this);
    }

    public <K1 extends K, V1 extends V> vxa<K1, V1> b(CacheLoader<? super K1, V1> cacheLoader) {
        d();
        return new LocalCache.LocalLoadingCache(this, cacheLoader);
    }

    public final void c() {
        jse.z(this.k == -1, "refreshAfterWrite requires a LoadingCache");
    }

    public final void d() {
        if (this.f == null) {
            jse.z(this.e == -1, "maximumWeight requires weigher");
        } else if (this.a) {
            jse.z(this.e != -1, "weigher requires maximumWeight");
        } else if (this.e == -1) {
            d.a.log(Level.WARNING, "ignoring weigher specified without maximumWeight");
        }
    }

    public CacheBuilder<K, V> e(int i) {
        int i2 = this.c;
        jse.A(i2 == -1, "concurrency level was already set to %s", i2);
        jse.d(i > 0);
        this.c = i;
        return this;
    }

    public CacheBuilder<K, V> f(long j, TimeUnit timeUnit) {
        long j2 = this.j;
        jse.B(j2 == -1, "expireAfterAccess was already set to %s ns", j2);
        jse.l(j >= 0, "duration cannot be negative: %s %s", j, timeUnit);
        this.j = timeUnit.toNanos(j);
        return this;
    }

    public CacheBuilder<K, V> g(long j, TimeUnit timeUnit) {
        long j2 = this.i;
        jse.B(j2 == -1, "expireAfterWrite was already set to %s ns", j2);
        jse.l(j >= 0, "duration cannot be negative: %s %s", j, timeUnit);
        this.i = timeUnit.toNanos(j);
        return this;
    }

    public int h() {
        int i = this.c;
        if (i == -1) {
            return 4;
        }
        return i;
    }

    public long i() {
        long j = this.j;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    public long j() {
        long j = this.i;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    public int k() {
        int i = this.b;
        if (i == -1) {
            return 16;
        }
        return i;
    }

    public Equivalence<Object> l() {
        return (Equivalence) com.google.common.base.a.a(this.l, m().defaultEquivalence());
    }

    public LocalCache.Strength m() {
        return (LocalCache.Strength) com.google.common.base.a.a(this.g, LocalCache.Strength.STRONG);
    }

    public long n() {
        if (this.i == 0 || this.j == 0) {
            return 0L;
        }
        return this.f == null ? this.d : this.e;
    }

    public long o() {
        long j = this.k;
        if (j == -1) {
            return 0L;
        }
        return j;
    }

    public <K1 extends K, V1 extends V> jwg<K1, V1> p() {
        return (jwg) com.google.common.base.a.a(this.n, NullListener.INSTANCE);
    }

    public hxl<? extends r7> q() {
        return this.p;
    }

    public ocn r(boolean z) {
        ocn ocnVar = this.o;
        return ocnVar != null ? ocnVar : z ? ocn.b() : t;
    }

    public Equivalence<Object> s() {
        return (Equivalence) com.google.common.base.a.a(this.m, t().defaultEquivalence());
    }

    public LocalCache.Strength t() {
        return (LocalCache.Strength) com.google.common.base.a.a(this.h, LocalCache.Strength.STRONG);
    }

    public String toString() {
        a.b bVarC = com.google.common.base.a.c(this);
        int i = this.b;
        if (i != -1) {
            bVarC.b("initialCapacity", i);
        }
        int i2 = this.c;
        if (i2 != -1) {
            bVarC.b("concurrencyLevel", i2);
        }
        long j = this.d;
        if (j != -1) {
            bVarC.c("maximumSize", j);
        }
        long j2 = this.e;
        if (j2 != -1) {
            bVarC.c("maximumWeight", j2);
        }
        if (this.i != -1) {
            bVarC.d("expireAfterWrite", this.i + "ns");
        }
        if (this.j != -1) {
            bVarC.d("expireAfterAccess", this.j + "ns");
        }
        LocalCache.Strength strength = this.g;
        if (strength != null) {
            bVarC.d("keyStrength", nn0.e(strength.toString()));
        }
        LocalCache.Strength strength2 = this.h;
        if (strength2 != null) {
            bVarC.d("valueStrength", nn0.e(strength2.toString()));
        }
        if (this.l != null) {
            bVarC.k("keyEquivalence");
        }
        if (this.m != null) {
            bVarC.k("valueEquivalence");
        }
        if (this.n != null) {
            bVarC.k("removalListener");
        }
        return bVarC.toString();
    }

    public <K1 extends K, V1 extends V> chp<K1, V1> u() {
        return (chp) com.google.common.base.a.a(this.f, OneWeigher.INSTANCE);
    }

    public CacheBuilder<K, V> v(Equivalence<Object> equivalence) {
        Equivalence<Object> equivalence2 = this.l;
        jse.C(equivalence2 == null, "key equivalence was already set to %s", equivalence2);
        this.l = (Equivalence) jse.s(equivalence);
        return this;
    }

    public CacheBuilder<K, V> w(long j) {
        long j2 = this.d;
        jse.B(j2 == -1, "maximum size was already set to %s", j2);
        long j3 = this.e;
        jse.B(j3 == -1, "maximum weight was already set to %s", j3);
        jse.z(this.f == null, "maximum size can not be combined with weigher");
        jse.e(j >= 0, "maximum size must not be negative");
        this.d = j;
        return this;
    }

    public CacheBuilder<K, V> x(long j) {
        long j2 = this.e;
        jse.B(j2 == -1, "maximum weight was already set to %s", j2);
        long j3 = this.d;
        jse.B(j3 == -1, "maximum size was already set to %s", j3);
        jse.e(j >= 0, "maximum weight must not be negative");
        this.e = j;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K1 extends K, V1 extends V> CacheBuilder<K1, V1> z(jwg<? super K1, ? super V1> jwgVar) {
        jse.y(this.n == null);
        this.n = (jwg) jse.s(jwgVar);
        return this;
    }
}
