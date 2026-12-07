package io.grpc.internal;

import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.kpc;
import com.oplus.aiunit.vision.oxa;
import com.oplus.aiunit.vision.pxa;
import com.oplus.aiunit.vision.qxa;
import io.grpc.ChannelLogger;
import io.grpc.ConnectivityState;
import io.grpc.Status;
import io.grpc.internal.a0;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public final class AutoConfiguredLoadBalancerFactory {
    public final qxa a;
    public final String b;

    public static final class PolicyException extends Exception {
        private static final long serialVersionUID = 1;

        private PolicyException(String str) {
            super(str);
        }
    }

    public final class b {
        public final oxa.e a;
        public oxa b;
        public pxa c;

        public b(oxa.e eVar) {
            this.a = eVar;
            pxa pxaVarD = AutoConfiguredLoadBalancerFactory.this.a.d(AutoConfiguredLoadBalancerFactory.this.b);
            this.c = pxaVarD;
            if (pxaVarD != null) {
                this.b = pxaVarD.a(eVar);
                return;
            }
            throw new IllegalStateException("Could not find policy '" + AutoConfiguredLoadBalancerFactory.this.b + "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
        }

        public oxa a() {
            return this.b;
        }

        public void b(Status status) {
            a().c(status);
        }

        public void c() {
            this.b.f();
            this.b = null;
        }

        public Status d(oxa.i iVar) {
            a0.b bVar = (a0.b) iVar.c();
            if (bVar == null) {
                try {
                    AutoConfiguredLoadBalancerFactory autoConfiguredLoadBalancerFactory = AutoConfiguredLoadBalancerFactory.this;
                    bVar = new a0.b(autoConfiguredLoadBalancerFactory.d(autoConfiguredLoadBalancerFactory.b, "using default policy"), null);
                } catch (PolicyException e) {
                    this.a.f(ConnectivityState.TRANSIENT_FAILURE, new d(Status.s.r(e.getMessage())));
                    this.b.f();
                    this.c = null;
                    this.b = new e();
                    return Status.e;
                }
            }
            if (this.c == null || !bVar.a.b().equals(this.c.b())) {
                this.a.f(ConnectivityState.CONNECTING, new c());
                this.b.f();
                pxa pxaVar = bVar.a;
                this.c = pxaVar;
                oxa oxaVar = this.b;
                this.b = pxaVar.a(this.a);
                this.a.b().b(ChannelLogger.ChannelLogLevel.INFO, "Load balancer changed from {0} to {1}", oxaVar.getClass().getSimpleName(), this.b.getClass().getSimpleName());
            }
            Object obj = bVar.b;
            if (obj != null) {
                this.a.b().b(ChannelLogger.ChannelLogLevel.DEBUG, "Load-balancing config: {0}", bVar.b);
            }
            return a().a(oxa.i.d().b(iVar.a()).c(iVar.b()).d(obj).a());
        }
    }

    public static final class c extends oxa.k {
        public c() {
        }

        @Override // com.oplus.aiunit.vision.oxa.k
        public oxa.g a(oxa.h hVar) {
            return oxa.g.i();
        }

        public String toString() {
            return com.google.common.base.a.b(c.class).toString();
        }
    }

    public static final class d extends oxa.k {
        public final Status a;

        public d(Status status) {
            this.a = status;
        }

        @Override // com.oplus.aiunit.vision.oxa.k
        public oxa.g a(oxa.h hVar) {
            return oxa.g.h(this.a);
        }
    }

    public static final class e extends oxa {
        public e() {
        }

        @Override // com.oplus.aiunit.vision.oxa
        public Status a(oxa.i iVar) {
            return Status.e;
        }

        @Override // com.oplus.aiunit.vision.oxa
        public void c(Status status) {
        }

        @Override // com.oplus.aiunit.vision.oxa
        @Deprecated
        public void d(oxa.i iVar) {
        }

        @Override // com.oplus.aiunit.vision.oxa
        public void f() {
        }
    }

    public AutoConfiguredLoadBalancerFactory(String str) {
        this(qxa.b(), str);
    }

    public final pxa d(String str, String str2) throws PolicyException {
        pxa pxaVarD = this.a.d(str);
        if (pxaVarD != null) {
            return pxaVarD;
        }
        throw new PolicyException("Trying to load '" + str + "' because " + str2 + ", but it's unavailable");
    }

    public b e(oxa.e eVar) {
        return new b(eVar);
    }

    public kpc.c f(Map<String, ?> map) {
        List<a0.a> listA;
        if (map != null) {
            try {
                listA = a0.A(a0.g(map));
            } catch (RuntimeException e2) {
                return kpc.c.b(Status.g.r("can't parse load balancer configuration").q(e2));
            }
        } else {
            listA = null;
        }
        if (listA == null || listA.isEmpty()) {
            return null;
        }
        return a0.y(listA, this.a);
    }

    public AutoConfiguredLoadBalancerFactory(qxa qxaVar, String str) {
        this.a = (qxa) jse.t(qxaVar, "registry");
        this.b = (String) jse.t(str, "defaultPolicy");
    }
}
