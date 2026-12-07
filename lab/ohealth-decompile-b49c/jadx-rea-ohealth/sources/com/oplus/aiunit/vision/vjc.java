package com.oplus.aiunit.vision;

import com.google.common.collect.Maps;
import com.oplus.aiunit.vision.oxa;
import io.grpc.ConnectivityState;
import io.grpc.Status;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public abstract class vjc extends oxa {
    public static final Logger m = Logger.getLogger(vjc.class.getName());
    public final oxa.e i;
    public boolean j;
    public ConnectivityState l;
    public List<b> h = new ArrayList(0);
    public final pxa k = new io.grpc.internal.x();

    public static class a {
        public final Status a;
        public final List<b> b;

        public a(Status status, List<b> list) {
            this.a = status;
            this.b = list;
        }
    }

    public class b {
        public final Object a;
        public final oxa b;
        public oxa.k d = new oxa.d(oxa.g.i());
        public ConnectivityState c = ConnectivityState.CONNECTING;

        public class a extends d58 {
            public a() {
            }

            @Override // com.oplus.aiunit.vision.d58, com.oplus.aiunit.vision.oxa.e
            public void f(ConnectivityState connectivityState, oxa.k kVar) {
                if (b.this.c == ConnectivityState.SHUTDOWN) {
                    return;
                }
                b.this.c = connectivityState;
                b.this.d = kVar;
                vjc vjcVar = vjc.this;
                if (vjcVar.j) {
                    return;
                }
                vjcVar.q();
            }

            @Override // com.oplus.aiunit.vision.d58
            public oxa.e g() {
                return vjc.this.i;
            }
        }

        public b(Object obj, oxa.c cVar) {
            this.a = obj;
            this.b = cVar.a(e());
        }

        public a e() {
            return new a();
        }

        public final oxa.k f() {
            return this.d;
        }

        public final ConnectivityState g() {
            return this.c;
        }

        public final Object h() {
            return this.a;
        }

        public final oxa i() {
            return this.b;
        }

        public void j() {
            this.b.f();
            this.c = ConnectivityState.SHUTDOWN;
            vjc.m.log(Level.FINE, "Child balancer {0} deleted", this.a);
        }

        public String toString() {
            return "Address = " + this.a + ", state = " + this.c + ", picker type: " + this.d.getClass() + ", lb: " + this.b;
        }
    }

    public static class c {
        public final Collection<SocketAddress> a;
        public final int b;

        public c(dz6 dz6Var) {
            jse.t(dz6Var, "eag");
            if (dz6Var.a().size() < 10) {
                this.a = dz6Var.a();
            } else {
                this.a = new HashSet(dz6Var.a());
            }
            Iterator<SocketAddress> it = dz6Var.a().iterator();
            int iHashCode = 0;
            while (it.hasNext()) {
                iHashCode += it.next().hashCode();
            }
            this.b = iHashCode;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (cVar.b == this.b && cVar.a.size() == this.a.size()) {
                return cVar.a.containsAll(this.a);
            }
            return false;
        }

        public int hashCode() {
            return this.b;
        }

        public String toString() {
            return this.a.toString();
        }
    }

    public vjc(oxa.e eVar) {
        this.i = (oxa.e) jse.t(eVar, "helper");
        m.log(Level.FINE, "Created");
    }

    @Override // com.oplus.aiunit.vision.oxa
    public Status a(oxa.i iVar) {
        try {
            this.j = true;
            a aVarG = g(iVar);
            if (!aVarG.a.p()) {
                return aVarG.a;
            }
            q();
            o(aVarG.b);
            return aVarG.a;
        } finally {
            this.j = false;
        }
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void c(Status status) {
        if (this.l != ConnectivityState.READY) {
            this.i.f(ConnectivityState.TRANSIENT_FAILURE, new oxa.d(oxa.g.h(status)));
        }
    }

    @Override // com.oplus.aiunit.vision.oxa
    public void f() {
        m.log(Level.FINE, "Shutdown");
        Iterator<b> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().j();
        }
        this.h.clear();
    }

    public final a g(oxa.i iVar) {
        m.log(Level.FINE, "Received resolution result: {0}", iVar);
        Map<Object, oxa.i> mapJ = j(iVar);
        if (!mapJ.isEmpty()) {
            return new a(Status.e, p(mapJ));
        }
        Status statusR = Status.t.r("NameResolver returned no usable address. " + iVar);
        c(statusR);
        return new a(statusR, null);
    }

    public Map<Object, oxa.i> j(oxa.i iVar) {
        LinkedHashMap linkedHashMapT = Maps.t(iVar.a().size());
        for (dz6 dz6Var : iVar.a()) {
            linkedHashMapT.put(new c(dz6Var), iVar.e().b(Collections.singletonList(dz6Var)).c(fr0.c().d(oxa.f, Boolean.TRUE).a()).d(null).a());
        }
        return linkedHashMapT;
    }

    public b k(Object obj) {
        return new b(obj, this.k);
    }

    public final Collection<b> l() {
        return this.h;
    }

    public final oxa.e m() {
        return this.i;
    }

    public final List<b> n() {
        ArrayList arrayList = new ArrayList();
        for (b bVar : l()) {
            if (bVar.g() == ConnectivityState.READY) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    public final void o(List<b> list) {
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            it.next().j();
        }
    }

    public final List<b> p(Map<Object, oxa.i> map) {
        LinkedHashMap linkedHashMapT = Maps.t(this.h.size());
        for (b bVar : this.h) {
            linkedHashMapT.put(bVar.h(), bVar);
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<Object, oxa.i> entry : map.entrySet()) {
            b bVarK = (b) linkedHashMapT.remove(entry.getKey());
            if (bVarK == null) {
                bVarK = k(entry.getKey());
            }
            arrayList.add(bVarK);
            if (entry.getValue() != null) {
                bVarK.b.d(entry.getValue());
            }
        }
        this.h = arrayList;
        return new ArrayList(linkedHashMapT.values());
    }

    public abstract void q();
}
