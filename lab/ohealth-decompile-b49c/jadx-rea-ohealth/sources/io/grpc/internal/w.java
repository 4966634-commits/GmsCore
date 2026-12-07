package io.grpc.internal;

import com.oplus.aiunit.vision.az3;
import com.oplus.aiunit.vision.dz6;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.oxa;
import io.grpc.ConnectivityState;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public final class w extends oxa {
    public final oxa.e h;
    public oxa.j i;
    public ConnectivityState j = ConnectivityState.IDLE;

    public class a implements oxa.l {
        public final /* synthetic */ oxa.j a;

        public a(oxa.j jVar) {
            this.a = jVar;
        }

        @Override // com.oplus.aiunit.vision.oxa.l
        public void a(az3 az3Var) {
            w.this.i(this.a, az3Var);
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ConnectivityState.values().length];
            a = iArr;
            try {
                iArr[ConnectivityState.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ConnectivityState.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ConnectivityState.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ConnectivityState.TRANSIENT_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class c {
        public final Boolean a;
        public final Long b;

        public c(Boolean bool) {
            this(bool, null);
        }

        public c(Boolean bool, Long l) {
            this.a = bool;
            this.b = l;
        }
    }

    public static final class d extends oxa.k {
        public final oxa.g a;

        public d(oxa.g gVar) {
            this.a = (oxa.g) jse.t(gVar, "result");
        }

        @Override // com.oplus.aiunit.vision.oxa.k
        public oxa.g a(oxa.h hVar) {
            return this.a;
        }

        public String toString() {
            return com.google.common.base.a.b(d.class).d("result", this.a).toString();
        }
    }

    public final class e extends oxa.k {
        public final oxa.j a;
        public final AtomicBoolean b = new AtomicBoolean(false);

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.a.f();
            }
        }

        public e(oxa.j jVar) {
            this.a = (oxa.j) jse.t(jVar, "subchannel");
        }

        @Override // com.oplus.aiunit.vision.oxa.k
        public oxa.g a(oxa.h hVar) {
            if (this.b.compareAndSet(false, true)) {
                w.this.h.d().execute(new a());
            }
            return oxa.g.i();
        }
    }

    public w(oxa.e eVar) {
        this.h = (oxa.e) jse.t(eVar, "helper");
    }

    private void j(ConnectivityState connectivityState, oxa.k kVar) {
        this.j = connectivityState;
        this.h.f(connectivityState, kVar);
    }

    @Override // com.oplus.aiunit.vision.oxa
    public Status a(oxa.i iVar) {
        c cVar;
        Boolean bool;
        List<dz6> listA = iVar.a();
        if (listA.isEmpty()) {
            Status statusR = Status.t.r("NameResolver returned no usable address. addrs=" + iVar.a() + ", attrs=" + iVar.b());
            c(statusR);
            return statusR;
        }
        if ((iVar.c() instanceof c) && (bool = (cVar = (c) iVar.c()).a) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(listA);
            Collections.shuffle(arrayList, cVar.b != null ? new Random(cVar.b.longValue()) : new Random());
            listA = arrayList;
        }
        oxa.j jVar = this.i;
        if (jVar == null) {
            oxa.j jVarA = this.h.a(oxa.b.d().e(listA).c());
            jVarA.h(new a(jVarA));
            this.i = jVarA;
            j(ConnectivityState.CONNECTING, new d(oxa.g.j(jVarA)));
            jVarA.f();
        } else {
            jVar.i(listA);
        }
        return Status.e;
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void c(Status status) {
        oxa.j jVar = this.i;
        if (jVar != null) {
            jVar.g();
            this.i = null;
        }
        j(ConnectivityState.TRANSIENT_FAILURE, new d(oxa.g.h(status)));
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void e() {
        oxa.j jVar = this.i;
        if (jVar != null) {
            jVar.f();
        }
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void f() {
        oxa.j jVar = this.i;
        if (jVar != null) {
            jVar.g();
        }
    }

    public final void i(oxa.j jVar, az3 az3Var) {
        oxa.k eVar;
        oxa.k dVar;
        ConnectivityState connectivityStateC = az3Var.c();
        if (connectivityStateC == ConnectivityState.SHUTDOWN) {
            return;
        }
        ConnectivityState connectivityState = ConnectivityState.TRANSIENT_FAILURE;
        if (connectivityStateC == connectivityState || connectivityStateC == ConnectivityState.IDLE) {
            this.h.e();
        }
        if (this.j == connectivityState) {
            if (connectivityStateC == ConnectivityState.CONNECTING) {
                return;
            }
            if (connectivityStateC == ConnectivityState.IDLE) {
                e();
                return;
            }
        }
        int i = b.a[connectivityStateC.ordinal()];
        if (i != 1) {
            if (i == 2) {
                dVar = new d(oxa.g.i());
            } else if (i == 3) {
                eVar = new d(oxa.g.j(jVar));
            } else {
                if (i != 4) {
                    throw new IllegalArgumentException("Unsupported state:" + connectivityStateC);
                }
                dVar = new d(oxa.g.h(az3Var.d()));
            }
            j(connectivityStateC, dVar);
        }
        eVar = new e(jVar);
        dVar = eVar;
        j(connectivityStateC, dVar);
    }
}
