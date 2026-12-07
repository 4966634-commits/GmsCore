package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.h;
import com.oplus.aiunit.vision.be7;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.gtn;
import com.oplus.aiunit.vision.i0h;
import com.oplus.aiunit.vision.nka;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.pse;
import com.oplus.aiunit.vision.ptb;
import com.oplus.aiunit.vision.q1b;
import com.oplus.aiunit.vision.ra6;
import com.oplus.aiunit.vision.rx6;
import com.oplus.aiunit.vision.s0h;
import com.oplus.aiunit.vision.sa6;
import com.oplus.aiunit.vision.sha;
import com.oplus.aiunit.vision.sx6;
import com.oplus.aiunit.vision.ta6;
import com.oplus.aiunit.vision.tx6;
import com.oplus.aiunit.vision.ze8;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public class f implements rx6, ptb.a, h.a {
    public static final boolean i = Log.isLoggable("Engine", 2);
    public final sha a;
    public final tx6 b;
    public final ptb c;
    public final b d;
    public final s0h e;
    public final c f;
    public final a g;
    public final com.bumptech.glide.load.engine.a h;

    @VisibleForTesting
    public static class a {
        public final DecodeJob.e a;
        public final Pools.Pool<DecodeJob<?>> b = be7.d(150, new C0159a());
        public int c;

        /* renamed from: com.bumptech.glide.load.engine.f$a$a, reason: collision with other inner class name */
        public class C0159a implements be7.d<DecodeJob<?>> {
            public C0159a() {
            }

            @Override // com.oplus.aiunit.vision.be7.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public DecodeJob<?> create() {
                a aVar = a.this;
                return new DecodeJob<>(aVar.a, aVar.b);
            }
        }

        public a(DecodeJob.e eVar) {
            this.a = eVar;
        }

        public <R> DecodeJob<R> a(com.bumptech.glide.c cVar, Object obj, sx6 sx6Var, nka nkaVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, ta6 ta6Var, Map<Class<?>, gtn<?>> map, boolean z, boolean z2, boolean z3, npd npdVar, DecodeJob.b<R> bVar) {
            DecodeJob decodeJob = (DecodeJob) pse.d(this.b.acquire());
            int i3 = this.c;
            this.c = i3 + 1;
            return decodeJob.r(cVar, obj, sx6Var, nkaVar, i, i2, cls, cls2, priority, ta6Var, map, z, z2, z3, npdVar, bVar, i3);
        }
    }

    @VisibleForTesting
    public static class b {
        public final ze8 a;
        public final ze8 b;
        public final ze8 c;
        public final ze8 d;
        public final rx6 e;
        public final h.a f;
        public final Pools.Pool<g<?>> g = be7.d(150, new a());

        public class a implements be7.d<g<?>> {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.be7.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public g<?> create() {
                b bVar = b.this;
                return new g<>(bVar.a, bVar.b, bVar.c, bVar.d, bVar.e, bVar.f, bVar.g);
            }
        }

        public b(ze8 ze8Var, ze8 ze8Var2, ze8 ze8Var3, ze8 ze8Var4, rx6 rx6Var, h.a aVar) {
            this.a = ze8Var;
            this.b = ze8Var2;
            this.c = ze8Var3;
            this.d = ze8Var4;
            this.e = rx6Var;
            this.f = aVar;
        }

        public <R> g<R> a(nka nkaVar, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((g) pse.d(this.g.acquire())).l(nkaVar, z, z2, z3, z4);
        }
    }

    public static class c implements DecodeJob.e {
        public final ra6.a a;
        public volatile ra6 b;

        public c(ra6.a aVar) {
            this.a = aVar;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.e
        public ra6 a() {
            if (this.b == null) {
                synchronized (this) {
                    try {
                        if (this.b == null) {
                            this.b = this.a.build();
                        }
                        if (this.b == null) {
                            this.b = new sa6();
                        }
                    } finally {
                    }
                }
            }
            return this.b;
        }
    }

    public class d {
        public final g<?> a;
        public final i0h b;

        public d(i0h i0hVar, g<?> gVar) {
            this.b = i0hVar;
            this.a = gVar;
        }

        public void a() {
            synchronized (f.this) {
                this.a.r(this.b);
            }
        }
    }

    public f(ptb ptbVar, ra6.a aVar, ze8 ze8Var, ze8 ze8Var2, ze8 ze8Var3, ze8 ze8Var4, boolean z) {
        this(ptbVar, aVar, ze8Var, ze8Var2, ze8Var3, ze8Var4, null, null, null, null, null, null, z);
    }

    public static void j(String str, long j, nka nkaVar) {
        Log.v("Engine", str + " in " + q1b.a(j) + "ms, key: " + nkaVar);
    }

    @Override // com.oplus.aiunit.vision.ptb.a
    public void a(@NonNull d0h<?> d0hVar) {
        this.e.a(d0hVar, true);
    }

    @Override // com.bumptech.glide.load.engine.h.a
    public void b(nka nkaVar, h<?> hVar) {
        this.h.d(nkaVar);
        if (hVar.d()) {
            this.c.c(nkaVar, hVar);
        } else {
            this.e.a(hVar, false);
        }
    }

    @Override // com.oplus.aiunit.vision.rx6
    public synchronized void c(g<?> gVar, nka nkaVar, h<?> hVar) {
        if (hVar != null) {
            try {
                if (hVar.d()) {
                    this.h.a(nkaVar, hVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.d(nkaVar, gVar);
    }

    @Override // com.oplus.aiunit.vision.rx6
    public synchronized void d(g<?> gVar, nka nkaVar) {
        this.a.d(nkaVar, gVar);
    }

    public final h<?> e(nka nkaVar) {
        d0h<?> d0hVarE = this.c.e(nkaVar);
        if (d0hVarE == null) {
            return null;
        }
        return d0hVarE instanceof h ? (h) d0hVarE : new h<>(d0hVarE, true, true, nkaVar, this);
    }

    public <R> d f(com.bumptech.glide.c cVar, Object obj, nka nkaVar, int i2, int i3, Class<?> cls, Class<R> cls2, Priority priority, ta6 ta6Var, Map<Class<?>, gtn<?>> map, boolean z, boolean z2, npd npdVar, boolean z3, boolean z4, boolean z5, boolean z6, i0h i0hVar, Executor executor) {
        long jB = i ? q1b.b() : 0L;
        sx6 sx6VarA = this.b.a(obj, nkaVar, i2, i3, map, cls, cls2, npdVar);
        synchronized (this) {
            try {
                h<?> hVarI = i(sx6VarA, z3, jB);
                if (hVarI == null) {
                    return l(cVar, obj, nkaVar, i2, i3, cls, cls2, priority, ta6Var, map, z, z2, npdVar, z3, z4, z5, z6, i0hVar, executor, sx6VarA, jB);
                }
                i0hVar.c(hVarI, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final h<?> g(nka nkaVar) {
        h<?> hVarE = this.h.e(nkaVar);
        if (hVarE != null) {
            hVarE.b();
        }
        return hVarE;
    }

    public final h<?> h(nka nkaVar) {
        h<?> hVarE = e(nkaVar);
        if (hVarE != null) {
            hVarE.b();
            this.h.a(nkaVar, hVarE);
        }
        return hVarE;
    }

    @Nullable
    public final h<?> i(sx6 sx6Var, boolean z, long j) {
        if (!z) {
            return null;
        }
        h<?> hVarG = g(sx6Var);
        if (hVarG != null) {
            if (i) {
                j("Loaded resource from active resources", j, sx6Var);
            }
            return hVarG;
        }
        h<?> hVarH = h(sx6Var);
        if (hVarH == null) {
            return null;
        }
        if (i) {
            j("Loaded resource from cache", j, sx6Var);
        }
        return hVarH;
    }

    public void k(d0h<?> d0hVar) {
        if (!(d0hVar instanceof h)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((h) d0hVar).e();
    }

    public final <R> d l(com.bumptech.glide.c cVar, Object obj, nka nkaVar, int i2, int i3, Class<?> cls, Class<R> cls2, Priority priority, ta6 ta6Var, Map<Class<?>, gtn<?>> map, boolean z, boolean z2, npd npdVar, boolean z3, boolean z4, boolean z5, boolean z6, i0h i0hVar, Executor executor, sx6 sx6Var, long j) {
        g<?> gVarA = this.a.a(sx6Var, z6);
        if (gVarA != null) {
            gVarA.a(i0hVar, executor);
            if (i) {
                j("Added to existing load", j, sx6Var);
            }
            return new d(i0hVar, gVarA);
        }
        g<R> gVarA2 = this.d.a(sx6Var, z3, z4, z5, z6);
        DecodeJob<R> decodeJobA = this.g.a(cVar, obj, sx6Var, nkaVar, i2, i3, cls, cls2, priority, ta6Var, map, z, z2, z6, npdVar, gVarA2);
        this.a.c(sx6Var, gVarA2);
        gVarA2.a(i0hVar, executor);
        gVarA2.s(decodeJobA);
        if (i) {
            j("Started new load", j, sx6Var);
        }
        return new d(i0hVar, gVarA2);
    }

    @VisibleForTesting
    public f(ptb ptbVar, ra6.a aVar, ze8 ze8Var, ze8 ze8Var2, ze8 ze8Var3, ze8 ze8Var4, sha shaVar, tx6 tx6Var, com.bumptech.glide.load.engine.a aVar2, b bVar, a aVar3, s0h s0hVar, boolean z) {
        this.c = ptbVar;
        c cVar = new c(aVar);
        this.f = cVar;
        com.bumptech.glide.load.engine.a aVar4 = aVar2 == null ? new com.bumptech.glide.load.engine.a(z) : aVar2;
        this.h = aVar4;
        aVar4.f(this);
        this.b = tx6Var == null ? new tx6() : tx6Var;
        this.a = shaVar == null ? new sha() : shaVar;
        this.d = bVar == null ? new b(ze8Var, ze8Var2, ze8Var3, ze8Var4, this, this) : bVar;
        this.g = aVar3 == null ? new a(cVar) : aVar3;
        this.e = s0hVar == null ? new s0h() : s0hVar;
        ptbVar.d(this);
    }
}
