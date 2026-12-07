package io.grpc.internal;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.oplus.aiunit.vision.az3;
import com.oplus.aiunit.vision.dz6;
import com.oplus.aiunit.vision.fr0;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.oxa;
import com.oplus.aiunit.vision.v1o;
import com.oplus.aiunit.vision.yhm;
import io.grpc.ConnectivityState;
import io.grpc.Status;
import io.grpc.internal.a;
import io.grpc.internal.j;
import java.net.Inet4Address;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class v extends oxa {
    public static final Logger v = Logger.getLogger(v.class.getName());
    public final boolean h;
    public final oxa.e i;
    public final Map<SocketAddress, i> j;
    public final e k;
    public int l;
    public boolean m;
    public yhm.d n;
    public ConnectivityState o;
    public ConnectivityState p;
    public boolean q;
    public final a.InterfaceC0612a r;
    public io.grpc.internal.a s;
    public yhm.d t;
    public final boolean u;

    public static /* synthetic */ class a {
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

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.t = null;
            v.this.k.h();
            v.this.e();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            v.this.n = null;
            if (v.this.k.e()) {
                v.this.e();
            }
        }
    }

    public final class d implements oxa.l {
        public i a;

        public d() {
        }

        @Override // com.oplus.aiunit.vision.oxa.l
        public void a(az3 az3Var) {
            if (v.this.q) {
                v.v.log(Level.WARNING, "Ignoring health status {0} for subchannel {1} as this is not under a petiole policy", new Object[]{az3Var, this.a.a});
                return;
            }
            v.v.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{az3Var, this.a.a});
            this.a.d = az3Var;
            if (v.this.k.g() && this.a == v.this.j.get(v.this.k.a())) {
                v.this.B(this.a);
            }
        }

        public /* synthetic */ d(v vVar, a aVar) {
            this();
        }
    }

    public static final class e {
        public List<a> a;
        public int b = 0;
        public boolean c;

        public static final class a {
            public final fr0 a;
            public final SocketAddress b;

            public a(fr0 fr0Var, SocketAddress socketAddress) {
                this.a = fr0Var;
                this.b = socketAddress;
            }

            public final dz6 d() {
                return new dz6(this.b, this.a);
            }
        }

        public e(List<dz6> list, boolean z) {
            this.c = z;
            k(list);
        }

        public SocketAddress a() {
            if (g()) {
                return this.a.get(this.b).b;
            }
            throw new IllegalStateException("Index is past the end of the address group list");
        }

        public final dz6 b() {
            if (g()) {
                return this.a.get(this.b).d();
            }
            throw new IllegalStateException("Index is past the end of the address group list");
        }

        public List<dz6> c() {
            return Collections.singletonList(b());
        }

        public fr0 d() {
            if (g()) {
                return this.a.get(this.b).a;
            }
            throw new IllegalStateException("Index is off the end of the address group list");
        }

        public boolean e() {
            if (!g()) {
                return false;
            }
            this.b++;
            return g();
        }

        public final List<a> f(List<a> list, List<a> list2) {
            if (list.isEmpty()) {
                return list2;
            }
            if (list2.isEmpty()) {
                return list;
            }
            ArrayList arrayList = new ArrayList(list.size() + list2.size());
            for (int i = 0; i < Math.max(list.size(), list2.size()); i++) {
                if (i < list.size()) {
                    arrayList.add(list.get(i));
                }
                if (i < list2.size()) {
                    arrayList.add(list2.get(i));
                }
            }
            return arrayList;
        }

        public boolean g() {
            return this.b < this.a.size();
        }

        public void h() {
            this.b = 0;
        }

        public boolean i(SocketAddress socketAddress) {
            jse.t(socketAddress, "needle");
            for (int i = 0; i < this.a.size(); i++) {
                if (this.a.get(i).b.equals(socketAddress)) {
                    this.b = i;
                    return true;
                }
            }
            return false;
        }

        public int j() {
            return this.a.size();
        }

        public void k(List<dz6> list) {
            jse.t(list, "newGroups");
            this.a = this.c ? l(list) : m(list);
            h();
        }

        public final List<a> l(List<dz6> list) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Boolean bool = null;
            for (int i = 0; i < list.size(); i++) {
                dz6 dz6Var = list.get(i);
                for (int i2 = 0; i2 < dz6Var.a().size(); i2++) {
                    SocketAddress socketAddress = dz6Var.a().get(i2);
                    if ((socketAddress instanceof InetSocketAddress) && (((InetSocketAddress) socketAddress).getAddress() instanceof Inet4Address)) {
                        if (bool == null) {
                            bool = Boolean.FALSE;
                        }
                        arrayList.add(new a(dz6Var.b(), socketAddress));
                    } else {
                        if (bool == null) {
                            bool = Boolean.TRUE;
                        }
                        arrayList2.add(new a(dz6Var.b(), socketAddress));
                    }
                }
            }
            return (bool == null || !bool.booleanValue()) ? f(arrayList, arrayList2) : f(arrayList2, arrayList);
        }

        public final List<a> m(List<dz6> list) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                dz6 dz6Var = list.get(i);
                for (int i2 = 0; i2 < dz6Var.a().size(); i2++) {
                    arrayList.add(new a(dz6Var.b(), dz6Var.a().get(i2)));
                }
            }
            return arrayList;
        }
    }

    public static final class f {
        public final Boolean a;
        public final Long b;

        public f(Boolean bool) {
            this(bool, null);
        }

        public f(Boolean bool, Long l) {
            this.a = bool;
            this.b = l;
        }
    }

    public static final class g extends oxa.k {
        public final oxa.g a;

        public g(oxa.g gVar) {
            this.a = (oxa.g) jse.t(gVar, "result");
        }

        @Override // com.oplus.aiunit.vision.oxa.k
        public oxa.g a(oxa.h hVar) {
            return this.a;
        }

        public String toString() {
            return com.google.common.base.a.b(g.class).d("result", this.a).toString();
        }
    }

    public final class h extends oxa.k {
        public final v a;
        public final AtomicBoolean b = new AtomicBoolean(false);

        public h(v vVar) {
            this.a = (v) jse.t(vVar, "pickFirstLeafLoadBalancer");
        }

        @Override // com.oplus.aiunit.vision.oxa.k
        public oxa.g a(oxa.h hVar) {
            if (this.b.compareAndSet(false, true)) {
                yhm yhmVarD = v.this.i.d();
                final v vVar = this.a;
                Objects.requireNonNull(vVar);
                yhmVarD.execute(new Runnable() { // from class: com.oplus.aiunit.vision.une
                    @Override // java.lang.Runnable
                    public final void run() {
                        vVar.e();
                    }
                });
            }
            return oxa.g.i();
        }
    }

    public static final class i {
        public final oxa.j a;
        public ConnectivityState b;
        public boolean c = false;
        public az3 d = az3.a(ConnectivityState.IDLE);

        public i(oxa.j jVar, ConnectivityState connectivityState) {
            this.a = jVar;
            this.b = connectivityState;
        }

        public final ConnectivityState g() {
            return this.d.c();
        }

        public ConnectivityState h() {
            return this.b;
        }

        public oxa.j i() {
            return this.a;
        }

        public boolean j() {
            return this.c;
        }

        public final void k(ConnectivityState connectivityState) {
            this.b = connectivityState;
            if (connectivityState == ConnectivityState.READY || connectivityState == ConnectivityState.TRANSIENT_FAILURE) {
                this.c = true;
            } else if (connectivityState == ConnectivityState.IDLE) {
                this.c = false;
            }
        }
    }

    public v(oxa.e eVar) {
        boolean z = !u() && x.g();
        this.h = z;
        this.j = new HashMap();
        this.k = new e(ImmutableList.of(), z);
        this.l = 0;
        this.m = true;
        this.n = null;
        ConnectivityState connectivityState = ConnectivityState.IDLE;
        this.o = connectivityState;
        this.p = connectivityState;
        this.q = true;
        this.r = new j.a();
        this.t = null;
        this.u = u();
        this.i = (oxa.e) jse.t(eVar, "helper");
    }

    public static List<dz6> r(List<dz6> list) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (dz6 dz6Var : list) {
            ArrayList arrayList2 = new ArrayList();
            for (SocketAddress socketAddress : dz6Var.a()) {
                if (hashSet.add(socketAddress)) {
                    arrayList2.add(socketAddress);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(new dz6(arrayList2, dz6Var.b()));
            }
        }
        return arrayList;
    }

    public static boolean u() {
        return GrpcUtil.e("GRPC_SERIALIZE_RETRIES", false);
    }

    public final void A(ConnectivityState connectivityState, oxa.k kVar) {
        if (connectivityState == this.p && (connectivityState == ConnectivityState.IDLE || connectivityState == ConnectivityState.CONNECTING)) {
            return;
        }
        this.p = connectivityState;
        this.i.f(connectivityState, kVar);
    }

    public final void B(i iVar) {
        ConnectivityState connectivityState = iVar.b;
        ConnectivityState connectivityState2 = ConnectivityState.READY;
        if (connectivityState != connectivityState2) {
            return;
        }
        if (this.q || iVar.g() == connectivityState2) {
            A(connectivityState2, new oxa.d(oxa.g.j(iVar.a)));
            return;
        }
        ConnectivityState connectivityStateG = iVar.g();
        ConnectivityState connectivityState3 = ConnectivityState.TRANSIENT_FAILURE;
        if (connectivityStateG == connectivityState3) {
            A(connectivityState3, new g(oxa.g.h(iVar.d.d())));
        } else if (this.p != connectivityState3) {
            A(iVar.g(), new g(oxa.g.i()));
        }
    }

    @Override // com.oplus.aiunit.vision.oxa
    public Status a(oxa.i iVar) {
        f fVar;
        Boolean bool;
        if (this.o == ConnectivityState.SHUTDOWN) {
            return Status.o.r("Already shut down");
        }
        Boolean bool2 = (Boolean) iVar.b().b(oxa.f);
        this.q = bool2 == null || !bool2.booleanValue();
        List<dz6> listA = iVar.a();
        if (listA.isEmpty()) {
            Status statusR = Status.t.r("NameResolver returned no usable address. addrs=" + iVar.a() + ", attrs=" + iVar.b());
            c(statusR);
            return statusR;
        }
        Iterator<dz6> it = listA.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                Status statusR2 = Status.t.r("NameResolver returned address list with null endpoint. addrs=" + iVar.a() + ", attrs=" + iVar.b());
                c(statusR2);
                return statusR2;
            }
        }
        this.m = true;
        List<dz6> listR = r(listA);
        if ((iVar.c() instanceof f) && (bool = (fVar = (f) iVar.c()).a) != null && bool.booleanValue()) {
            Collections.shuffle(listR, fVar.b != null ? new Random(fVar.b.longValue()) : new Random());
        }
        ImmutableList<dz6> immutableListE = ImmutableList.builder().l(listR).e();
        ConnectivityState connectivityState = this.o;
        ConnectivityState connectivityState2 = ConnectivityState.READY;
        if (connectivityState == connectivityState2 || connectivityState == ConnectivityState.CONNECTING) {
            SocketAddress socketAddressA = this.k.a();
            this.k.k(immutableListE);
            if (this.k.i(socketAddressA)) {
                this.j.get(socketAddressA).i().i(this.k.c());
                z(immutableListE);
                return Status.e;
            }
        } else {
            this.k.k(immutableListE);
        }
        if (z(immutableListE)) {
            ConnectivityState connectivityState3 = ConnectivityState.CONNECTING;
            this.o = connectivityState3;
            A(connectivityState3, new g(oxa.g.i()));
        }
        ConnectivityState connectivityState4 = this.o;
        if (connectivityState4 == connectivityState2) {
            ConnectivityState connectivityState5 = ConnectivityState.IDLE;
            this.o = connectivityState5;
            A(connectivityState5, new h(this));
        } else if (connectivityState4 == ConnectivityState.CONNECTING || connectivityState4 == ConnectivityState.TRANSIENT_FAILURE) {
            p();
            e();
        }
        return Status.e;
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void c(Status status) {
        if (this.o == ConnectivityState.SHUTDOWN) {
            return;
        }
        Iterator<i> it = this.j.values().iterator();
        while (it.hasNext()) {
            it.next().i().g();
        }
        this.j.clear();
        this.k.k(ImmutableList.of());
        ConnectivityState connectivityState = ConnectivityState.TRANSIENT_FAILURE;
        this.o = connectivityState;
        A(connectivityState, new g(oxa.g.h(status)));
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void e() {
        if (!this.k.g() || this.o == ConnectivityState.SHUTDOWN) {
            return;
        }
        SocketAddress socketAddressA = this.k.a();
        i iVarQ = this.j.get(socketAddressA);
        if (iVarQ == null) {
            iVarQ = q(socketAddressA, this.k.d());
        }
        int i2 = a.a[iVarQ.h().ordinal()];
        if (i2 == 1) {
            iVarQ.a.f();
            iVarQ.k(ConnectivityState.CONNECTING);
            x();
        } else {
            if (i2 == 2) {
                x();
                return;
            }
            if (i2 != 4) {
                return;
            }
            if (!this.u) {
                this.k.e();
                e();
            } else if (!this.k.g()) {
                w();
            } else {
                iVarQ.a.f();
                iVarQ.k(ConnectivityState.CONNECTING);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void f() {
        v.log(Level.FINE, "Shutting down, currently have {} subchannels created", Integer.valueOf(this.j.size()));
        ConnectivityState connectivityState = ConnectivityState.SHUTDOWN;
        this.o = connectivityState;
        this.p = connectivityState;
        p();
        yhm.d dVar = this.t;
        if (dVar != null) {
            dVar.a();
            this.t = null;
        }
        this.s = null;
        Iterator<i> it = this.j.values().iterator();
        while (it.hasNext()) {
            it.next().i().g();
        }
        this.j.clear();
    }

    public final void p() {
        yhm.d dVar = this.n;
        if (dVar != null) {
            dVar.a();
            this.n = null;
        }
    }

    public final i q(SocketAddress socketAddress, fr0 fr0Var) {
        d dVar = new d(this, null);
        oxa.j jVarA = this.i.a(oxa.b.d().e(Lists.m(new dz6(socketAddress, fr0Var))).b(oxa.c, dVar).b(oxa.d, Boolean.valueOf(this.u)).c());
        if (jVarA == null) {
            v.warning("Was not able to create subchannel for " + socketAddress);
            throw new IllegalStateException("Can't create subchannel");
        }
        final i iVar = new i(jVarA, ConnectivityState.IDLE);
        dVar.a = iVar;
        this.j.put(socketAddress, iVar);
        fr0 fr0VarC = jVarA.c();
        if (this.q || fr0VarC.b(oxa.e) == null) {
            iVar.d = az3.a(ConnectivityState.READY);
        }
        jVarA.h(new oxa.l() { // from class: com.oplus.aiunit.vision.tne
            @Override // com.oplus.aiunit.vision.oxa.l
            public final void a(az3 az3Var) {
                this.a.v(iVar, az3Var);
            }
        });
        return iVar;
    }

    public final SocketAddress s(oxa.j jVar) {
        return jVar.a().a().get(0);
    }

    public final boolean t() {
        if (this.j.size() < this.k.j()) {
            return false;
        }
        Iterator<i> it = this.j.values().iterator();
        while (it.hasNext()) {
            if (!it.next().j()) {
                return false;
            }
        }
        return true;
    }

    public void v(i iVar, az3 az3Var) {
        ConnectivityState connectivityStateC = az3Var.c();
        if (iVar == this.j.get(s(iVar.a)) && connectivityStateC != ConnectivityState.SHUTDOWN) {
            ConnectivityState connectivityState = ConnectivityState.IDLE;
            if (connectivityStateC == connectivityState && iVar.b == ConnectivityState.READY) {
                this.i.e();
            }
            iVar.k(connectivityStateC);
            ConnectivityState connectivityState2 = this.o;
            ConnectivityState connectivityState3 = ConnectivityState.TRANSIENT_FAILURE;
            if (connectivityState2 == connectivityState3 || this.p == connectivityState3) {
                if (connectivityStateC == ConnectivityState.CONNECTING) {
                    return;
                }
                if (connectivityStateC == connectivityState) {
                    e();
                    return;
                }
            }
            int i2 = a.a[connectivityStateC.ordinal()];
            if (i2 == 1) {
                this.k.h();
                this.o = connectivityState;
                A(connectivityState, new h(this));
                return;
            }
            if (i2 == 2) {
                ConnectivityState connectivityState4 = ConnectivityState.CONNECTING;
                this.o = connectivityState4;
                A(connectivityState4, new g(oxa.g.i()));
                return;
            }
            if (i2 == 3) {
                y(iVar);
                this.k.i(s(iVar.a));
                this.o = ConnectivityState.READY;
                B(iVar);
                return;
            }
            if (i2 != 4) {
                throw new IllegalArgumentException("Unsupported state:" + connectivityStateC);
            }
            if (this.k.g() && this.j.get(this.k.a()) == iVar) {
                if (this.k.e()) {
                    p();
                    e();
                } else if (this.j.size() >= this.k.j()) {
                    w();
                } else {
                    this.k.h();
                    e();
                }
            }
            if (t()) {
                this.o = connectivityState3;
                A(connectivityState3, new g(oxa.g.h(az3Var.d())));
                int i3 = this.l + 1;
                this.l = i3;
                if (i3 >= this.k.j() || this.m) {
                    this.m = false;
                    this.l = 0;
                    this.i.e();
                }
            }
        }
    }

    public final void w() {
        if (this.u && this.t == null) {
            if (this.s == null) {
                this.s = this.r.get();
            }
            this.t = this.i.d().c(new b(), this.s.a(), TimeUnit.NANOSECONDS, this.i.c());
        }
    }

    public final void x() {
        if (this.h) {
            yhm.d dVar = this.n;
            if (dVar == null || !dVar.b()) {
                this.n = this.i.d().c(new c(), 250L, TimeUnit.MILLISECONDS, this.i.c());
            }
        }
    }

    public final void y(i iVar) {
        yhm.d dVar = this.t;
        if (dVar != null) {
            dVar.a();
            this.t = null;
        }
        this.s = null;
        p();
        for (i iVar2 : this.j.values()) {
            if (!iVar2.i().equals(iVar.a)) {
                iVar2.i().g();
            }
        }
        this.j.clear();
        iVar.k(ConnectivityState.READY);
        this.j.put(s(iVar.a), iVar);
    }

    public final boolean z(ImmutableList<dz6> immutableList) {
        HashSet<SocketAddress> hashSet = new HashSet(this.j.keySet());
        HashSet hashSet2 = new HashSet();
        v1o<dz6> it = immutableList.iterator();
        while (it.hasNext()) {
            hashSet2.addAll(it.next().a());
        }
        for (SocketAddress socketAddress : hashSet) {
            if (!hashSet2.contains(socketAddress)) {
                this.j.remove(socketAddress).i().g();
            }
        }
        return hashSet.isEmpty();
    }
}
