package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import io.grpc.Context;
import io.grpc.Status;
import io.grpc.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public class oi5<ReqT, RespT> extends io.grpc.a<ReqT, RespT> {
    public static final Logger j = Logger.getLogger(oi5.class.getName());
    public static final io.grpc.a<Object, Object> k = new i();
    public final ScheduledFuture<?> a;
    public final Executor b;
    public final Context c;
    public volatile boolean d;
    public a.AbstractC0608a<RespT> e;
    public io.grpc.a<ReqT, RespT> f;
    public Status g;
    public List<Runnable> h = new ArrayList();
    public k<RespT> i;

    public class a extends a74 {
        public a(Context context) {
            super(context);
        }

        @Override // com.oplus.aiunit.vision.a74
        public void a() {
            oi5.this.m();
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ StringBuilder i;

        public b(StringBuilder sb) {
            this.i = sb;
        }

        @Override // java.lang.Runnable
        public void run() {
            oi5.this.k(Status.i.r(this.i.toString()), true);
        }
    }

    public class c extends a74 {
        public final /* synthetic */ k j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(k kVar) {
            super(oi5.this.c);
            this.j = kVar;
        }

        @Override // com.oplus.aiunit.vision.a74
        public void a() {
            this.j.g();
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ a.AbstractC0608a i;
        public final /* synthetic */ io.grpc.g j;

        public d(a.AbstractC0608a abstractC0608a, io.grpc.g gVar) {
            this.i = abstractC0608a;
            this.j = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            oi5.this.f.e(this.i, this.j);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ Status i;

        public e(Status status) {
            this.i = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            oi5.this.f.a(this.i.o(), this.i.m());
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ Object i;

        public f(Object obj) {
            this.i = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            oi5.this.f.d(this.i);
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ int i;

        public g(int i) {
            this.i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            oi5.this.f.c(this.i);
        }
    }

    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            oi5.this.f.b();
        }
    }

    public class i extends io.grpc.a<Object, Object> {
        @Override // io.grpc.a
        public void a(String str, Throwable th) {
        }

        @Override // io.grpc.a
        public void b() {
        }

        @Override // io.grpc.a
        public void c(int i) {
        }

        @Override // io.grpc.a
        public void d(Object obj) {
        }

        @Override // io.grpc.a
        public void e(a.AbstractC0608a<Object> abstractC0608a, io.grpc.g gVar) {
        }
    }

    public final class j extends a74 {
        public final a.AbstractC0608a<RespT> j;
        public final Status k;

        public j(a.AbstractC0608a<RespT> abstractC0608a, Status status) {
            super(oi5.this.c);
            this.j = abstractC0608a;
            this.k = status;
        }

        @Override // com.oplus.aiunit.vision.a74
        public void a() {
            this.j.a(this.k, new io.grpc.g());
        }
    }

    public static final class k<RespT> extends a.AbstractC0608a<RespT> {
        public final a.AbstractC0608a<RespT> a;
        public volatile boolean b;
        public List<Runnable> c = new ArrayList();

        public class a implements Runnable {
            public final /* synthetic */ io.grpc.g i;

            public a(io.grpc.g gVar) {
                this.i = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.a.b(this.i);
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ Object i;

            public b(Object obj) {
                this.i = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.a.c(this.i);
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ Status i;
            public final /* synthetic */ io.grpc.g j;

            public c(Status status, io.grpc.g gVar) {
                this.i = status;
                this.j = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.a.a(this.i, this.j);
            }
        }

        public class d implements Runnable {
            public d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.a.d();
            }
        }

        public k(a.AbstractC0608a<RespT> abstractC0608a) {
            this.a = abstractC0608a;
        }

        @Override // io.grpc.a.AbstractC0608a
        public void a(Status status, io.grpc.g gVar) {
            f(new c(status, gVar));
        }

        @Override // io.grpc.a.AbstractC0608a
        public void b(io.grpc.g gVar) {
            if (this.b) {
                this.a.b(gVar);
            } else {
                f(new a(gVar));
            }
        }

        @Override // io.grpc.a.AbstractC0608a
        public void c(RespT respt) {
            if (this.b) {
                this.a.c(respt);
            } else {
                f(new b(respt));
            }
        }

        @Override // io.grpc.a.AbstractC0608a
        public void d() {
            if (this.b) {
                this.a.d();
            } else {
                f(new d());
            }
        }

        public final void f(Runnable runnable) {
            synchronized (this) {
                try {
                    if (this.b) {
                        runnable.run();
                    } else {
                        this.c.add(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void g() {
            List list;
            List arrayList = new ArrayList();
            while (true) {
                synchronized (this) {
                    try {
                        if (this.c.isEmpty()) {
                            this.c = null;
                            this.b = true;
                            return;
                        } else {
                            list = this.c;
                            this.c = arrayList;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                list.clear();
                arrayList = list;
            }
        }
    }

    public oi5(Executor executor, ScheduledExecutorService scheduledExecutorService, k75 k75Var) {
        this.b = (Executor) jse.t(executor, "callExecutor");
        jse.t(scheduledExecutorService, "scheduler");
        this.c = Context.e();
        this.a = o(scheduledExecutorService, k75Var);
    }

    @Override // io.grpc.a
    public final void a(String str, Throwable th) {
        Status status = Status.f;
        Status statusR = str != null ? status.r(str) : status.r("Call cancelled without message");
        if (th != null) {
            statusR = statusR.q(th);
        }
        k(statusR, false);
    }

    @Override // io.grpc.a
    public final void b() {
        l(new h());
    }

    @Override // io.grpc.a
    public final void c(int i2) {
        if (this.d) {
            this.f.c(i2);
        } else {
            l(new g(i2));
        }
    }

    @Override // io.grpc.a
    public final void d(ReqT reqt) {
        if (this.d) {
            this.f.d(reqt);
        } else {
            l(new f(reqt));
        }
    }

    @Override // io.grpc.a
    public final void e(a.AbstractC0608a<RespT> abstractC0608a, io.grpc.g gVar) {
        Status status;
        boolean z;
        jse.z(this.e == null, "already started");
        synchronized (this) {
            try {
                this.e = (a.AbstractC0608a) jse.t(abstractC0608a, "listener");
                status = this.g;
                z = this.d;
                if (!z) {
                    k<RespT> kVar = new k<>(abstractC0608a);
                    this.i = kVar;
                    abstractC0608a = kVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (status != null) {
            this.b.execute(new j(abstractC0608a, status));
        } else if (z) {
            this.f.e(abstractC0608a, gVar);
        } else {
            l(new d(abstractC0608a, gVar));
        }
    }

    public void j() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void k(Status status, boolean z) {
        boolean z2;
        a.AbstractC0608a<RespT> abstractC0608a;
        synchronized (this) {
            try {
                if (this.f == null) {
                    q(k);
                    abstractC0608a = this.e;
                    this.g = status;
                    z2 = false;
                } else {
                    if (z) {
                        return;
                    }
                    z2 = true;
                    abstractC0608a = null;
                }
                if (z2) {
                    l(new e(status));
                } else {
                    if (abstractC0608a != null) {
                        this.b.execute(new j(abstractC0608a, status));
                    }
                    m();
                }
                j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.d) {
                    runnable.run();
                } else {
                    this.h.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002b, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m() {
        k<RespT> kVar;
        List list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.h.isEmpty()) {
                    break;
                }
                list = this.h;
                this.h = arrayList;
            }
            if (kVar == null) {
                this.b.execute(new c(kVar));
                return;
            }
            return;
            list.clear();
            arrayList = list;
        }
        this.h = null;
        this.d = true;
        kVar = this.i;
        if (kVar == null) {
        }
    }

    public final boolean n(k75 k75Var, k75 k75Var2) {
        if (k75Var2 == null) {
            return true;
        }
        if (k75Var == null) {
            return false;
        }
        return k75Var.k(k75Var2);
    }

    public final ScheduledFuture<?> o(ScheduledExecutorService scheduledExecutorService, k75 k75Var) {
        k75 k75VarG = this.c.g();
        if (k75Var == null && k75VarG == null) {
            return null;
        }
        long jN = k75Var != null ? k75Var.n(TimeUnit.NANOSECONDS) : Long.MAX_VALUE;
        if (k75VarG != null) {
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            if (k75VarG.n(timeUnit) < jN) {
                jN = k75VarG.n(timeUnit);
                Logger logger = j;
                if (logger.isLoggable(Level.FINE)) {
                    Locale locale = Locale.US;
                    StringBuilder sb = new StringBuilder(String.format(locale, "Call timeout set to '%d' ns, due to context deadline.", Long.valueOf(jN)));
                    if (k75Var == null) {
                        sb.append(" Explicit call timeout was not set.");
                    } else {
                        sb.append(String.format(locale, " Explicit call timeout was '%d' ns.", Long.valueOf(k75Var.n(timeUnit))));
                    }
                    logger.fine(sb.toString());
                }
            }
        }
        long jAbs = Math.abs(jN);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        long nanos = jAbs / timeUnit2.toNanos(1L);
        long jAbs2 = Math.abs(jN) % timeUnit2.toNanos(1L);
        StringBuilder sb2 = new StringBuilder();
        String str = n(k75VarG, k75Var) ? "Context" : "CallOptions";
        if (jN < 0) {
            sb2.append("ClientCall started after ");
            sb2.append(str);
            sb2.append(" deadline was exceeded. Deadline has been exceeded for ");
        } else {
            sb2.append("Deadline ");
            sb2.append(str);
            sb2.append(" will be exceeded in ");
        }
        sb2.append(nanos);
        sb2.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        sb2.append("s. ");
        return scheduledExecutorService.schedule(new b(sb2), jN, TimeUnit.NANOSECONDS);
    }

    public final Runnable p(io.grpc.a<ReqT, RespT> aVar) {
        synchronized (this) {
            try {
                if (this.f != null) {
                    return null;
                }
                q((io.grpc.a) jse.t(aVar, NotificationCompat.CATEGORY_CALL));
                return new a(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void q(io.grpc.a<ReqT, RespT> aVar) {
        io.grpc.a<ReqT, RespT> aVar2 = this.f;
        jse.C(aVar2 == null, "realCall already set to %s", aVar2);
        ScheduledFuture<?> scheduledFuture = this.a;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f = aVar;
    }

    public String toString() {
        return com.google.common.base.a.c(this).d("realCall", this.f).toString();
    }
}
