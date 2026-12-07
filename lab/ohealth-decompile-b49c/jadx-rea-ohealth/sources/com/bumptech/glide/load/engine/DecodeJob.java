package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.util.Pools;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.c;
import com.bumptech.glide.load.engine.e;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.be7;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.epd;
import com.oplus.aiunit.vision.ff8;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.gtn;
import com.oplus.aiunit.vision.h0h;
import com.oplus.aiunit.vision.nka;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.o0b;
import com.oplus.aiunit.vision.o0h;
import com.oplus.aiunit.vision.q1b;
import com.oplus.aiunit.vision.ra6;
import com.oplus.aiunit.vision.sv4;
import com.oplus.aiunit.vision.sx6;
import com.oplus.aiunit.vision.ta6;
import com.oplus.aiunit.vision.tv4;
import com.oplus.aiunit.vision.x5l;
import com.oplus.aiunit.vision.x6a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public class DecodeJob<R> implements c.a, Runnable, Comparable<DecodeJob<?>>, be7.f {
    public RunReason A;
    public long B;
    public boolean C;
    public Object D;
    public Thread E;
    public nka F;
    public nka G;
    public Object H;
    public DataSource I;
    public fy4<?> L;
    public volatile com.bumptech.glide.load.engine.c M;
    public volatile boolean Q;
    public volatile boolean R;
    public boolean W;
    public final e l;
    public final Pools.Pool<DecodeJob<?>> m;
    public com.bumptech.glide.c p;
    public nka q;
    public Priority r;
    public sx6 s;
    public int t;
    public int u;
    public ta6 v;
    public npd w;
    public b<R> x;
    public int y;
    public Stage z;
    public final com.bumptech.glide.load.engine.d<R> i = new com.bumptech.glide.load.engine.d<>();
    public final List<Throwable> j = new ArrayList();
    public final x5l k = x5l.a();
    public final d<?> n = new d<>();
    public final f o = new f();

    public enum RunReason {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    public enum Stage {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[EncodeStrategy.values().length];
            c = iArr;
            try {
                iArr[EncodeStrategy.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[Stage.values().length];
            b = iArr2;
            try {
                iArr2[Stage.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Stage.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[Stage.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[Stage.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[Stage.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[RunReason.values().length];
            a = iArr3;
            try {
                iArr3[RunReason.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[RunReason.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public interface b<R> {
        void b(GlideException glideException);

        void c(d0h<R> d0hVar, DataSource dataSource, boolean z);

        void d(DecodeJob<?> decodeJob);
    }

    public final class c<Z> implements e.a<Z> {
        public final DataSource a;

        public c(DataSource dataSource) {
            this.a = dataSource;
        }

        @Override // com.bumptech.glide.load.engine.e.a
        @NonNull
        public d0h<Z> a(@NonNull d0h<Z> d0hVar) {
            return DecodeJob.this.L(this.a, d0hVar);
        }
    }

    public static class d<Z> {
        public nka a;
        public o0h<Z> b;
        public o0b<Z> c;

        public void a() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public void b(e eVar, npd npdVar) {
            ff8.a("DecodeJob.encode");
            try {
                eVar.a().b(this.a, new tv4(this.b, this.c, npdVar));
            } finally {
                this.c.e();
                ff8.e();
            }
        }

        public boolean c() {
            return this.c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <X> void d(nka nkaVar, o0h<X> o0hVar, o0b<X> o0bVar) {
            this.a = nkaVar;
            this.b = o0hVar;
            this.c = o0bVar;
        }
    }

    public interface e {
        ra6 a();
    }

    public static class f {
        public boolean a;
        public boolean b;
        public boolean c;

        public final boolean a(boolean z) {
            return (this.c || z || this.b) && this.a;
        }

        public synchronized boolean b() {
            this.b = true;
            return a(false);
        }

        public synchronized boolean c() {
            this.c = true;
            return a(false);
        }

        public synchronized boolean d(boolean z) {
            this.a = true;
            return a(z);
        }

        public synchronized void e() {
            this.b = false;
            this.a = false;
            this.c = false;
        }
    }

    public DecodeJob(e eVar, Pools.Pool<DecodeJob<?>> pool) {
        this.l = eVar;
        this.m = pool;
    }

    public final void B(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(q1b.a(j));
        sb.append(", load key: ");
        sb.append(this.s);
        if (str2 != null) {
            str3 = Consistents.SPLIT_DOS + str2;
        } else {
            str3 = "";
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    public final void C(d0h<R> d0hVar, DataSource dataSource, boolean z) {
        S();
        this.x.c(d0hVar, dataSource, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(d0h<R> d0hVar, DataSource dataSource, boolean z) {
        o0b o0bVar;
        ff8.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (d0hVar instanceof x6a) {
                ((x6a) d0hVar).initialize();
            }
            if (this.n.c()) {
                d0hVar = o0b.c(d0hVar);
                o0bVar = d0hVar;
            } else {
                o0bVar = 0;
            }
            C(d0hVar, dataSource, z);
            this.z = Stage.ENCODE;
            try {
                if (this.n.c()) {
                    this.n.b(this.l, this.w);
                }
                J();
            } finally {
                if (o0bVar != 0) {
                    o0bVar.e();
                }
            }
        } finally {
            ff8.e();
        }
    }

    public final void I() {
        S();
        this.x.b(new GlideException("Failed to load resource", new ArrayList(this.j)));
        K();
    }

    public final void J() {
        if (this.o.b()) {
            N();
        }
    }

    public final void K() {
        if (this.o.c()) {
            N();
        }
    }

    @NonNull
    public <Z> d0h<Z> L(DataSource dataSource, @NonNull d0h<Z> d0hVar) {
        d0h<Z> d0hVarB;
        gtn<Z> gtnVar;
        EncodeStrategy encodeStrategyA;
        nka sv4Var;
        Class<?> cls = d0hVar.get().getClass();
        o0h<Z> o0hVarN = null;
        if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
            gtn<Z> gtnVarS = this.i.s(cls);
            gtnVar = gtnVarS;
            d0hVarB = gtnVarS.b(this.p, d0hVar, this.t, this.u);
        } else {
            d0hVarB = d0hVar;
            gtnVar = null;
        }
        if (!d0hVar.equals(d0hVarB)) {
            d0hVar.recycle();
        }
        if (this.i.w(d0hVarB)) {
            o0hVarN = this.i.n(d0hVarB);
            encodeStrategyA = o0hVarN.a(this.w);
        } else {
            encodeStrategyA = EncodeStrategy.NONE;
        }
        o0h o0hVar = o0hVarN;
        if (!this.v.d(!this.i.y(this.F), dataSource, encodeStrategyA)) {
            return d0hVarB;
        }
        if (o0hVar == null) {
            throw new Registry.NoResultEncoderAvailableException(d0hVarB.get().getClass());
        }
        int i = a.c[encodeStrategyA.ordinal()];
        if (i == 1) {
            sv4Var = new sv4(this.F, this.q);
        } else {
            if (i != 2) {
                throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyA);
            }
            sv4Var = new h0h(this.i.b(), this.F, this.q, this.t, this.u, gtnVar, cls, this.w);
        }
        o0b o0bVarC = o0b.c(d0hVarB);
        this.n.d(sv4Var, o0hVar, o0bVarC);
        return o0bVarC;
    }

    public void M(boolean z) {
        if (this.o.d(z)) {
            N();
        }
    }

    public final void N() {
        this.o.e();
        this.n.a();
        this.i.a();
        this.Q = false;
        this.p = null;
        this.q = null;
        this.w = null;
        this.r = null;
        this.s = null;
        this.x = null;
        this.z = null;
        this.M = null;
        this.E = null;
        this.F = null;
        this.H = null;
        this.I = null;
        this.L = null;
        this.B = 0L;
        this.R = false;
        this.D = null;
        this.j.clear();
        this.m.release(this);
    }

    public final void O(RunReason runReason) {
        this.A = runReason;
        this.x.d(this);
    }

    public final void P() {
        this.E = Thread.currentThread();
        this.B = q1b.b();
        boolean zB = false;
        while (!this.R && this.M != null && !(zB = this.M.b())) {
            this.z = o(this.z);
            this.M = n();
            if (this.z == Stage.SOURCE) {
                O(RunReason.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.z == Stage.FINISHED || this.R) && !zB) {
            I();
        }
    }

    public final <Data, ResourceType> d0h<R> Q(Data data, DataSource dataSource, i<Data, ResourceType, R> iVar) throws GlideException {
        npd npdVarP = p(dataSource);
        com.bumptech.glide.load.data.a<Data> aVarL = this.p.i().l(data);
        try {
            return iVar.a(aVarL, npdVarP, this.t, this.u, new c(dataSource));
        } finally {
            aVarL.cleanup();
        }
    }

    public final void R() {
        int i = a.a[this.A.ordinal()];
        if (i == 1) {
            this.z = o(Stage.INITIALIZE);
            this.M = n();
            P();
        } else if (i == 2) {
            P();
        } else {
            if (i == 3) {
                m();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.A);
        }
    }

    public final void S() {
        Throwable th;
        this.k.c();
        if (!this.Q) {
            this.Q = true;
            return;
        }
        if (this.j.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.j;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    public boolean T() {
        Stage stageO = o(Stage.INITIALIZE);
        return stageO == Stage.RESOURCE_CACHE || stageO == Stage.DATA_CACHE;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public void a(nka nkaVar, Exception exc, fy4<?> fy4Var, DataSource dataSource) {
        fy4Var.cleanup();
        GlideException glideException = new GlideException("Fetching data failed", exc);
        glideException.setLoggingDetails(nkaVar, dataSource, fy4Var.a());
        this.j.add(glideException);
        if (Thread.currentThread() != this.E) {
            O(RunReason.SWITCH_TO_SOURCE_SERVICE);
        } else {
            P();
        }
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public void c(nka nkaVar, Object obj, fy4<?> fy4Var, DataSource dataSource, nka nkaVar2) {
        this.F = nkaVar;
        this.H = obj;
        this.L = fy4Var;
        this.I = dataSource;
        this.G = nkaVar2;
        this.W = nkaVar != this.i.c().get(0);
        if (Thread.currentThread() != this.E) {
            O(RunReason.DECODE_DATA);
            return;
        }
        ff8.a("DecodeJob.decodeFromRetrievedData");
        try {
            m();
        } finally {
            ff8.e();
        }
    }

    @Override // com.oplus.aiunit.vision.be7.f
    @NonNull
    public x5l f() {
        return this.k;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public void h() {
        O(RunReason.SWITCH_TO_SOURCE_SERVICE);
    }

    public void i() {
        this.R = true;
        com.bumptech.glide.load.engine.c cVar = this.M;
        if (cVar != null) {
            cVar.cancel();
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull DecodeJob<?> decodeJob) {
        int iQ = q() - decodeJob.q();
        return iQ == 0 ? this.y - decodeJob.y : iQ;
    }

    public final <Data> d0h<R> k(fy4<?> fy4Var, Data data, DataSource dataSource) throws GlideException {
        if (data == null) {
            fy4Var.cleanup();
            return null;
        }
        try {
            long jB = q1b.b();
            d0h<R> d0hVarL = l(data, dataSource);
            if (Log.isLoggable("DecodeJob", 2)) {
                u("Decoded result " + d0hVarL, jB);
            }
            return d0hVarL;
        } finally {
            fy4Var.cleanup();
        }
    }

    public final <Data> d0h<R> l(Data data, DataSource dataSource) throws GlideException {
        return Q(data, dataSource, this.i.h(data.getClass()));
    }

    public final void m() {
        d0h<R> d0hVarK;
        if (Log.isLoggable("DecodeJob", 2)) {
            B("Retrieved data", this.B, "data: " + this.H + ", cache key: " + this.F + ", fetcher: " + this.L);
        }
        try {
            d0hVarK = k(this.L, this.H, this.I);
        } catch (GlideException e2) {
            e2.setLoggingDetails(this.G, this.I);
            this.j.add(e2);
            d0hVarK = null;
        }
        if (d0hVarK != null) {
            H(d0hVarK, this.I, this.W);
        } else {
            P();
        }
    }

    public final com.bumptech.glide.load.engine.c n() {
        int i = a.b[this.z.ordinal()];
        if (i == 1) {
            return new j(this.i, this);
        }
        if (i == 2) {
            return new com.bumptech.glide.load.engine.b(this.i, this);
        }
        if (i == 3) {
            return new k(this.i, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.z);
    }

    public final Stage o(Stage stage) {
        int i = a.b[stage.ordinal()];
        if (i == 1) {
            return this.v.a() ? Stage.DATA_CACHE : o(Stage.DATA_CACHE);
        }
        if (i == 2) {
            return this.C ? Stage.FINISHED : Stage.SOURCE;
        }
        if (i == 3 || i == 4) {
            return Stage.FINISHED;
        }
        if (i == 5) {
            return this.v.b() ? Stage.RESOURCE_CACHE : o(Stage.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + stage);
    }

    @NonNull
    public final npd p(DataSource dataSource) {
        npd npdVar = this.w;
        boolean z = dataSource == DataSource.RESOURCE_DISK_CACHE || this.i.x();
        epd<Boolean> epdVar = com.bumptech.glide.load.resource.bitmap.a.j;
        Boolean bool = (Boolean) npdVar.c(epdVar);
        if (bool != null && (!bool.booleanValue() || z)) {
            return npdVar;
        }
        npd npdVar2 = new npd();
        npdVar2.d(this.w);
        npdVar2.f(epdVar, Boolean.valueOf(z));
        return npdVar2;
    }

    public final int q() {
        return this.r.ordinal();
    }

    public DecodeJob<R> r(com.bumptech.glide.c cVar, Object obj, sx6 sx6Var, nka nkaVar, int i, int i2, Class<?> cls, Class<R> cls2, Priority priority, ta6 ta6Var, Map<Class<?>, gtn<?>> map, boolean z, boolean z2, boolean z3, npd npdVar, b<R> bVar, int i3) {
        this.i.v(cVar, obj, nkaVar, i, i2, ta6Var, cls, cls2, priority, npdVar, map, z, z2, this.l);
        this.p = cVar;
        this.q = nkaVar;
        this.r = priority;
        this.s = sx6Var;
        this.t = i;
        this.u = i2;
        this.v = ta6Var;
        this.C = z3;
        this.w = npdVar;
        this.x = bVar;
        this.y = i3;
        this.A = RunReason.INITIALIZE;
        this.D = obj;
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        ff8.c("DecodeJob#run(reason=%s, model=%s)", this.A, this.D);
        fy4<?> fy4Var = this.L;
        try {
            try {
                if (this.R) {
                    I();
                    if (fy4Var != null) {
                        fy4Var.cleanup();
                    }
                    ff8.e();
                    return;
                }
                R();
                if (fy4Var != null) {
                    fy4Var.cleanup();
                }
                ff8.e();
            } catch (Throwable th) {
                if (fy4Var != null) {
                    fy4Var.cleanup();
                }
                ff8.e();
                throw th;
            }
        } catch (CallbackException e2) {
            throw e2;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.R + ", stage: " + this.z, th2);
            }
            if (this.z != Stage.ENCODE) {
                this.j.add(th2);
                I();
            }
            if (!this.R) {
                throw th2;
            }
            throw th2;
        }
    }

    public final void u(String str, long j) {
        B(str, j, null);
    }
}
