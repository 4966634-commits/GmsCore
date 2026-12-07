package io.grpc.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.a74;
import com.oplus.aiunit.vision.az3;
import com.oplus.aiunit.vision.b1b;
import com.oplus.aiunit.vision.bfa;
import com.oplus.aiunit.vision.bz3;
import com.oplus.aiunit.vision.dz6;
import com.oplus.aiunit.vision.f43;
import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.g93;
import com.oplus.aiunit.vision.hcd;
import com.oplus.aiunit.vision.hxl;
import com.oplus.aiunit.vision.i43;
import com.oplus.aiunit.vision.i58;
import com.oplus.aiunit.vision.i7l;
import com.oplus.aiunit.vision.j43;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.k75;
import com.oplus.aiunit.vision.kfa;
import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.kph;
import com.oplus.aiunit.vision.lb9;
import com.oplus.aiunit.vision.len;
import com.oplus.aiunit.vision.lfa;
import com.oplus.aiunit.vision.lpc;
import com.oplus.aiunit.vision.mfl;
import com.oplus.aiunit.vision.mpc;
import com.oplus.aiunit.vision.n8b;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.oi5;
import com.oplus.aiunit.vision.oxa;
import com.oplus.aiunit.vision.p8c;
import com.oplus.aiunit.vision.p93;
import com.oplus.aiunit.vision.q8;
import com.oplus.aiunit.vision.q8c;
import com.oplus.aiunit.vision.r3h;
import com.oplus.aiunit.vision.r8c;
import com.oplus.aiunit.vision.ro2;
import com.oplus.aiunit.vision.ro8;
import com.oplus.aiunit.vision.rq3;
import com.oplus.aiunit.vision.s85;
import com.oplus.aiunit.vision.t5a;
import com.oplus.aiunit.vision.u3f;
import com.oplus.aiunit.vision.u93;
import com.oplus.aiunit.vision.vne;
import com.oplus.aiunit.vision.yhm;
import com.oplus.aiunit.vision.yzg;
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import io.grpc.Context;
import io.grpc.InternalChannelz;
import io.grpc.InternalChannelz$ChannelTrace$Event;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.a;
import io.grpc.internal.AutoConfiguredLoadBalancerFactory;
import io.grpc.internal.a;
import io.grpc.internal.d;
import io.grpc.internal.e;
import io.grpc.internal.j;
import io.grpc.internal.o;
import io.grpc.internal.r;
import io.grpc.internal.s;
import io.grpc.internal.y;
import io.grpc.internal.z;
import java.lang.Thread;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class ManagedChannelImpl extends n8b implements kfa<Object> {
    public static final Logger q0 = Logger.getLogger(ManagedChannelImpl.class.getName());

    /* renamed from: r0, reason: collision with root package name */
    public static final Status f135r0;
    public static final Status s0;
    public static final Status t0;
    public static final io.grpc.internal.r u0;
    public static final bfa v0;
    public static final oxa.f w0;
    public static final io.grpc.a<Object, Object> x0;
    public final bz3 A;
    public final a.InterfaceC0612a B;
    public final f43 C;
    public final List<u93> D;
    public final String E;
    public kpc F;
    public boolean G;
    public o H;
    public volatile oxa.k I;
    public boolean J;
    public final Set<io.grpc.internal.o> K;
    public Collection<q.f<?, ?>> L;
    public final Object M;
    public final Set<u> N;
    public final io.grpc.internal.g O;
    public final t P;
    public final AtomicBoolean Q;
    public boolean R;
    public boolean S;
    public volatile boolean T;
    public final CountDownLatch U;
    public final d.b V;
    public final io.grpc.internal.d W;
    public final ChannelTracer X;
    public final ChannelLogger Y;
    public final InternalChannelz Z;
    public final lfa a;
    public final q a0;
    public final String b;
    public ResolutionState b0;
    public final String c;
    public io.grpc.internal.r c0;
    public final mpc d;
    public final io.grpc.internal.r d0;
    public final URI e;
    public boolean e0;
    public final lpc f;
    public final boolean f0;
    public final kpc.b g;
    public final y.t g0;
    public final AutoConfiguredLoadBalancerFactory h;
    public final long h0;
    public final io.grpc.internal.f i;
    public final long i0;
    public final i43 j;
    public final boolean j0;
    public final io.grpc.internal.f k;
    public final k75.c k0;
    public final io.grpc.internal.f l;
    public final s.a l0;
    public final r m;
    public final t5a<Object> m0;
    public final Executor n;
    public final i n0;
    public final hcd<? extends Executor> o;
    public final yzg o0;
    public final hcd<? extends Executor> p;
    public final q8c p0;
    public final l q;
    public final l r;
    public final len s;
    public final int t;
    public final yhm u;
    public boolean v;
    public final s85 w;
    public final rq3 x;
    public final hxl<mfl> y;
    public final long z;

    public enum ResolutionState {
        NO_RESOLUTION,
        SUCCESS,
        ERROR
    }

    public class a extends bfa {
        @Override // com.oplus.aiunit.vision.bfa
        public bfa.b a(oxa.h hVar) {
            throw new IllegalStateException("Resolution is pending");
        }
    }

    public final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ManagedChannelImpl.this.q0(true);
        }
    }

    public final class c implements d.b {
        public final /* synthetic */ len a;

        public c(len lenVar) {
            this.a = lenVar;
        }

        @Override // io.grpc.internal.d.b
        public io.grpc.internal.d create() {
            return new io.grpc.internal.d(this.a);
        }
    }

    public final class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ManagedChannelImpl.this.Y.a(ChannelLogger.ChannelLogLevel.INFO, "Entering SHUTDOWN state");
            ManagedChannelImpl.this.A.a(ConnectivityState.SHUTDOWN);
        }
    }

    public class e implements oxa.f {
    }

    public class f implements Thread.UncaughtExceptionHandler {
        public f() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            ManagedChannelImpl.q0.log(Level.SEVERE, "[" + ManagedChannelImpl.this.b() + "] Uncaught exception in the SynchronizationContext. Panic!", th);
            ManagedChannelImpl.this.x0(th);
        }
    }

    public class g extends i58 {
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(kpc kpcVar, String str) {
            super(kpcVar);
            this.b = str;
        }

        @Override // com.oplus.aiunit.vision.i58, com.oplus.aiunit.vision.kpc
        public String getServiceAuthority() {
            return this.b;
        }
    }

    public class h extends io.grpc.a<Object, Object> {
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

    public final class i implements e.InterfaceC0615e {
        public volatile y.d0 a;

        public final class a<ReqT> extends y<ReqT> {
            public final /* synthetic */ MethodDescriptor F;
            public final /* synthetic */ io.grpc.g G;
            public final /* synthetic */ ro2 H;
            public final /* synthetic */ r3h I;
            public final /* synthetic */ lb9 J;
            public final /* synthetic */ Context K;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MethodDescriptor methodDescriptor, io.grpc.g gVar, ro2 ro2Var, r3h r3hVar, lb9 lb9Var, Context context) {
                super(methodDescriptor, gVar, ManagedChannelImpl.this.g0, ManagedChannelImpl.this.h0, ManagedChannelImpl.this.i0, ManagedChannelImpl.this.t0(ro2Var), ManagedChannelImpl.this.k.o(), r3hVar, lb9Var, i.this.a);
                this.F = methodDescriptor;
                this.G = gVar;
                this.H = ro2Var;
                this.I = r3hVar;
                this.J = lb9Var;
                this.K = context;
            }

            @Override // io.grpc.internal.y
            public o93 h0(io.grpc.g gVar, p93.a aVar, int i, boolean z) {
                ro2 ro2VarV = this.H.v(aVar);
                p93[] p93VarArrD = GrpcUtil.d(ro2VarV, gVar, i, z);
                Context contextB = this.K.b();
                try {
                    return ManagedChannelImpl.this.O.f(this.F, gVar, ro2VarV, p93VarArrD);
                } finally {
                    this.K.f(contextB);
                }
            }

            @Override // io.grpc.internal.y
            public void i0() {
                ManagedChannelImpl.this.P.c(this);
            }

            @Override // io.grpc.internal.y
            public Status j0() {
                return ManagedChannelImpl.this.P.a(this);
            }
        }

        public i() {
        }

        @Override // io.grpc.internal.e.InterfaceC0615e
        public o93 a(MethodDescriptor<?, ?> methodDescriptor, ro2 ro2Var, io.grpc.g gVar, Context context) {
            if (ManagedChannelImpl.this.j0) {
                r.b bVar = (r.b) ro2Var.h(r.b.g);
                return new a(methodDescriptor, gVar, ro2Var, bVar == null ? null : bVar.e, bVar != null ? bVar.f : null, context);
            }
            p93[] p93VarArrD = GrpcUtil.d(ro2Var, gVar, 0, false);
            Context contextB = context.b();
            try {
                return ManagedChannelImpl.this.O.f(methodDescriptor, gVar, ro2Var, p93VarArrD);
            } finally {
                context.f(contextB);
            }
        }

        public /* synthetic */ i(ManagedChannelImpl managedChannelImpl, a aVar) {
            this();
        }
    }

    public static final class j<ReqT, RespT> extends io.grpc.e<ReqT, RespT> {
        public final bfa a;
        public final f43 b;
        public final Executor c;
        public final MethodDescriptor<ReqT, RespT> d;
        public final Context e;
        public ro2 f;
        public io.grpc.a<ReqT, RespT> g;

        public class a extends a74 {
            public final /* synthetic */ a.AbstractC0608a j;
            public final /* synthetic */ Status k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(a.AbstractC0608a abstractC0608a, Status status) {
                super(j.this.e);
                this.j = abstractC0608a;
                this.k = status;
            }

            @Override // com.oplus.aiunit.vision.a74
            public void a() {
                this.j.a(this.k, new io.grpc.g());
            }
        }

        public j(bfa bfaVar, f43 f43Var, Executor executor, MethodDescriptor<ReqT, RespT> methodDescriptor, ro2 ro2Var) {
            this.a = bfaVar;
            this.b = f43Var;
            this.d = methodDescriptor;
            executor = ro2Var.e() != null ? ro2Var.e() : executor;
            this.c = executor;
            this.f = ro2Var.q(executor);
            this.e = Context.e();
        }

        @Override // io.grpc.a
        public void a(String str, Throwable th) {
            io.grpc.a<ReqT, RespT> aVar = this.g;
            if (aVar != null) {
                aVar.a(str, th);
            }
        }

        @Override // io.grpc.a
        public void e(a.AbstractC0608a<RespT> abstractC0608a, io.grpc.g gVar) {
            bfa.b bVarA = this.a.a(new vne(this.d, gVar, this.f, ManagedChannelImpl.w0));
            Status statusC = bVarA.c();
            if (!statusC.p()) {
                h(abstractC0608a, GrpcUtil.h(statusC));
                this.g = ManagedChannelImpl.x0;
                return;
            }
            g93 g93VarB = bVarA.b();
            r.b bVarF = ((io.grpc.internal.r) bVarA.a()).f(this.d);
            if (bVarF != null) {
                this.f = this.f.u(r.b.g, bVarF);
            }
            if (g93VarB != null) {
                this.g = g93VarB.a(this.d, this.f, this.b);
            } else {
                this.g = this.b.c(this.d, this.f);
            }
            this.g.e(abstractC0608a, gVar);
        }

        @Override // io.grpc.e, com.oplus.aiunit.vision.f9e
        public io.grpc.a<ReqT, RespT> f() {
            return this.g;
        }

        public final void h(a.AbstractC0608a<RespT> abstractC0608a, Status status) {
            this.c.execute(new a(abstractC0608a, status));
        }
    }

    public final class k implements s.a {
        public k() {
        }

        @Override // io.grpc.internal.s.a
        public void a(Status status) {
            jse.z(ManagedChannelImpl.this.Q.get(), "Channel must have been shut down");
        }

        @Override // io.grpc.internal.s.a
        public void b() {
        }

        @Override // io.grpc.internal.s.a
        public fr0 c(fr0 fr0Var) {
            return fr0Var;
        }

        @Override // io.grpc.internal.s.a
        public void d() {
            jse.z(ManagedChannelImpl.this.Q.get(), "Channel must have been shut down");
            ManagedChannelImpl.this.S = true;
            ManagedChannelImpl.this.B0(false);
            ManagedChannelImpl.this.v0();
            ManagedChannelImpl.this.w0();
        }

        @Override // io.grpc.internal.s.a
        public void e(boolean z) {
            ManagedChannelImpl managedChannelImpl = ManagedChannelImpl.this;
            managedChannelImpl.m0.e(managedChannelImpl.O, z);
            if (z) {
                ManagedChannelImpl.this.s0();
            }
        }

        public /* synthetic */ k(ManagedChannelImpl managedChannelImpl, a aVar) {
            this();
        }
    }

    public static final class l implements Executor {
        public final hcd<? extends Executor> i;
        public Executor j;

        public l(hcd<? extends Executor> hcdVar) {
            this.i = (hcd) jse.t(hcdVar, "executorPool");
        }

        public synchronized Executor a() {
            try {
                if (this.j == null) {
                    this.j = (Executor) jse.u(this.i.a(), "%s.getObject()", this.j);
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.j;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a().execute(runnable);
        }

        public synchronized void release() {
            Executor executor = this.j;
            if (executor != null) {
                this.j = this.i.b(executor);
            }
        }
    }

    public final class m extends t5a<Object> {
        public m() {
        }

        @Override // com.oplus.aiunit.vision.t5a
        public void b() {
            ManagedChannelImpl.this.s0();
        }

        @Override // com.oplus.aiunit.vision.t5a
        public void c() {
            if (ManagedChannelImpl.this.Q.get()) {
                return;
            }
            ManagedChannelImpl.this.z0();
        }

        public /* synthetic */ m(ManagedChannelImpl managedChannelImpl, a aVar) {
            this();
        }
    }

    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ManagedChannelImpl.this.H == null) {
                return;
            }
            ManagedChannelImpl.this.r0();
        }

        public /* synthetic */ n(ManagedChannelImpl managedChannelImpl, a aVar) {
            this();
        }
    }

    public final class o extends oxa.e {
        public AutoConfiguredLoadBalancerFactory.b a;

        public final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ManagedChannelImpl.this.y0();
            }
        }

        public final class b implements Runnable {
            public final /* synthetic */ oxa.k i;
            public final /* synthetic */ ConnectivityState j;

            public b(oxa.k kVar, ConnectivityState connectivityState) {
                this.i = kVar;
                this.j = connectivityState;
            }

            @Override // java.lang.Runnable
            public void run() {
                o oVar = o.this;
                if (oVar != ManagedChannelImpl.this.H || ManagedChannelImpl.this.J) {
                    return;
                }
                ManagedChannelImpl.this.C0(this.i);
                if (this.j != ConnectivityState.SHUTDOWN) {
                    ManagedChannelImpl.this.Y.b(ChannelLogger.ChannelLogLevel.INFO, "Entering {0} state with picker: {1}", this.j, this.i);
                    ManagedChannelImpl.this.A.a(this.j);
                }
            }
        }

        public o() {
        }

        @Override // com.oplus.aiunit.vision.oxa.e
        public ChannelLogger b() {
            return ManagedChannelImpl.this.Y;
        }

        @Override // com.oplus.aiunit.vision.oxa.e
        public ScheduledExecutorService c() {
            return ManagedChannelImpl.this.m;
        }

        @Override // com.oplus.aiunit.vision.oxa.e
        public yhm d() {
            return ManagedChannelImpl.this.u;
        }

        @Override // com.oplus.aiunit.vision.oxa.e
        public void e() {
            ManagedChannelImpl.this.u.e();
            ManagedChannelImpl.this.u.execute(new a());
        }

        @Override // com.oplus.aiunit.vision.oxa.e
        public void f(ConnectivityState connectivityState, oxa.k kVar) {
            ManagedChannelImpl.this.u.e();
            jse.t(connectivityState, "newState");
            jse.t(kVar, "newPicker");
            ManagedChannelImpl.this.u.execute(new b(kVar, connectivityState));
        }

        @Override // com.oplus.aiunit.vision.oxa.e
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public q8 a(oxa.b bVar) {
            ManagedChannelImpl.this.u.e();
            jse.z(!ManagedChannelImpl.this.S, "Channel is being terminated");
            return ManagedChannelImpl.this.new s(bVar);
        }

        public /* synthetic */ o(ManagedChannelImpl managedChannelImpl, a aVar) {
            this();
        }
    }

    public final class p extends kpc.e {
        public final o a;
        public final kpc b;

        public final class a implements Runnable {
            public final /* synthetic */ Status i;

            public a(Status status) {
                this.i = status;
            }

            @Override // java.lang.Runnable
            public void run() {
                p.this.f(this.i);
            }
        }

        public final class b implements Runnable {
            public final /* synthetic */ kpc.g i;

            public b(kpc.g gVar) {
                this.i = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((z.b) this.i.b().b(z.e)).a(p.this.d(this.i));
            }
        }

        public p(o oVar, kpc kpcVar) {
            this.a = (o) jse.t(oVar, "helperImpl");
            this.b = (kpc) jse.t(kpcVar, "resolver");
        }

        @Override // com.oplus.aiunit.vision.kpc.e, com.oplus.aiunit.vision.kpc.f
        public void b(Status status) {
            jse.e(!status.p(), "the error status must not be OK");
            ManagedChannelImpl.this.u.execute(new a(status));
        }

        @Override // com.oplus.aiunit.vision.kpc.e
        public void c(kpc.g gVar) {
            ManagedChannelImpl.this.u.execute(new b(gVar));
        }

        @Override // com.oplus.aiunit.vision.kpc.e
        public Status d(kpc.g gVar) {
            io.grpc.internal.r rVar;
            ManagedChannelImpl.this.u.e();
            if (ManagedChannelImpl.this.F != this.b) {
                return Status.e;
            }
            i7l<List<dz6>> i7lVarA = gVar.a();
            if (!i7lVarA.e()) {
                f(i7lVarA.c());
                return i7lVarA.c();
            }
            List<dz6> listD = i7lVarA.d();
            ChannelLogger channelLogger = ManagedChannelImpl.this.Y;
            ChannelLogger.ChannelLogLevel channelLogLevel = ChannelLogger.ChannelLogLevel.DEBUG;
            channelLogger.b(channelLogLevel, "Resolved address: {0}, config={1}", listD, gVar.b());
            ResolutionState resolutionState = ManagedChannelImpl.this.b0;
            ResolutionState resolutionState2 = ResolutionState.SUCCESS;
            if (resolutionState != resolutionState2) {
                ManagedChannelImpl.this.Y.b(ChannelLogger.ChannelLogLevel.INFO, "Address resolved: {0}", listD);
                ManagedChannelImpl.this.b0 = resolutionState2;
            }
            kpc.c cVarC = gVar.c();
            bfa bfaVar = (bfa) gVar.b().b(bfa.a);
            io.grpc.internal.r rVar2 = (cVarC == null || cVarC.c() == null) ? null : (io.grpc.internal.r) cVarC.c();
            Status statusD = cVarC != null ? cVarC.d() : null;
            if (ManagedChannelImpl.this.f0) {
                if (rVar2 != null) {
                    if (bfaVar != null) {
                        ManagedChannelImpl.this.a0.n(bfaVar);
                        if (rVar2.c() != null) {
                            ManagedChannelImpl.this.Y.a(channelLogLevel, "Method configs in service config will be discarded due to presence ofconfig-selector");
                        }
                    } else {
                        ManagedChannelImpl.this.a0.n(rVar2.c());
                    }
                } else if (ManagedChannelImpl.this.d0 != null) {
                    rVar2 = ManagedChannelImpl.this.d0;
                    ManagedChannelImpl.this.a0.n(rVar2.c());
                    ManagedChannelImpl.this.Y.a(ChannelLogger.ChannelLogLevel.INFO, "Received no service config, using default service config");
                } else if (statusD == null) {
                    rVar2 = ManagedChannelImpl.u0;
                    ManagedChannelImpl.this.a0.n(null);
                } else {
                    if (!ManagedChannelImpl.this.e0) {
                        ManagedChannelImpl.this.Y.a(ChannelLogger.ChannelLogLevel.INFO, "Fallback to error due to invalid first service config without default config");
                        b(cVarC.d());
                        return cVarC.d();
                    }
                    rVar2 = ManagedChannelImpl.this.c0;
                }
                if (!rVar2.equals(ManagedChannelImpl.this.c0)) {
                    ManagedChannelImpl.this.Y.b(ChannelLogger.ChannelLogLevel.INFO, "Service config changed{0}", rVar2 == ManagedChannelImpl.u0 ? " to empty" : "");
                    ManagedChannelImpl.this.c0 = rVar2;
                    ManagedChannelImpl.this.n0.a = rVar2.g();
                }
                try {
                    ManagedChannelImpl.this.e0 = true;
                } catch (RuntimeException e) {
                    ManagedChannelImpl.q0.log(Level.WARNING, "[" + ManagedChannelImpl.this.b() + "] Unexpected exception from parsing service config", (Throwable) e);
                }
                rVar = rVar2;
            } else {
                if (rVar2 != null) {
                    ManagedChannelImpl.this.Y.a(ChannelLogger.ChannelLogLevel.INFO, "Service config from name resolver discarded by channel settings");
                }
                rVar = ManagedChannelImpl.this.d0 == null ? ManagedChannelImpl.u0 : ManagedChannelImpl.this.d0;
                if (bfaVar != null) {
                    ManagedChannelImpl.this.Y.a(ChannelLogger.ChannelLogLevel.INFO, "Config selector from name resolver discarded by channel settings");
                }
                ManagedChannelImpl.this.a0.n(rVar.c());
            }
            fr0 fr0VarB = gVar.b();
            if (this.a != ManagedChannelImpl.this.H) {
                return Status.e;
            }
            fr0.b bVarC = fr0VarB.d().c(bfa.a);
            Map<String, ?> mapD = rVar.d();
            if (mapD != null) {
                bVarC.d(oxa.b, mapD).a();
            }
            return this.a.a.d(oxa.i.d().b(i7lVarA.d()).c(bVarC.a()).d(rVar.e()).a());
        }

        public final void f(Status status) {
            ManagedChannelImpl.q0.log(Level.WARNING, "[{0}] Failed to resolve name. status={1}", new Object[]{ManagedChannelImpl.this.b(), status});
            ManagedChannelImpl.this.a0.l();
            ResolutionState resolutionState = ManagedChannelImpl.this.b0;
            ResolutionState resolutionState2 = ResolutionState.ERROR;
            if (resolutionState != resolutionState2) {
                ManagedChannelImpl.this.Y.b(ChannelLogger.ChannelLogLevel.WARNING, "Failed to resolve name: {0}", status);
                ManagedChannelImpl.this.b0 = resolutionState2;
            }
            if (this.a != ManagedChannelImpl.this.H) {
                return;
            }
            this.a.a.b(status);
        }
    }

    public class q extends f43 {
        public final AtomicReference<bfa> a;
        public final String b;
        public final f43 c;

        public class a extends f43 {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.f43
            public String a() {
                return q.this.b;
            }

            @Override // com.oplus.aiunit.vision.f43
            public <RequestT, ResponseT> io.grpc.a<RequestT, ResponseT> c(MethodDescriptor<RequestT, ResponseT> methodDescriptor, ro2 ro2Var) {
                return new io.grpc.internal.e(methodDescriptor, ManagedChannelImpl.this.t0(ro2Var), ro2Var, ManagedChannelImpl.this.n0, ManagedChannelImpl.this.T ? null : ManagedChannelImpl.this.k.o(), ManagedChannelImpl.this.W, null).B(ManagedChannelImpl.this.v).A(ManagedChannelImpl.this.w).z(ManagedChannelImpl.this.x);
            }
        }

        public final class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ManagedChannelImpl.this.L == null) {
                    if (q.this.a.get() == ManagedChannelImpl.v0) {
                        q.this.a.set(null);
                    }
                    ManagedChannelImpl.this.P.b(ManagedChannelImpl.s0);
                }
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ManagedChannelImpl.this.s0();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [ReqT, RespT] */
        public class d<ReqT, RespT> extends io.grpc.a<ReqT, RespT> {
            public d() {
            }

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
            public void d(ReqT reqt) {
            }

            @Override // io.grpc.a
            public void e(a.AbstractC0608a<RespT> abstractC0608a, io.grpc.g gVar) {
                abstractC0608a.a(ManagedChannelImpl.s0, new io.grpc.g());
            }
        }

        public class e implements Runnable {
            public final /* synthetic */ f i;

            public e(f fVar) {
                this.i = fVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (q.this.a.get() != ManagedChannelImpl.v0) {
                    this.i.r();
                    return;
                }
                if (ManagedChannelImpl.this.L == null) {
                    ManagedChannelImpl.this.L = new LinkedHashSet();
                    ManagedChannelImpl managedChannelImpl = ManagedChannelImpl.this;
                    managedChannelImpl.m0.e(managedChannelImpl.M, true);
                }
                ManagedChannelImpl.this.L.add(this.i);
            }
        }

        public final class f<ReqT, RespT> extends oi5<ReqT, RespT> {
            public final Context l;
            public final MethodDescriptor<ReqT, RespT> m;
            public final ro2 n;
            public final long o;

            public class a implements Runnable {
                public final /* synthetic */ Runnable i;

                public a(Runnable runnable) {
                    this.i = runnable;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.i.run();
                    f fVar = f.this;
                    ManagedChannelImpl.this.u.execute(new b());
                }
            }

            public final class b implements Runnable {
                public b() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (ManagedChannelImpl.this.L != null) {
                        ManagedChannelImpl.this.L.remove(f.this);
                        if (ManagedChannelImpl.this.L.isEmpty()) {
                            ManagedChannelImpl managedChannelImpl = ManagedChannelImpl.this;
                            managedChannelImpl.m0.e(managedChannelImpl.M, false);
                            ManagedChannelImpl.this.L = null;
                            if (ManagedChannelImpl.this.Q.get()) {
                                ManagedChannelImpl.this.P.b(ManagedChannelImpl.s0);
                            }
                        }
                    }
                }
            }

            public f(Context context, MethodDescriptor<ReqT, RespT> methodDescriptor, ro2 ro2Var) {
                super(ManagedChannelImpl.this.t0(ro2Var), ManagedChannelImpl.this.m, ro2Var.d());
                this.l = context;
                this.m = methodDescriptor;
                this.n = ro2Var;
                this.o = ManagedChannelImpl.this.k0.a();
            }

            @Override // com.oplus.aiunit.vision.oi5
            public void j() {
                super.j();
                ManagedChannelImpl.this.u.execute(new b());
            }

            public void r() {
                Context contextB = this.l.b();
                try {
                    io.grpc.a<ReqT, RespT> aVarK = q.this.k(this.m, this.n.u(p93.a, Long.valueOf(ManagedChannelImpl.this.k0.a() - this.o)));
                    this.l.f(contextB);
                    Runnable runnableP = p(aVarK);
                    if (runnableP == null) {
                        ManagedChannelImpl.this.u.execute(new b());
                    } else {
                        ManagedChannelImpl.this.t0(this.n).execute(new a(runnableP));
                    }
                } catch (Throwable th) {
                    this.l.f(contextB);
                    throw th;
                }
            }
        }

        public /* synthetic */ q(ManagedChannelImpl managedChannelImpl, String str, a aVar) {
            this(str);
        }

        @Override // com.oplus.aiunit.vision.f43
        public String a() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.f43
        public <ReqT, RespT> io.grpc.a<ReqT, RespT> c(MethodDescriptor<ReqT, RespT> methodDescriptor, ro2 ro2Var) {
            if (this.a.get() != ManagedChannelImpl.v0) {
                return k(methodDescriptor, ro2Var);
            }
            ManagedChannelImpl.this.u.execute(new c());
            if (this.a.get() != ManagedChannelImpl.v0) {
                return k(methodDescriptor, ro2Var);
            }
            if (ManagedChannelImpl.this.Q.get()) {
                return new d();
            }
            f fVar = new f(Context.e(), methodDescriptor, ro2Var);
            ManagedChannelImpl.this.u.execute(new e(fVar));
            return fVar;
        }

        public final <ReqT, RespT> io.grpc.a<ReqT, RespT> k(MethodDescriptor<ReqT, RespT> methodDescriptor, ro2 ro2Var) {
            bfa bfaVar = this.a.get();
            if (bfaVar == null) {
                return this.c.c(methodDescriptor, ro2Var);
            }
            if (!(bfaVar instanceof r.c)) {
                return new j(bfaVar, this.c, ManagedChannelImpl.this.n, methodDescriptor, ro2Var);
            }
            r.b bVarF = ((r.c) bfaVar).b.f(methodDescriptor);
            if (bVarF != null) {
                ro2Var = ro2Var.u(r.b.g, bVarF);
            }
            return this.c.c(methodDescriptor, ro2Var);
        }

        public void l() {
            if (this.a.get() == ManagedChannelImpl.v0) {
                if (ManagedChannelImpl.this.d0 == null) {
                    n(null);
                    return;
                }
                n(ManagedChannelImpl.this.d0.c());
                ManagedChannelImpl managedChannelImpl = ManagedChannelImpl.this;
                managedChannelImpl.c0 = managedChannelImpl.d0;
                ManagedChannelImpl.this.Y.a(ChannelLogger.ChannelLogLevel.ERROR, "Initial Name Resolution error, using default service config");
            }
        }

        public void m() {
            ManagedChannelImpl.this.u.execute(new b());
        }

        public void n(bfa bfaVar) {
            bfa bfaVar2 = this.a.get();
            this.a.set(bfaVar);
            if (bfaVar2 != ManagedChannelImpl.v0 || ManagedChannelImpl.this.L == null) {
                return;
            }
            Iterator it = ManagedChannelImpl.this.L.iterator();
            while (it.hasNext()) {
                ((f) it.next()).r();
            }
        }

        public q(String str) {
            this.a = new AtomicReference<>(ManagedChannelImpl.v0);
            this.c = new a();
            this.b = (String) jse.t(str, "authority");
        }
    }

    public static final class r implements ScheduledExecutorService, AutoCloseable {
        public final ScheduledExecutorService i;

        public /* synthetic */ r(ScheduledExecutorService scheduledExecutorService, a aVar) {
            this(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.i.awaitTermination(j, timeUnit);
        }

        @Override // java.lang.AutoCloseable
        public /* synthetic */ void close() throws InterruptedException {
            ro8.a(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.i.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
            return this.i.invokeAll(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
            return (T) this.i.invokeAny(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isShutdown() {
            return this.i.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public boolean isTerminated() {
            return this.i.isTerminated();
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public <V> ScheduledFuture<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit) {
            return this.i.schedule(callable, j, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            return this.i.scheduleAtFixedRate(runnable, j, j2, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
            return this.i.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public void shutdown() {
            throw new UnsupportedOperationException("Restricted: shutdown() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public List<Runnable> shutdownNow() {
            throw new UnsupportedOperationException("Restricted: shutdownNow() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Callable<T> callable) {
            return this.i.submit(callable);
        }

        public r(ScheduledExecutorService scheduledExecutorService) {
            this.i = (ScheduledExecutorService) jse.t(scheduledExecutorService, "delegate");
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException {
            return this.i.invokeAll(collection, j, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (T) this.i.invokeAny(collection, j, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public ScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            return this.i.schedule(runnable, j, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public Future<?> submit(Runnable runnable) {
            return this.i.submit(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public <T> Future<T> submit(Runnable runnable, T t) {
            return this.i.submit(runnable, t);
        }
    }

    public final class s extends q8 {
        public final oxa.b a;
        public final lfa b;
        public final j43 c;
        public final ChannelTracer d;
        public List<dz6> e;
        public io.grpc.internal.o f;
        public boolean g;
        public boolean h;
        public yhm.d i;

        public final class a extends o.j {
            public final /* synthetic */ oxa.l a;

            public a(oxa.l lVar) {
                this.a = lVar;
            }

            @Override // io.grpc.internal.o.j
            public void a(io.grpc.internal.o oVar) {
                ManagedChannelImpl.this.m0.e(oVar, true);
            }

            @Override // io.grpc.internal.o.j
            public void b(io.grpc.internal.o oVar) {
                ManagedChannelImpl.this.m0.e(oVar, false);
            }

            @Override // io.grpc.internal.o.j
            public void c(io.grpc.internal.o oVar, az3 az3Var) {
                jse.z(this.a != null, "listener is null");
                this.a.a(az3Var);
            }

            @Override // io.grpc.internal.o.j
            public void d(io.grpc.internal.o oVar) {
                ManagedChannelImpl.this.K.remove(oVar);
                ManagedChannelImpl.this.Z.j(oVar);
                ManagedChannelImpl.this.w0();
            }
        }

        public final class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                s.this.f.g(ManagedChannelImpl.t0);
            }
        }

        public s(oxa.b bVar) {
            jse.t(bVar, "args");
            this.e = bVar.a();
            if (ManagedChannelImpl.this.c != null) {
                bVar = bVar.e().e(j(bVar.a())).c();
            }
            this.a = bVar;
            lfa lfaVarB = lfa.b("Subchannel", ManagedChannelImpl.this.a());
            this.b = lfaVarB;
            ChannelTracer channelTracer = new ChannelTracer(lfaVarB, ManagedChannelImpl.this.t, ManagedChannelImpl.this.s.a(), "Subchannel for " + bVar.a());
            this.d = channelTracer;
            this.c = new j43(channelTracer, ManagedChannelImpl.this.s);
        }

        @Override // com.oplus.aiunit.vision.oxa.j
        public List<dz6> b() {
            ManagedChannelImpl.this.u.e();
            jse.z(this.g, "not started");
            return this.e;
        }

        @Override // com.oplus.aiunit.vision.oxa.j
        public fr0 c() {
            return this.a.b();
        }

        @Override // com.oplus.aiunit.vision.oxa.j
        public ChannelLogger d() {
            return this.c;
        }

        @Override // com.oplus.aiunit.vision.oxa.j
        public Object e() {
            jse.z(this.g, "Subchannel is not started");
            return this.f;
        }

        @Override // com.oplus.aiunit.vision.oxa.j
        public void f() {
            ManagedChannelImpl.this.u.e();
            jse.z(this.g, "not started");
            this.f.a();
        }

        @Override // com.oplus.aiunit.vision.oxa.j
        public void g() {
            yhm.d dVar;
            ManagedChannelImpl.this.u.e();
            if (this.f == null) {
                this.h = true;
                return;
            }
            if (!this.h) {
                this.h = true;
            } else {
                if (!ManagedChannelImpl.this.S || (dVar = this.i) == null) {
                    return;
                }
                dVar.a();
                this.i = null;
            }
            if (ManagedChannelImpl.this.S) {
                this.f.g(ManagedChannelImpl.s0);
            } else {
                this.i = ManagedChannelImpl.this.u.c(new b1b(new b()), 5L, TimeUnit.SECONDS, ManagedChannelImpl.this.k.o());
            }
        }

        @Override // com.oplus.aiunit.vision.oxa.j
        public void h(oxa.l lVar) {
            ManagedChannelImpl.this.u.e();
            jse.z(!this.g, "already started");
            jse.z(!this.h, "already shutdown");
            jse.z(!ManagedChannelImpl.this.S, "Channel is being terminated");
            this.g = true;
            io.grpc.internal.o oVar = new io.grpc.internal.o(this.a, ManagedChannelImpl.this.a(), ManagedChannelImpl.this.E, ManagedChannelImpl.this.B, ManagedChannelImpl.this.k, ManagedChannelImpl.this.k.o(), ManagedChannelImpl.this.y, ManagedChannelImpl.this.u, new a(lVar), ManagedChannelImpl.this.Z, ManagedChannelImpl.this.V.create(), this.d, this.b, this.c, ManagedChannelImpl.this.D);
            ManagedChannelImpl.this.X.e(new InternalChannelz$ChannelTrace$Event.a().b("Child Subchannel started").c(InternalChannelz$ChannelTrace$Event.Severity.CT_INFO).e(ManagedChannelImpl.this.s.a()).d(oVar).a());
            this.f = oVar;
            ManagedChannelImpl.this.Z.d(oVar);
            ManagedChannelImpl.this.K.add(oVar);
        }

        @Override // com.oplus.aiunit.vision.oxa.j
        public void i(List<dz6> list) {
            ManagedChannelImpl.this.u.e();
            this.e = list;
            if (ManagedChannelImpl.this.c != null) {
                list = j(list);
            }
            this.f.U(list);
        }

        public final List<dz6> j(List<dz6> list) {
            ArrayList arrayList = new ArrayList();
            for (dz6 dz6Var : list) {
                arrayList.add(new dz6(dz6Var.a(), dz6Var.b().d().c(dz6.d).a()));
            }
            return Collections.unmodifiableList(arrayList);
        }

        public String toString() {
            return this.b.toString();
        }
    }

    static {
        Status status = Status.t;
        f135r0 = status.r("Channel shutdownNow invoked");
        s0 = status.r("Channel shutdown invoked");
        t0 = status.r("Subchannel shutdown invoked");
        u0 = io.grpc.internal.r.a();
        v0 = new a();
        w0 = new e();
        x0 = new h();
    }

    public ManagedChannelImpl(io.grpc.internal.q qVar, io.grpc.internal.f fVar, URI uri, lpc lpcVar, a.InterfaceC0612a interfaceC0612a, hcd<? extends Executor> hcdVar, hxl<mfl> hxlVar, List<g93> list, len lenVar) {
        a aVar;
        yhm yhmVar = new yhm(new f());
        this.u = yhmVar;
        this.A = new bz3();
        this.K = new HashSet(16, 0.75f);
        this.M = new Object();
        this.N = new HashSet(1, 0.75f);
        a aVar2 = null;
        this.P = new t(this, aVar2);
        this.Q = new AtomicBoolean(false);
        this.U = new CountDownLatch(1);
        this.b0 = ResolutionState.NO_RESOLUTION;
        this.c0 = u0;
        this.e0 = false;
        this.g0 = new y.t();
        this.k0 = k75.j();
        k kVar = new k(this, aVar2);
        this.l0 = kVar;
        this.m0 = new m(this, aVar2);
        i iVar = new i(this, aVar2);
        this.n0 = iVar;
        String str = (String) jse.t(qVar.f, TypedValues.AttributesType.S_TARGET);
        this.b = str;
        lfa lfaVarB = lfa.b("Channel", str);
        this.a = lfaVarB;
        this.s = (len) jse.t(lenVar, "timeProvider");
        hcd<? extends Executor> hcdVar2 = (hcd) jse.t(qVar.a, "executorPool");
        this.o = hcdVar2;
        Executor executor = (Executor) jse.t(hcdVar2.a(), "executor");
        this.n = executor;
        this.j = qVar.g;
        this.i = fVar;
        l lVar = new l((hcd) jse.t(qVar.b, "offloadExecutorPool"));
        this.r = lVar;
        io.grpc.internal.c cVar = new io.grpc.internal.c(fVar, qVar.h, lVar);
        this.k = cVar;
        this.l = new io.grpc.internal.c(fVar, null, lVar);
        r rVar = new r(cVar.o(), null);
        this.m = rVar;
        this.t = qVar.x;
        ChannelTracer channelTracer = new ChannelTracer(lfaVarB, qVar.x, lenVar.a(), "Channel for '" + str + "'");
        this.X = channelTracer;
        j43 j43Var = new j43(channelTracer, lenVar);
        this.Y = j43Var;
        u3f u3fVar = qVar.A;
        u3fVar = u3fVar == null ? GrpcUtil.q : u3fVar;
        boolean z = qVar.v;
        this.j0 = z;
        AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory = new AutoConfiguredLoadBalancerFactory(qVar.m);
        this.h = autoConfiguredLoadBalancerFactory;
        this.d = qVar.d;
        this.e = (URI) jse.t(uri, "targetUri");
        this.f = (lpc) jse.t(lpcVar, "nameResolverProvider");
        kph kphVar = new kph(z, qVar.r, qVar.s, autoConfiguredLoadBalancerFactory);
        String str2 = qVar.l;
        this.c = str2;
        r8c r8cVar = new r8c(qVar.H, p8c.a());
        this.p0 = r8cVar;
        kpc.b.a aVarO = kpc.b.g().n(qVar.d()).r(u3fVar).u(yhmVar).s(rVar).t(kphVar).m(j43Var).p(lVar).q(str2).o(r8cVar);
        qVar.c(aVarO);
        kpc.b bVarK = aVarO.k();
        this.g = bVarK;
        this.F = u0(uri, str2, lpcVar, bVarK);
        this.p = (hcd) jse.t(hcdVar, "balancerRpcExecutorPool");
        this.q = new l(hcdVar);
        io.grpc.internal.g gVar = new io.grpc.internal.g(executor, yhmVar);
        this.O = gVar;
        gVar.d(kVar);
        this.B = interfaceC0612a;
        Map<String, ?> map = qVar.y;
        if (map != null) {
            kpc.c cVarA = kphVar.a(map);
            jse.C(cVarA.d() == null, "Default config is invalid: %s", cVarA.d());
            io.grpc.internal.r rVar2 = (io.grpc.internal.r) cVarA.c();
            this.d0 = rVar2;
            iVar.a = rVar2.g();
            aVar = null;
        } else {
            aVar = null;
            this.d0 = null;
        }
        boolean z2 = qVar.z;
        this.f0 = z2;
        q qVar2 = new q(this, this.F.getServiceAuthority(), aVar);
        this.a0 = qVar2;
        this.C = io.grpc.c.a(qVar2, list);
        this.D = new ArrayList(qVar.e);
        this.y = (hxl) jse.t(hxlVar, "stopwatchSupplier");
        long j2 = qVar.q;
        if (j2 == -1) {
            this.z = j2;
        } else {
            jse.j(j2 >= io.grpc.internal.q.M, "invalid idleTimeoutMillis %s", j2);
            this.z = qVar.q;
        }
        this.o0 = new yzg(new n(this, null), yhmVar, cVar.o(), hxlVar.get());
        this.v = qVar.n;
        this.w = (s85) jse.t(qVar.o, "decompressorRegistry");
        this.x = (rq3) jse.t(qVar.p, "compressorRegistry");
        this.E = qVar.k;
        this.i0 = qVar.t;
        this.h0 = qVar.u;
        c cVar2 = new c(lenVar);
        this.V = cVar2;
        this.W = cVar2.create();
        InternalChannelz internalChannelz = (InternalChannelz) jse.s(qVar.w);
        this.Z = internalChannelz;
        internalChannelz.c(this);
        if (z2) {
            return;
        }
        if (this.d0 != null) {
            j43Var.a(ChannelLogger.ChannelLogLevel.INFO, "Service config look-up disabled, using default service config");
        }
        this.e0 = true;
    }

    public static kpc u0(URI uri, String str, lpc lpcVar, kpc.b bVar) {
        kpc kpcVarNewNameResolver = lpcVar.newNameResolver(uri, bVar);
        if (kpcVarNewNameResolver != null) {
            z zVar = new z(kpcVarNewNameResolver, new io.grpc.internal.b(new j.a(), bVar.d(), bVar.f()), bVar.f());
            return str == null ? zVar : new g(zVar, str);
        }
        throw new IllegalArgumentException("cannot create a NameResolver for " + uri);
    }

    @Override // com.oplus.aiunit.vision.n8b
    /* renamed from: A0, reason: merged with bridge method [inline-methods] */
    public ManagedChannelImpl h() {
        this.Y.a(ChannelLogger.ChannelLogLevel.DEBUG, "shutdown() called");
        if (!this.Q.compareAndSet(false, true)) {
            return this;
        }
        this.u.execute(new d());
        this.a0.m();
        this.u.execute(new b());
        return this;
    }

    public final void B0(boolean z) {
        this.u.e();
        if (z) {
            jse.z(this.G, "nameResolver is not started");
            jse.z(this.H != null, "lbHelper is null");
        }
        kpc kpcVar = this.F;
        if (kpcVar != null) {
            kpcVar.shutdown();
            this.G = false;
            if (z) {
                this.F = u0(this.e, this.c, this.f, this.g);
            } else {
                this.F = null;
            }
        }
        o oVar = this.H;
        if (oVar != null) {
            oVar.a.c();
            this.H = null;
        }
        this.I = null;
    }

    public final void C0(oxa.k kVar) {
        this.I = kVar;
        this.O.q(kVar);
    }

    @Override // com.oplus.aiunit.vision.f43
    public String a() {
        return this.C.a();
    }

    @Override // com.oplus.aiunit.vision.pfa
    public lfa b() {
        return this.a;
    }

    @Override // com.oplus.aiunit.vision.f43
    public <ReqT, RespT> io.grpc.a<ReqT, RespT> c(MethodDescriptor<ReqT, RespT> methodDescriptor, ro2 ro2Var) {
        return this.C.c(methodDescriptor, ro2Var);
    }

    public final void q0(boolean z) {
        this.o0.i(z);
    }

    public final void r0() {
        B0(true);
        this.O.q(null);
        this.Y.a(ChannelLogger.ChannelLogLevel.INFO, "Entering IDLE state");
        this.A.a(ConnectivityState.IDLE);
        if (this.m0.a(this.M, this.O)) {
            s0();
        }
    }

    public void s0() {
        this.u.e();
        if (this.Q.get() || this.J) {
            return;
        }
        if (this.m0.d()) {
            q0(false);
        } else {
            z0();
        }
        if (this.H != null) {
            return;
        }
        this.Y.a(ChannelLogger.ChannelLogLevel.INFO, "Exiting idle mode");
        o oVar = new o(this, null);
        oVar.a = this.h.e(oVar);
        this.H = oVar;
        this.A.a(ConnectivityState.CONNECTING);
        this.F.start((kpc.e) new p(oVar, this.F));
        this.G = true;
    }

    public final Executor t0(ro2 ro2Var) {
        Executor executorE = ro2Var.e();
        return executorE == null ? this.n : executorE;
    }

    public String toString() {
        return com.google.common.base.a.c(this).c("logId", this.a.d()).d(TypedValues.AttributesType.S_TARGET, this.b).toString();
    }

    public final void v0() {
        if (this.R) {
            Iterator<io.grpc.internal.o> it = this.K.iterator();
            while (it.hasNext()) {
                it.next().e(f135r0);
            }
            Iterator<u> it2 = this.N.iterator();
            while (it2.hasNext()) {
                it2.next().i().e(f135r0);
            }
        }
    }

    public final void w0() {
        if (!this.T && this.Q.get() && this.K.isEmpty() && this.N.isEmpty()) {
            this.Y.a(ChannelLogger.ChannelLogLevel.INFO, "Terminated");
            this.Z.i(this);
            this.o.b(this.n);
            this.q.release();
            this.r.release();
            this.k.close();
            this.T = true;
            this.U.countDown();
        }
    }

    public void x0(Throwable th) {
        if (this.J) {
            return;
        }
        this.J = true;
        try {
            q0(true);
            B0(false);
        } finally {
            C0(new oxa.d(oxa.g.g(Status.s.r("Panic! This is a bug!").q(th))));
            this.a0.n(null);
            this.Y.a(ChannelLogger.ChannelLogLevel.ERROR, "PANIC! Entering TRANSIENT_FAILURE");
            this.A.a(ConnectivityState.TRANSIENT_FAILURE);
        }
    }

    public final void y0() {
        this.u.e();
        if (this.G) {
            this.F.refresh();
        }
    }

    public final void z0() {
        long j2 = this.z;
        if (j2 == -1) {
            return;
        }
        this.o0.k(j2, TimeUnit.MILLISECONDS);
    }

    public final class t {
        public final Object a;
        public Collection<o93> b;
        public Status c;

        public t() {
            this.a = new Object();
            this.b = new HashSet();
        }

        public Status a(y<?> yVar) {
            synchronized (this.a) {
                try {
                    Status status = this.c;
                    if (status != null) {
                        return status;
                    }
                    this.b.add(yVar);
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void b(Status status) {
            synchronized (this.a) {
                try {
                    if (this.c != null) {
                        return;
                    }
                    this.c = status;
                    boolean zIsEmpty = this.b.isEmpty();
                    if (zIsEmpty) {
                        ManagedChannelImpl.this.O.g(status);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void c(y<?> yVar) {
            Status status;
            synchronized (this.a) {
                try {
                    this.b.remove(yVar);
                    if (this.b.isEmpty()) {
                        status = this.c;
                        this.b = new HashSet();
                    } else {
                        status = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (status != null) {
                ManagedChannelImpl.this.O.g(status);
            }
        }

        public /* synthetic */ t(ManagedChannelImpl managedChannelImpl, a aVar) {
            this();
        }
    }
}
