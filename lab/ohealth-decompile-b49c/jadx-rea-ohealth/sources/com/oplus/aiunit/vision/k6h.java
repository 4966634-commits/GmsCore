package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.oxa;
import com.oplus.aiunit.vision.vjc;
import io.grpc.ConnectivityState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes12.dex */
public final class k6h extends vjc {
    public final AtomicInteger n;
    public oxa.k o;

    public class a extends vjc.b {

        /* renamed from: com.oplus.aiunit.vision.k6h$a$a, reason: collision with other inner class name */
        public class C0537a extends vjc.b.a {
            public C0537a() {
                super();
            }

            @Override // com.oplus.aiunit.vision.vjc.b.a, com.oplus.aiunit.vision.d58, com.oplus.aiunit.vision.oxa.e
            public void f(ConnectivityState connectivityState, oxa.k kVar) {
                super.f(connectivityState, kVar);
                a aVar = a.this;
                if (k6h.this.j || connectivityState != ConnectivityState.IDLE) {
                    return;
                }
                aVar.i().e();
            }
        }

        public a(Object obj, oxa.c cVar) {
            super(obj, cVar);
        }

        @Override // com.oplus.aiunit.vision.vjc.b
        public vjc.b.a e() {
            return new C0537a();
        }
    }

    public static class b extends oxa.k {
        public final List<oxa.k> a;
        public final AtomicInteger b;
        public final int c;

        public b(List<oxa.k> list, AtomicInteger atomicInteger) {
            jse.e(!list.isEmpty(), "empty list");
            this.a = list;
            this.b = (AtomicInteger) jse.t(atomicInteger, "index");
            Iterator<oxa.k> it = list.iterator();
            int iHashCode = 0;
            while (it.hasNext()) {
                iHashCode += it.next().hashCode();
            }
            this.c = iHashCode;
        }

        @Override // com.oplus.aiunit.vision.oxa.k
        public oxa.g a(oxa.h hVar) {
            return this.a.get(b()).a(hVar);
        }

        public final int b() {
            return (this.b.getAndIncrement() & Integer.MAX_VALUE) % this.a.size();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (bVar == this) {
                return true;
            }
            return this.c == bVar.c && this.b == bVar.b && this.a.size() == bVar.a.size() && new HashSet(this.a).containsAll(bVar.a);
        }

        public int hashCode() {
            return this.c;
        }

        public String toString() {
            return com.google.common.base.a.b(b.class).d("subchannelPickers", this.a).toString();
        }
    }

    public k6h(oxa.e eVar) {
        super(eVar);
        this.n = new AtomicInteger(new Random().nextInt());
        this.o = new oxa.d(oxa.g.i());
    }

    private void s(ConnectivityState connectivityState, oxa.k kVar) {
        if (connectivityState == this.l && kVar.equals(this.o)) {
            return;
        }
        m().f(connectivityState, kVar);
        this.l = connectivityState;
        this.o = kVar;
    }

    @Override // com.oplus.aiunit.vision.vjc
    public vjc.b k(Object obj) {
        return new a(obj, this.k);
    }

    @Override // com.oplus.aiunit.vision.vjc
    public void q() {
        List<vjc.b> listN = n();
        if (!listN.isEmpty()) {
            s(ConnectivityState.READY, r(listN));
            return;
        }
        Iterator<vjc.b> it = l().iterator();
        while (it.hasNext()) {
            ConnectivityState connectivityStateG = it.next().g();
            ConnectivityState connectivityState = ConnectivityState.CONNECTING;
            if (connectivityStateG == connectivityState || connectivityStateG == ConnectivityState.IDLE) {
                s(connectivityState, new oxa.d(oxa.g.i()));
                return;
            }
        }
        s(ConnectivityState.TRANSIENT_FAILURE, r(l()));
    }

    public final oxa.k r(Collection<vjc.b> collection) {
        ArrayList arrayList = new ArrayList();
        Iterator<vjc.b> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f());
        }
        return new b(arrayList, this.n);
    }
}
