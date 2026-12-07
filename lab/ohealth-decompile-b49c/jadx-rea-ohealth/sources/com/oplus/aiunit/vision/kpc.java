package com.oplus.aiunit.vision;

import com.google.common.base.a;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.dataShare.StravaActivity;
import io.grpc.ChannelLogger;
import io.grpc.Status;
import java.net.URI;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes12.dex */
public abstract class kpc {

    public class a extends e {
        public final /* synthetic */ f a;

        public a(f fVar) {
            this.a = fVar;
        }

        @Override // com.oplus.aiunit.vision.kpc.e, com.oplus.aiunit.vision.kpc.f
        public void b(Status status) {
            this.a.b(status);
        }

        @Override // com.oplus.aiunit.vision.kpc.e
        public void c(g gVar) {
            this.a.a(gVar.a().d(), gVar.b());
        }
    }

    public static final class b {
        public final int a;
        public final u3f b;
        public final yhm c;
        public final h d;
        public final ScheduledExecutorService e;
        public final ChannelLogger f;
        public final Executor g;
        public final String h;
        public final q8c i;
        public final IdentityHashMap<C0540b<?>, Object> j;

        public static final class a {
            public Integer a;
            public u3f b;
            public yhm c;
            public h d;
            public ScheduledExecutorService e;
            public ChannelLogger f;
            public Executor g;
            public String h;
            public q8c i;
            public IdentityHashMap<C0540b<?>, Object> j;

            public b k() {
                return new b(this, null);
            }

            public <T> a l(C0540b<T> c0540b, T t) {
                jse.t(c0540b, "key");
                jse.t(t, "value");
                if (this.j == null) {
                    this.j = new IdentityHashMap<>();
                }
                this.j.put(c0540b, t);
                return this;
            }

            public a m(ChannelLogger channelLogger) {
                this.f = (ChannelLogger) jse.s(channelLogger);
                return this;
            }

            public a n(int i) {
                this.a = Integer.valueOf(i);
                return this;
            }

            public a o(q8c q8cVar) {
                this.i = q8cVar;
                return this;
            }

            public a p(Executor executor) {
                this.g = executor;
                return this;
            }

            public a q(String str) {
                this.h = str;
                return this;
            }

            public a r(u3f u3fVar) {
                this.b = (u3f) jse.s(u3fVar);
                return this;
            }

            public a s(ScheduledExecutorService scheduledExecutorService) {
                this.e = (ScheduledExecutorService) jse.s(scheduledExecutorService);
                return this;
            }

            public a t(h hVar) {
                this.d = (h) jse.s(hVar);
                return this;
            }

            public a u(yhm yhmVar) {
                this.c = (yhm) jse.s(yhmVar);
                return this;
            }
        }

        /* renamed from: com.oplus.aiunit.vision.kpc$b$b, reason: collision with other inner class name */
        public static final class C0540b<T> {
            public final String a;

            public String toString() {
                return this.a;
            }
        }

        public /* synthetic */ b(a aVar, a aVar2) {
            this(aVar);
        }

        public static a g() {
            return new a();
        }

        public int a() {
            return this.a;
        }

        public Executor b() {
            return this.g;
        }

        public u3f c() {
            return this.b;
        }

        public ScheduledExecutorService d() {
            ScheduledExecutorService scheduledExecutorService = this.e;
            if (scheduledExecutorService != null) {
                return scheduledExecutorService;
            }
            throw new IllegalStateException("ScheduledExecutorService not set in Builder");
        }

        public h e() {
            return this.d;
        }

        public yhm f() {
            return this.c;
        }

        public String toString() {
            return com.google.common.base.a.c(this).b("defaultPort", this.a).d("proxyDetector", this.b).d("syncContext", this.c).d("serviceConfigParser", this.d).d("customArgs", this.j).d("scheduledExecutorService", this.e).d("channelLogger", this.f).d("executor", this.g).d("overrideAuthority", this.h).d("metricRecorder", this.i).toString();
        }

        public b(a aVar) {
            this.a = ((Integer) jse.t(aVar.a, "defaultPort not set")).intValue();
            this.b = (u3f) jse.t(aVar.b, "proxyDetector not set");
            this.c = (yhm) jse.t(aVar.c, "syncContext not set");
            this.d = (h) jse.t(aVar.d, "serviceConfigParser not set");
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
            this.h = aVar.h;
            this.i = aVar.i;
            this.j = kpc.cloneCustomArgs(aVar.j);
        }
    }

    public static abstract class d {
        public abstract String getDefaultScheme();

        public abstract kpc newNameResolver(URI uri, b bVar);
    }

    public static abstract class e implements f {
        @Override // com.oplus.aiunit.vision.kpc.f
        @Deprecated
        public final void a(List<dz6> list, fr0 fr0Var) {
            c(g.d().c(i7l.b(list)).d(fr0Var).a());
        }

        @Override // com.oplus.aiunit.vision.kpc.f
        public abstract void b(Status status);

        public abstract void c(g gVar);

        public Status d(g gVar) {
            c(gVar);
            return Status.e;
        }
    }

    public interface f {
        void a(List<dz6> list, fr0 fr0Var);

        void b(Status status);
    }

    public static final class g {
        public final i7l<List<dz6>> a;
        public final fr0 b;
        public final c c;

        public static final class a {
            public i7l<List<dz6>> a = i7l.b(Collections.EMPTY_LIST);
            public fr0 b = fr0.c;
            public c c;

            public g a() {
                return new g(this.a, this.b, this.c);
            }

            @Deprecated
            public a b(List<dz6> list) {
                c(i7l.b(list));
                return this;
            }

            public a c(i7l<List<dz6>> i7lVar) {
                this.a = (i7l) jse.t(i7lVar, "StatusOr addresses cannot be null.");
                return this;
            }

            public a d(fr0 fr0Var) {
                this.b = fr0Var;
                return this;
            }

            public a e(c cVar) {
                this.c = cVar;
                return this;
            }
        }

        public g(i7l<List<dz6>> i7lVar, fr0 fr0Var, c cVar) {
            this.a = i7lVar;
            this.b = (fr0) jse.t(fr0Var, "attributes");
            this.c = cVar;
        }

        public static a d() {
            return new a();
        }

        public i7l<List<dz6>> a() {
            return this.a;
        }

        public fr0 b() {
            return this.b;
        }

        public c c() {
            return this.c;
        }

        public a e() {
            return d().c(this.a).d(this.b).e(this.c);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return jcd.a(this.a, gVar.a) && jcd.a(this.b, gVar.b) && jcd.a(this.c, gVar.c);
        }

        public int hashCode() {
            return jcd.b(this.a, this.b, this.c);
        }

        public String toString() {
            a.b bVarC = com.google.common.base.a.c(this);
            bVarC.d("addressesOrError", this.a.toString());
            bVarC.d("attributes", this.b);
            bVarC.d("serviceConfigOrError", this.c);
            return bVarC.toString();
        }
    }

    public static abstract class h {
        public abstract c a(Map<String, ?> map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IdentityHashMap<b.C0540b<?>, Object> cloneCustomArgs(IdentityHashMap<b.C0540b<?>, Object> identityHashMap) {
        if (identityHashMap != null) {
            return new IdentityHashMap<>(identityHashMap);
        }
        return null;
    }

    public abstract String getServiceAuthority();

    public void refresh() {
    }

    public abstract void shutdown();

    public void start(f fVar) {
        if (fVar instanceof e) {
            start((e) fVar);
        } else {
            start((e) new a(fVar));
        }
    }

    public static final class c {
        public final Status a;
        public final Object b;

        public c(Object obj) {
            this.b = jse.t(obj, DBTableConstants.BreathRateTable.CONFIG);
            this.a = null;
        }

        public static c a(Object obj) {
            return new c(obj);
        }

        public static c b(Status status) {
            return new c(status);
        }

        public Object c() {
            return this.b;
        }

        public Status d() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (jcd.a(this.a, cVar.a) && jcd.a(this.b, cVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return jcd.b(this.a, this.b);
        }

        public String toString() {
            return this.b != null ? com.google.common.base.a.c(this).d(DBTableConstants.BreathRateTable.CONFIG, this.b).toString() : com.google.common.base.a.c(this).d(StravaActivity.ERROR, this.a).toString();
        }

        public c(Status status) {
            this.b = null;
            this.a = (Status) jse.t(status, "status");
            jse.m(!status.p(), "cannot use OK status: %s", status);
        }
    }

    public void start(e eVar) {
        start((f) eVar);
    }
}
