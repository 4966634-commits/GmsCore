package io.grpc.internal;

import com.oplus.aiunit.vision.b1b;
import com.oplus.aiunit.vision.jse;
import java.util.IdentityHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public final class b0 {
    public static final b0 d = new b0(new a());
    public final IdentityHashMap<d<?>, c> a = new IdentityHashMap<>();
    public final e b;
    public ScheduledExecutorService c;

    public class a implements e {
        @Override // io.grpc.internal.b0.e
        public ScheduledExecutorService a() {
            return Executors.newSingleThreadScheduledExecutor(GrpcUtil.f("grpc-shared-destroyer-%d", true));
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ c i;
        public final /* synthetic */ d j;
        public final /* synthetic */ Object k;

        public b(c cVar, d dVar, Object obj) {
            this.i = cVar;
            this.j = dVar;
            this.k = obj;
        }

        /* JADX WARN: Finally extract failed */
        @Override // java.lang.Runnable
        public void run() {
            synchronized (b0.this) {
                try {
                    if (this.i.b == 0) {
                        try {
                            this.j.b(this.k);
                            b0.this.a.remove(this.j);
                            if (b0.this.a.isEmpty()) {
                                b0.this.c.shutdown();
                                b0.this.c = null;
                            }
                        } catch (Throwable th) {
                            b0.this.a.remove(this.j);
                            if (b0.this.a.isEmpty()) {
                                b0.this.c.shutdown();
                                b0.this.c = null;
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public static class c {
        public final Object a;
        public int b;
        public ScheduledFuture<?> c;

        public c(Object obj) {
            this.a = obj;
        }
    }

    public interface d<T> {
        void b(T t);

        T create();
    }

    public interface e {
        ScheduledExecutorService a();
    }

    public b0(e eVar) {
        this.b = eVar;
    }

    public static <T> T d(d<T> dVar) {
        return (T) d.e(dVar);
    }

    public static <T> T f(d<T> dVar, T t) {
        return (T) d.g(dVar, t);
    }

    public synchronized <T> T e(d<T> dVar) {
        c cVar;
        try {
            cVar = this.a.get(dVar);
            if (cVar == null) {
                cVar = new c(dVar.create());
                this.a.put(dVar, cVar);
            }
            ScheduledFuture<?> scheduledFuture = cVar.c;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                cVar.c = null;
            }
            cVar.b++;
        } catch (Throwable th) {
            throw th;
        }
        return (T) cVar.a;
    }

    public synchronized <T> T g(d<T> dVar, T t) {
        try {
            c cVar = this.a.get(dVar);
            if (cVar == null) {
                throw new IllegalArgumentException("No cached instance found for " + dVar);
            }
            jse.e(t == cVar.a, "Releasing the wrong instance");
            jse.z(cVar.b > 0, "Refcount has already reached zero");
            int i = cVar.b - 1;
            cVar.b = i;
            if (i == 0) {
                jse.z(cVar.c == null, "Destroy task already scheduled");
                if (this.c == null) {
                    this.c = this.b.a();
                }
                cVar.c = this.c.schedule(new b1b(new b(cVar, dVar, t)), 1L, TimeUnit.SECONDS);
            }
        } catch (Throwable th) {
            throw th;
        }
        return null;
    }
}
