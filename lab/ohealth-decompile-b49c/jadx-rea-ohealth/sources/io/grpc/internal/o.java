package io.grpc.internal;

import com.oplus.aiunit.vision.az3;
import com.oplus.aiunit.vision.dz6;
import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.hxl;
import com.oplus.aiunit.vision.j43;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.kfa;
import com.oplus.aiunit.vision.lfa;
import com.oplus.aiunit.vision.lx3;
import com.oplus.aiunit.vision.mfl;
import com.oplus.aiunit.vision.nun;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.oxa;
import com.oplus.aiunit.vision.p93;
import com.oplus.aiunit.vision.ro2;
import com.oplus.aiunit.vision.t5a;
import com.oplus.aiunit.vision.t93;
import com.oplus.aiunit.vision.u48;
import com.oplus.aiunit.vision.u93;
import com.oplus.aiunit.vision.yhm;
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import io.grpc.HttpConnectProxiedSocketAddress;
import io.grpc.InternalChannelz;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.a;
import io.grpc.internal.f;
import io.grpc.internal.s;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public final class o implements kfa<Object>, nun {
    public Status A;
    public volatile fr0 B;
    public final lfa a;
    public final String b;
    public final String c;
    public final a.InterfaceC0612a d;
    public final j e;
    public final io.grpc.internal.f f;
    public final ScheduledExecutorService g;
    public final InternalChannelz h;
    public final io.grpc.internal.d i;
    public final ChannelTracer j;
    public final ChannelLogger k;
    public final boolean l;
    public final List<u93> m;
    public final yhm n;
    public final k o;
    public volatile List<dz6> p;
    public io.grpc.internal.a q;
    public final mfl r;
    public yhm.d s;
    public yhm.d t;
    public s u;
    public lx3 x;
    public volatile s y;
    public final Collection<lx3> v = new ArrayList();
    public final t5a<lx3> w = new a();
    public volatile az3 z = az3.a(ConnectivityState.IDLE);

    public class a extends t5a<lx3> {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.t5a
        public void b() {
            o.this.e.a(o.this);
        }

        @Override // com.oplus.aiunit.vision.t5a
        public void c() {
            o.this.e.b(o.this);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.s = null;
            o.this.k.a(ChannelLogger.ChannelLogLevel.INFO, "CONNECTING after backoff");
            o.this.N(ConnectivityState.CONNECTING);
            o.this.T();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o.this.z.c() == ConnectivityState.IDLE) {
                o.this.k.a(ChannelLogger.ChannelLogLevel.INFO, "CONNECTING as requested");
                o.this.N(ConnectivityState.CONNECTING);
                o.this.T();
            }
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ List i;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                s sVar = o.this.u;
                o.this.t = null;
                o.this.u = null;
                sVar.g(Status.t.r("InternalSubchannel closed transport due to address change"));
            }
        }

        public d(List list) {
            this.i = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            s sVar;
            SocketAddress socketAddressA = o.this.o.a();
            o.this.o.h(this.i);
            o.this.p = this.i;
            ConnectivityState connectivityStateC = o.this.z.c();
            ConnectivityState connectivityState = ConnectivityState.READY;
            if ((connectivityStateC != connectivityState && o.this.z.c() != ConnectivityState.CONNECTING) || o.this.o.g(socketAddressA)) {
                sVar = null;
            } else if (o.this.z.c() == connectivityState) {
                sVar = o.this.y;
                o.this.y = null;
                o.this.o.f();
                o.this.N(ConnectivityState.IDLE);
            } else {
                o.this.x.g(Status.t.r("InternalSubchannel closed pending transport due to address change"));
                o.this.x = null;
                o.this.o.f();
                o.this.T();
                sVar = null;
            }
            if (sVar != null) {
                if (o.this.t != null) {
                    o.this.u.g(Status.t.r("InternalSubchannel closed transport early due to address change"));
                    o.this.t.a();
                    o.this.t = null;
                    o.this.u = null;
                }
                o.this.u = sVar;
                o oVar = o.this;
                oVar.t = oVar.n.c(new a(), 5L, TimeUnit.SECONDS, o.this.g);
            }
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ Status i;

        public e(Status status) {
            this.i = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            ConnectivityState connectivityStateC = o.this.z.c();
            ConnectivityState connectivityState = ConnectivityState.SHUTDOWN;
            if (connectivityStateC == connectivityState) {
                return;
            }
            o.this.A = this.i;
            s sVar = o.this.y;
            lx3 lx3Var = o.this.x;
            o.this.y = null;
            o.this.x = null;
            o.this.N(connectivityState);
            o.this.o.f();
            if (o.this.v.isEmpty()) {
                o.this.P();
            }
            o.this.L();
            if (o.this.t != null) {
                o.this.t.a();
                o.this.u.g(this.i);
                o.this.t = null;
                o.this.u = null;
            }
            if (sVar != null) {
                sVar.g(this.i);
            }
            if (lx3Var != null) {
                lx3Var.g(this.i);
            }
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.k.a(ChannelLogger.ChannelLogLevel.INFO, "Terminated");
            o.this.e.d(o.this);
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ lx3 i;
        public final /* synthetic */ boolean j;

        public g(lx3 lx3Var, boolean z) {
            this.i = lx3Var;
            this.j = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            o.this.w.e(this.i, this.j);
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ Status i;

        public h(Status status) {
            this.i = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = new ArrayList(o.this.v).iterator();
            while (it.hasNext()) {
                ((s) it.next()).e(this.i);
            }
        }
    }

    public static final class i extends n {
        public final lx3 a;
        public final io.grpc.internal.d b;

        public class a extends u48 {
            public final /* synthetic */ o93 a;

            /* renamed from: io.grpc.internal.o$i$a$a, reason: collision with other inner class name */
            public class C0617a extends io.grpc.internal.m {
                public final /* synthetic */ ClientStreamListener a;

                public C0617a(ClientStreamListener clientStreamListener) {
                    this.a = clientStreamListener;
                }

                @Override // io.grpc.internal.m, io.grpc.internal.ClientStreamListener
                public void d(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.g gVar) {
                    i.this.b.a(status.p());
                    super.d(status, rpcProgress, gVar);
                }

                @Override // io.grpc.internal.m
                public ClientStreamListener e() {
                    return this.a;
                }
            }

            public a(o93 o93Var) {
                this.a = o93Var;
            }

            @Override // com.oplus.aiunit.vision.u48, com.oplus.aiunit.vision.o93
            public void n(ClientStreamListener clientStreamListener) {
                i.this.b.b();
                super.n(new C0617a(clientStreamListener));
            }

            @Override // com.oplus.aiunit.vision.u48
            public o93 o() {
                return this.a;
            }
        }

        public /* synthetic */ i(lx3 lx3Var, io.grpc.internal.d dVar, a aVar) {
            this(lx3Var, dVar);
        }

        @Override // io.grpc.internal.n
        public lx3 a() {
            return this.a;
        }

        @Override // io.grpc.internal.n, com.oplus.aiunit.vision.t93
        public o93 f(MethodDescriptor<?, ?> methodDescriptor, io.grpc.g gVar, ro2 ro2Var, p93[] p93VarArr) {
            return new a(super.f(methodDescriptor, gVar, ro2Var, p93VarArr));
        }

        public i(lx3 lx3Var, io.grpc.internal.d dVar) {
            this.a = lx3Var;
            this.b = dVar;
        }
    }

    public static abstract class j {
        public abstract void a(o oVar);

        public abstract void b(o oVar);

        public abstract void c(o oVar, az3 az3Var);

        public abstract void d(o oVar);
    }

    public static final class k {
        public List<dz6> a;
        public int b;
        public int c;

        public k(List<dz6> list) {
            this.a = list;
        }

        public SocketAddress a() {
            return this.a.get(this.b).a().get(this.c);
        }

        public fr0 b() {
            return this.a.get(this.b).b();
        }

        public void c() {
            dz6 dz6Var = this.a.get(this.b);
            int i = this.c + 1;
            this.c = i;
            if (i >= dz6Var.a().size()) {
                this.b++;
                this.c = 0;
            }
        }

        public boolean d() {
            return this.b == 0 && this.c == 0;
        }

        public boolean e() {
            return this.b < this.a.size();
        }

        public void f() {
            this.b = 0;
            this.c = 0;
        }

        public boolean g(SocketAddress socketAddress) {
            for (int i = 0; i < this.a.size(); i++) {
                int iIndexOf = this.a.get(i).a().indexOf(socketAddress);
                if (iIndexOf != -1) {
                    this.b = i;
                    this.c = iIndexOf;
                    return true;
                }
            }
            return false;
        }

        public void h(List<dz6> list) {
            this.a = list;
            f();
        }
    }

    public class l implements s.a {
        public final lx3 a;
        public boolean b = false;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.q = null;
                if (o.this.A != null) {
                    jse.z(o.this.y == null, "Unexpected non-null activeTransport");
                    l lVar = l.this;
                    lVar.a.g(o.this.A);
                    return;
                }
                lx3 lx3Var = o.this.x;
                l lVar2 = l.this;
                lx3 lx3Var2 = lVar2.a;
                if (lx3Var == lx3Var2) {
                    o.this.y = lx3Var2;
                    o.this.x = null;
                    o oVar = o.this;
                    oVar.B = oVar.o.b();
                    o.this.N(ConnectivityState.READY);
                }
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ Status i;

            public b(Status status) {
                this.i = status;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (o.this.z.c() == ConnectivityState.SHUTDOWN) {
                    return;
                }
                s sVar = o.this.y;
                l lVar = l.this;
                if (sVar == lVar.a) {
                    o.this.y = null;
                    o.this.o.f();
                    o.this.N(ConnectivityState.IDLE);
                    return;
                }
                lx3 lx3Var = o.this.x;
                l lVar2 = l.this;
                if (lx3Var == lVar2.a) {
                    jse.C(o.this.z.c() == ConnectivityState.CONNECTING, "Expected state is CONNECTING, actual state is %s", o.this.z.c());
                    o.this.o.c();
                    if (o.this.o.e()) {
                        o.this.T();
                        return;
                    }
                    o.this.x = null;
                    o.this.o.f();
                    o.this.S(this.i);
                }
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.v.remove(l.this.a);
                if (o.this.z.c() == ConnectivityState.SHUTDOWN && o.this.v.isEmpty()) {
                    o.this.P();
                }
            }
        }

        public l(lx3 lx3Var) {
            this.a = lx3Var;
        }

        @Override // io.grpc.internal.s.a
        public void a(Status status) {
            o.this.k.b(ChannelLogger.ChannelLogLevel.INFO, "{0} SHUTDOWN with {1}", this.a.b(), o.this.R(status));
            this.b = true;
            o.this.n.execute(new b(status));
        }

        @Override // io.grpc.internal.s.a
        public void b() {
            o.this.k.a(ChannelLogger.ChannelLogLevel.INFO, "READY");
            o.this.n.execute(new a());
        }

        @Override // io.grpc.internal.s.a
        public fr0 c(fr0 fr0Var) {
            for (u93 u93Var : o.this.m) {
                fr0Var = (fr0) jse.u(u93Var.a(fr0Var), "Filter %s returned null", u93Var);
            }
            return fr0Var;
        }

        @Override // io.grpc.internal.s.a
        public void d() {
            jse.z(this.b, "transportShutdown() must be called before transportTerminated().");
            o.this.k.b(ChannelLogger.ChannelLogLevel.INFO, "{0} Terminated", this.a.b());
            o.this.h.h(this.a);
            o.this.Q(this.a, false);
            Iterator it = o.this.m.iterator();
            while (it.hasNext()) {
                ((u93) it.next()).b(this.a.getAttributes());
            }
            o.this.n.execute(new c());
        }

        @Override // io.grpc.internal.s.a
        public void e(boolean z) {
            o.this.Q(this.a, z);
        }
    }

    public static final class m extends ChannelLogger {
        public lfa a;

        @Override // io.grpc.ChannelLogger
        public void a(ChannelLogger.ChannelLogLevel channelLogLevel, String str) {
            j43.d(this.a, channelLogLevel, str);
        }

        @Override // io.grpc.ChannelLogger
        public void b(ChannelLogger.ChannelLogLevel channelLogLevel, String str, Object... objArr) {
            j43.e(this.a, channelLogLevel, str, objArr);
        }
    }

    public o(oxa.b bVar, String str, String str2, a.InterfaceC0612a interfaceC0612a, io.grpc.internal.f fVar, ScheduledExecutorService scheduledExecutorService, hxl<mfl> hxlVar, yhm yhmVar, j jVar, InternalChannelz internalChannelz, io.grpc.internal.d dVar, ChannelTracer channelTracer, lfa lfaVar, ChannelLogger channelLogger, List<u93> list) {
        List<dz6> listA = bVar.a();
        jse.t(listA, "addressGroups");
        jse.e(!listA.isEmpty(), "addressGroups is empty");
        M(listA, "addressGroups contains null entry");
        List<dz6> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(listA));
        this.p = listUnmodifiableList;
        this.o = new k(listUnmodifiableList);
        this.b = str;
        this.c = str2;
        this.d = interfaceC0612a;
        this.f = fVar;
        this.g = scheduledExecutorService;
        this.r = hxlVar.get();
        this.n = yhmVar;
        this.e = jVar;
        this.h = internalChannelz;
        this.i = dVar;
        this.j = (ChannelTracer) jse.t(channelTracer, "channelTracer");
        this.a = (lfa) jse.t(lfaVar, "logId");
        this.k = (ChannelLogger) jse.t(channelLogger, "channelLogger");
        this.m = list;
        this.l = ((Boolean) bVar.c(oxa.d)).booleanValue();
    }

    public static void M(List<?> list, String str) {
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            jse.t(it.next(), str);
        }
    }

    public final void L() {
        this.n.e();
        yhm.d dVar = this.s;
        if (dVar != null) {
            dVar.a();
            this.s = null;
            this.q = null;
        }
    }

    public final void N(ConnectivityState connectivityState) {
        this.n.e();
        O(az3.a(connectivityState));
    }

    public final void O(az3 az3Var) {
        this.n.e();
        if (this.z.c() != az3Var.c()) {
            jse.z(this.z.c() != ConnectivityState.SHUTDOWN, "Cannot transition out of SHUTDOWN to " + az3Var);
            if (this.l && az3Var.c() == ConnectivityState.TRANSIENT_FAILURE) {
                this.z = az3.a(ConnectivityState.IDLE);
            } else {
                this.z = az3Var;
            }
            this.e.c(this, az3Var);
        }
    }

    public final void P() {
        this.n.execute(new f());
    }

    public final void Q(lx3 lx3Var, boolean z) {
        this.n.execute(new g(lx3Var, z));
    }

    public final String R(Status status) {
        StringBuilder sb = new StringBuilder();
        sb.append(status.n());
        if (status.o() != null) {
            sb.append("(");
            sb.append(status.o());
            sb.append(")");
        }
        if (status.m() != null) {
            sb.append("[");
            sb.append(status.m());
            sb.append("]");
        }
        return sb.toString();
    }

    public final void S(Status status) {
        this.n.e();
        O(az3.b(status));
        if (this.l) {
            return;
        }
        if (this.q == null) {
            this.q = this.d.get();
        }
        long jA = this.q.a();
        mfl mflVar = this.r;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long jE = jA - mflVar.e(timeUnit);
        this.k.b(ChannelLogger.ChannelLogLevel.INFO, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", R(status), Long.valueOf(jE));
        jse.z(this.s == null, "previous reconnectTask is not done");
        this.s = this.n.c(new b(), jE, timeUnit, this.g);
    }

    public final void T() {
        SocketAddress targetAddress;
        HttpConnectProxiedSocketAddress httpConnectProxiedSocketAddress;
        this.n.e();
        jse.z(this.s == null, "Should have no reconnectTask scheduled");
        if (this.o.d()) {
            this.r.g().h();
        }
        SocketAddress socketAddressA = this.o.a();
        a aVar = null;
        if (socketAddressA instanceof HttpConnectProxiedSocketAddress) {
            httpConnectProxiedSocketAddress = (HttpConnectProxiedSocketAddress) socketAddressA;
            targetAddress = httpConnectProxiedSocketAddress.getTargetAddress();
        } else {
            targetAddress = socketAddressA;
            httpConnectProxiedSocketAddress = null;
        }
        fr0 fr0VarB = this.o.b();
        String str = (String) fr0VarB.b(dz6.d);
        f.a aVar2 = new f.a();
        if (str == null) {
            str = this.b;
        }
        f.a aVarE = aVar2.c(str).d(fr0VarB).f(this.c).e(httpConnectProxiedSocketAddress);
        m mVar = new m();
        mVar.a = b();
        i iVar = new i(this.f.y(targetAddress, aVarE, mVar), this.i, aVar);
        mVar.a = iVar.b();
        this.h.b(iVar);
        this.x = iVar;
        this.v.add(iVar);
        Runnable runnableD = iVar.d(new l(iVar));
        if (runnableD != null) {
            this.n.b(runnableD);
        }
        this.k.b(ChannelLogger.ChannelLogLevel.INFO, "Started transport {0}", mVar.a);
    }

    public void U(List<dz6> list) {
        jse.t(list, "newAddressGroups");
        M(list, "newAddressGroups contains null entry");
        jse.e(!list.isEmpty(), "newAddressGroups is empty");
        this.n.execute(new d(Collections.unmodifiableList(new ArrayList(list))));
    }

    @Override // com.oplus.aiunit.vision.nun
    public t93 a() {
        s sVar = this.y;
        if (sVar != null) {
            return sVar;
        }
        this.n.execute(new c());
        return null;
    }

    @Override // com.oplus.aiunit.vision.pfa
    public lfa b() {
        return this.a;
    }

    public void e(Status status) {
        g(status);
        this.n.execute(new h(status));
    }

    public void g(Status status) {
        this.n.execute(new e(status));
    }

    public String toString() {
        return com.google.common.base.a.c(this).c("logId", this.a.d()).d("addressGroups", this.p).toString();
    }
}
