package io.grpc.internal;

import androidx.camera.video.AudioStats;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.oplus.aiunit.vision.a74;
import com.oplus.aiunit.vision.awc;
import com.oplus.aiunit.vision.b1b;
import com.oplus.aiunit.vision.bfa;
import com.oplus.aiunit.vision.dfa;
import com.oplus.aiunit.vision.g2i;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.k2i;
import com.oplus.aiunit.vision.k75;
import com.oplus.aiunit.vision.llm;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.obe;
import com.oplus.aiunit.vision.p8a;
import com.oplus.aiunit.vision.p93;
import com.oplus.aiunit.vision.pb3;
import com.oplus.aiunit.vision.qq3;
import com.oplus.aiunit.vision.ro2;
import com.oplus.aiunit.vision.rq3;
import com.oplus.aiunit.vision.s85;
import com.oplus.aiunit.vision.sjm;
import com.oplus.aiunit.vision.wua;
import io.grpc.Context;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.a;
import io.grpc.g;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.d0;
import io.grpc.internal.r;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.commons.codec.CharEncoding;
import org.apache.commons.codec.language.Soundex;

/* loaded from: classes12.dex */
public final class e<ReqT, RespT> extends io.grpc.a<ReqT, RespT> {
    public static final Logger r = Logger.getLogger(e.class.getName());
    public static final byte[] s = "gzip".getBytes(Charset.forName(CharEncoding.US_ASCII));
    public static final double t = TimeUnit.SECONDS.toNanos(1) * 1.0d;
    public final MethodDescriptor<ReqT, RespT> a;
    public final sjm b;
    public final Executor c;
    public final boolean d;
    public final io.grpc.internal.d e;
    public final Context f;
    public e<ReqT, RespT>.c g;
    public final boolean h;
    public ro2 i;
    public o93 j;
    public boolean k;
    public boolean l;
    public final InterfaceC0615e m;
    public final ScheduledExecutorService n;
    public boolean o;
    public s85 p = s85.c();
    public rq3 q = rq3.a();

    public class a extends a74 {
        public final /* synthetic */ a.AbstractC0608a j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(a.AbstractC0608a abstractC0608a) {
            super(e.this.f);
            this.j = abstractC0608a;
        }

        @Override // com.oplus.aiunit.vision.a74
        public void a() {
            e eVar = e.this;
            eVar.t(this.j, io.grpc.d.a(eVar.f), new io.grpc.g());
        }
    }

    public class b extends a74 {
        public final /* synthetic */ a.AbstractC0608a j;
        public final /* synthetic */ String k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a.AbstractC0608a abstractC0608a, String str) {
            super(e.this.f);
            this.j = abstractC0608a;
            this.k = str;
        }

        @Override // com.oplus.aiunit.vision.a74
        public void a() {
            e.this.t(this.j, Status.s.r(String.format("Unable to find compressor by name %s", this.k)), new io.grpc.g());
        }
    }

    public final class c implements Runnable, Context.a {
        public final boolean i;
        public final boolean j;
        public final long k;
        public volatile ScheduledFuture<?> l;
        public volatile boolean m;

        public c(k75 k75Var, boolean z) {
            this.i = z;
            if (k75Var == null) {
                this.j = false;
                this.k = 0L;
            } else {
                this.j = true;
                this.k = k75Var.n(TimeUnit.NANOSECONDS);
            }
        }

        public Status b() {
            long jAbs = Math.abs(this.k);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long nanos = jAbs / timeUnit.toNanos(1L);
            long jAbs2 = Math.abs(this.k) % timeUnit.toNanos(1L);
            StringBuilder sb = new StringBuilder();
            sb.append(this.i ? "Context" : "CallOptions");
            sb.append(" deadline exceeded after ");
            if (this.k < 0) {
                sb.append(Soundex.SILENT_MARKER);
            }
            sb.append(nanos);
            Locale locale = Locale.US;
            sb.append(String.format(locale, ".%09d", Long.valueOf(jAbs2)));
            sb.append("s. ");
            sb.append(String.format(locale, "Name resolution delay %.9f seconds.", Double.valueOf(((Long) e.this.i.h(p93.a)) == null ? AudioStats.AUDIO_AMPLITUDE_NONE : r1.longValue() / e.t)));
            if (e.this.j != null) {
                p8a p8aVar = new p8a();
                e.this.j.h(p8aVar);
                sb.append(" ");
                sb.append(p8aVar);
            }
            return Status.i.r(sb.toString());
        }

        public void c() {
            if (this.m) {
                return;
            }
            if (this.j && !this.i && e.this.n != null) {
                this.l = e.this.n.schedule(new b1b(this), this.k, TimeUnit.NANOSECONDS);
            }
            e.this.f.a(this, com.google.common.util.concurrent.h.a());
            if (this.m) {
                d();
            }
        }

        public void d() {
            this.m = true;
            ScheduledFuture<?> scheduledFuture = this.l;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            e.this.f.i(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.j.i(b());
        }
    }

    public class d implements ClientStreamListener {
        public final a.AbstractC0608a<RespT> a;
        public Status b;

        public final class a extends a74 {
            public final /* synthetic */ wua j;
            public final /* synthetic */ io.grpc.g k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(wua wuaVar, io.grpc.g gVar) {
                super(e.this.f);
                this.j = wuaVar;
                this.k = gVar;
            }

            @Override // com.oplus.aiunit.vision.a74
            public void a() {
                llm llmVarG = obe.g("ClientCall$Listener.headersRead");
                try {
                    obe.a(e.this.b);
                    obe.d(this.j);
                    b();
                    if (llmVarG != null) {
                        llmVarG.close();
                    }
                } catch (Throwable th) {
                    if (llmVarG != null) {
                        try {
                            llmVarG.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }

            public final void b() {
                if (d.this.b != null) {
                    return;
                }
                try {
                    d.this.a.b(this.k);
                } catch (Throwable th) {
                    d.this.i(Status.f.q(th).r("Failed to read headers"));
                }
            }
        }

        public final class b extends a74 {
            public final /* synthetic */ wua j;
            public final /* synthetic */ d0.a k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(wua wuaVar, d0.a aVar) {
                super(e.this.f);
                this.j = wuaVar;
                this.k = aVar;
            }

            private void b() throws IOException {
                if (d.this.b != null) {
                    GrpcUtil.b(this.k);
                    return;
                }
                while (true) {
                    try {
                        InputStream next = this.k.next();
                        if (next == null) {
                            return;
                        }
                        try {
                            d.this.a.c(e.this.a.h(next));
                            next.close();
                        } catch (Throwable th) {
                            GrpcUtil.c(next);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        GrpcUtil.b(this.k);
                        d.this.i(Status.f.q(th2).r("Failed to read message."));
                        return;
                    }
                }
            }

            @Override // com.oplus.aiunit.vision.a74
            public void a() {
                llm llmVarG = obe.g("ClientCall$Listener.messagesAvailable");
                try {
                    obe.a(e.this.b);
                    obe.d(this.j);
                    b();
                    if (llmVarG != null) {
                        llmVarG.close();
                    }
                } catch (Throwable th) {
                    if (llmVarG != null) {
                        try {
                            llmVarG.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }

        public final class c extends a74 {
            public final /* synthetic */ wua j;
            public final /* synthetic */ Status k;
            public final /* synthetic */ io.grpc.g l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(wua wuaVar, Status status, io.grpc.g gVar) {
                super(e.this.f);
                this.j = wuaVar;
                this.k = status;
                this.l = gVar;
            }

            private void b() {
                e.this.g.d();
                Status status = this.k;
                io.grpc.g gVar = this.l;
                if (d.this.b != null) {
                    status = d.this.b;
                    gVar = new io.grpc.g();
                }
                try {
                    d dVar = d.this;
                    e.this.t(dVar.a, status, gVar);
                } finally {
                    e.this.e.a(status.p());
                }
            }

            @Override // com.oplus.aiunit.vision.a74
            public void a() {
                llm llmVarG = obe.g("ClientCall$Listener.onClose");
                try {
                    obe.a(e.this.b);
                    obe.d(this.j);
                    b();
                    if (llmVarG != null) {
                        llmVarG.close();
                    }
                } catch (Throwable th) {
                    if (llmVarG != null) {
                        try {
                            llmVarG.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }

        /* renamed from: io.grpc.internal.e$d$d, reason: collision with other inner class name */
        public final class C0614d extends a74 {
            public final /* synthetic */ wua j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0614d(wua wuaVar) {
                super(e.this.f);
                this.j = wuaVar;
            }

            private void b() {
                if (d.this.b != null) {
                    return;
                }
                try {
                    d.this.a.d();
                } catch (Throwable th) {
                    d.this.i(Status.f.q(th).r("Failed to call onReady."));
                }
            }

            @Override // com.oplus.aiunit.vision.a74
            public void a() {
                llm llmVarG = obe.g("ClientCall$Listener.onReady");
                try {
                    obe.a(e.this.b);
                    obe.d(this.j);
                    b();
                    if (llmVarG != null) {
                        llmVarG.close();
                    }
                } catch (Throwable th) {
                    if (llmVarG != null) {
                        try {
                            llmVarG.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
        }

        public d(a.AbstractC0608a<RespT> abstractC0608a) {
            this.a = (a.AbstractC0608a) jse.t(abstractC0608a, "observer");
        }

        @Override // io.grpc.internal.d0
        public void a(d0.a aVar) {
            llm llmVarG = obe.g("ClientStreamListener.messagesAvailable");
            try {
                obe.a(e.this.b);
                e.this.c.execute(new b(obe.e(), aVar));
                if (llmVarG != null) {
                    llmVarG.close();
                }
            } catch (Throwable th) {
                if (llmVarG != null) {
                    try {
                        llmVarG.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // io.grpc.internal.ClientStreamListener
        public void b(io.grpc.g gVar) {
            llm llmVarG = obe.g("ClientStreamListener.headersRead");
            try {
                obe.a(e.this.b);
                e.this.c.execute(new a(obe.e(), gVar));
                if (llmVarG != null) {
                    llmVarG.close();
                }
            } catch (Throwable th) {
                if (llmVarG != null) {
                    try {
                        llmVarG.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // io.grpc.internal.d0
        public void c() {
            if (e.this.a.e().clientSendsOneMessage()) {
                return;
            }
            llm llmVarG = obe.g("ClientStreamListener.onReady");
            try {
                obe.a(e.this.b);
                e.this.c.execute(new C0614d(obe.e()));
                if (llmVarG != null) {
                    llmVarG.close();
                }
            } catch (Throwable th) {
                if (llmVarG != null) {
                    try {
                        llmVarG.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @Override // io.grpc.internal.ClientStreamListener
        public void d(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.g gVar) {
            llm llmVarG = obe.g("ClientStreamListener.closed");
            try {
                obe.a(e.this.b);
                h(status, rpcProgress, gVar);
                if (llmVarG != null) {
                    llmVarG.close();
                }
            } catch (Throwable th) {
                if (llmVarG != null) {
                    try {
                        llmVarG.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        public final void h(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.g gVar) {
            k75 k75VarU = e.this.u();
            if (status.n() == Status.Code.CANCELLED && k75VarU != null && k75VarU.l()) {
                status = e.this.g.b();
                gVar = new io.grpc.g();
            }
            e.this.c.execute(new c(obe.e(), status, gVar));
        }

        public final void i(Status status) {
            this.b = status;
            e.this.j.i(status);
        }
    }

    /* renamed from: io.grpc.internal.e$e, reason: collision with other inner class name */
    public interface InterfaceC0615e {
        o93 a(MethodDescriptor<?, ?> methodDescriptor, ro2 ro2Var, io.grpc.g gVar, Context context);
    }

    public e(MethodDescriptor<ReqT, RespT> methodDescriptor, Executor executor, ro2 ro2Var, InterfaceC0615e interfaceC0615e, ScheduledExecutorService scheduledExecutorService, io.grpc.internal.d dVar, bfa bfaVar) {
        this.a = methodDescriptor;
        sjm sjmVarB = obe.b(methodDescriptor.c(), System.identityHashCode(this));
        this.b = sjmVarB;
        if (executor == com.google.common.util.concurrent.h.a()) {
            this.c = new g2i();
            this.d = true;
        } else {
            this.c = new k2i(executor);
            this.d = false;
        }
        this.e = dVar;
        this.f = Context.e();
        this.h = methodDescriptor.e() == MethodDescriptor.MethodType.UNARY || methodDescriptor.e() == MethodDescriptor.MethodType.SERVER_STREAMING;
        this.i = ro2Var;
        this.m = interfaceC0615e;
        this.n = scheduledExecutorService;
        obe.c("ClientCall.<init>", sjmVarB);
    }

    public static k75 w(k75 k75Var, k75 k75Var2) {
        return k75Var == null ? k75Var2 : k75Var2 == null ? k75Var : k75Var.m(k75Var2);
    }

    public static void x(io.grpc.g gVar, s85 s85Var, qq3 qq3Var, boolean z) {
        gVar.e(GrpcUtil.i);
        g.AbstractC0611g<String> abstractC0611g = GrpcUtil.e;
        gVar.e(abstractC0611g);
        if (qq3Var != pb3.b.a) {
            gVar.o(abstractC0611g, qq3Var.getMessageEncoding());
        }
        g.AbstractC0611g<byte[]> abstractC0611g2 = GrpcUtil.f;
        gVar.e(abstractC0611g2);
        byte[] bArrA = dfa.a(s85Var);
        if (bArrA.length != 0) {
            gVar.o(abstractC0611g2, bArrA);
        }
        gVar.e(GrpcUtil.g);
        g.AbstractC0611g<byte[]> abstractC0611g3 = GrpcUtil.h;
        gVar.e(abstractC0611g3);
        if (z) {
            gVar.o(abstractC0611g3, s);
        }
    }

    public e<ReqT, RespT> A(s85 s85Var) {
        this.p = s85Var;
        return this;
    }

    public e<ReqT, RespT> B(boolean z) {
        this.o = z;
        return this;
    }

    public final void C(a.AbstractC0608a<RespT> abstractC0608a, io.grpc.g gVar) {
        qq3 qq3VarB;
        jse.z(this.j == null, "Already started");
        jse.z(!this.k, "call was cancelled");
        jse.t(abstractC0608a, "observer");
        jse.t(gVar, "headers");
        if (this.f.h()) {
            this.j = awc.a;
            this.c.execute(new a(abstractC0608a));
            return;
        }
        r();
        String strB = this.i.b();
        if (strB != null) {
            qq3VarB = this.q.b(strB);
            if (qq3VarB == null) {
                this.j = awc.a;
                this.c.execute(new b(abstractC0608a, strB));
                return;
            }
        } else {
            qq3VarB = pb3.b.a;
        }
        x(gVar, this.p, qq3VarB, this.o);
        k75 k75VarU = u();
        boolean z = k75VarU != null && k75VarU.equals(this.f.g());
        e<ReqT, RespT>.c cVar = new c(k75VarU, z);
        this.g = cVar;
        if (k75VarU == null || cVar.k > 0) {
            this.j = this.m.a(this.a, this.i, gVar, this.f);
        } else {
            p93[] p93VarArrD = GrpcUtil.d(this.i, gVar, 0, false);
            String str = z ? "Context" : "CallOptions";
            Long l = (Long) this.i.h(p93.a);
            double d2 = this.g.k;
            double d3 = t;
            this.j = new k(Status.i.r(String.format("ClientCall started after %s deadline was exceeded %.9f seconds ago. Name resolution delay %.9f seconds.", str, Double.valueOf(d2 / d3), Double.valueOf(l == null ? AudioStats.AUDIO_AMPLITUDE_NONE : l.longValue() / d3))), p93VarArrD);
        }
        if (this.d) {
            this.j.f();
        }
        if (this.i.a() != null) {
            this.j.m(this.i.a());
        }
        if (this.i.f() != null) {
            this.j.b(this.i.f().intValue());
        }
        if (this.i.g() != null) {
            this.j.c(this.i.g().intValue());
        }
        if (k75VarU != null) {
            this.j.l(k75VarU);
        }
        this.j.e(qq3VarB);
        boolean z2 = this.o;
        if (z2) {
            this.j.g(z2);
        }
        this.j.k(this.p);
        this.e.b();
        this.j.n(new d(abstractC0608a));
        this.g.c();
    }

    @Override // io.grpc.a
    public void a(String str, Throwable th) {
        llm llmVarG = obe.g("ClientCall.cancel");
        try {
            obe.a(this.b);
            s(str, th);
            if (llmVarG != null) {
                llmVarG.close();
            }
        } catch (Throwable th2) {
            if (llmVarG != null) {
                try {
                    llmVarG.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    @Override // io.grpc.a
    public void b() {
        llm llmVarG = obe.g("ClientCall.halfClose");
        try {
            obe.a(this.b);
            v();
            if (llmVarG != null) {
                llmVarG.close();
            }
        } catch (Throwable th) {
            if (llmVarG != null) {
                try {
                    llmVarG.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.grpc.a
    public void c(int i) {
        llm llmVarG = obe.g("ClientCall.request");
        try {
            obe.a(this.b);
            jse.z(this.j != null, "Not started");
            jse.e(i >= 0, "Number requested must be non-negative");
            this.j.a(i);
            if (llmVarG != null) {
                llmVarG.close();
            }
        } catch (Throwable th) {
            if (llmVarG != null) {
                try {
                    llmVarG.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.grpc.a
    public void d(ReqT reqt) {
        llm llmVarG = obe.g("ClientCall.sendMessage");
        try {
            obe.a(this.b);
            y(reqt);
            if (llmVarG != null) {
                llmVarG.close();
            }
        } catch (Throwable th) {
            if (llmVarG != null) {
                try {
                    llmVarG.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.grpc.a
    public void e(a.AbstractC0608a<RespT> abstractC0608a, io.grpc.g gVar) {
        llm llmVarG = obe.g("ClientCall.start");
        try {
            obe.a(this.b);
            C(abstractC0608a, gVar);
            if (llmVarG != null) {
                llmVarG.close();
            }
        } catch (Throwable th) {
            if (llmVarG != null) {
                try {
                    llmVarG.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void r() {
        r.b bVar = (r.b) this.i.h(r.b.g);
        if (bVar == null) {
            return;
        }
        Long l = bVar.a;
        if (l != null) {
            k75 k75VarA = k75.a(l.longValue(), TimeUnit.NANOSECONDS);
            k75 k75VarD = this.i.d();
            if (k75VarD == null || k75VarA.compareTo(k75VarD) < 0) {
                this.i = this.i.o(k75VarA);
            }
        }
        Boolean bool = bVar.b;
        if (bool != null) {
            this.i = bool.booleanValue() ? this.i.w() : this.i.x();
        }
        if (bVar.c != null) {
            Integer numF = this.i.f();
            if (numF != null) {
                this.i = this.i.r(Math.min(numF.intValue(), bVar.c.intValue()));
            } else {
                this.i = this.i.r(bVar.c.intValue());
            }
        }
        if (bVar.d != null) {
            Integer numG = this.i.g();
            if (numG != null) {
                this.i = this.i.s(Math.min(numG.intValue(), bVar.d.intValue()));
            } else {
                this.i = this.i.s(bVar.d.intValue());
            }
        }
    }

    public final void s(String str, Throwable th) {
        if (str == null && th == null) {
            th = new CancellationException("Cancelled without a message or cause");
            r.log(Level.WARNING, "Cancelling without a message or cause is suboptimal", th);
        }
        if (this.k) {
            return;
        }
        this.k = true;
        try {
            if (this.j != null) {
                Status status = Status.f;
                Status statusR = str != null ? status.r(str) : status.r("Call cancelled without message");
                if (th != null) {
                    statusR = statusR.q(th);
                }
                this.j.i(statusR);
            }
            e<ReqT, RespT>.c cVar = this.g;
            if (cVar != null) {
                cVar.d();
            }
        } catch (Throwable th2) {
            e<ReqT, RespT>.c cVar2 = this.g;
            if (cVar2 != null) {
                cVar2.d();
            }
            throw th2;
        }
    }

    public final void t(a.AbstractC0608a<RespT> abstractC0608a, Status status, io.grpc.g gVar) {
        try {
            abstractC0608a.a(status, gVar);
        } catch (RuntimeException e) {
            r.log(Level.WARNING, "Exception thrown by onClose() in ClientCall", (Throwable) e);
        }
    }

    public String toString() {
        return com.google.common.base.a.c(this).d(HttpHeaders.METHOD, this.a).toString();
    }

    public final k75 u() {
        return w(this.i.d(), this.f.g());
    }

    public final void v() {
        jse.z(this.j != null, "Not started");
        jse.z(!this.k, "call was cancelled");
        jse.z(!this.l, "call already half-closed");
        this.l = true;
        this.j.j();
    }

    public final void y(ReqT reqt) {
        jse.z(this.j != null, "Not started");
        jse.z(!this.k, "call was cancelled");
        jse.z(!this.l, "call was half-closed");
        try {
            o93 o93Var = this.j;
            if (o93Var instanceof y) {
                ((y) o93Var).m0(reqt);
            } else {
                o93Var.d(this.a.i(reqt));
            }
            if (this.h) {
                return;
            }
            this.j.flush();
        } catch (Error e) {
            this.j.i(Status.f.r("Client sendMessage() failed with Error"));
            throw e;
        } catch (RuntimeException e2) {
            this.j.i(Status.f.q(e2).r("Failed to stream message"));
        }
    }

    public e<ReqT, RespT> z(rq3 rq3Var) {
        this.q = rq3Var;
        return this;
    }
}
