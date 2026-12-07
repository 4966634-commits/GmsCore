package io.grpc.internal;

import com.oplus.aiunit.vision.lfa;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.oxa;
import com.oplus.aiunit.vision.p8a;
import com.oplus.aiunit.vision.p93;
import com.oplus.aiunit.vision.ro2;
import com.oplus.aiunit.vision.sne;
import com.oplus.aiunit.vision.t93;
import com.oplus.aiunit.vision.vne;
import com.oplus.aiunit.vision.yhm;
import io.grpc.Context;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.s;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* loaded from: classes12.dex */
public final class g implements s {
    public final Executor c;
    public final yhm d;
    public Runnable e;
    public Runnable f;
    public Runnable g;
    public s.a h;
    public final lfa a = lfa.a(g.class, null);
    public final Object b = new Object();
    public Collection<e> i = new LinkedHashSet();
    public volatile f j = new f(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);

    public class a implements Runnable {
        public final /* synthetic */ s.a i;

        public a(s.a aVar) {
            this.i = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.i.e(true);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ s.a i;

        public b(s.a aVar) {
            this.i = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.i.e(false);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ s.a i;

        public c(s.a aVar) {
            this.i = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.i.d();
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ Status i;

        public d(Status status) {
            this.i = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.h.a(this.i);
        }
    }

    public class e extends h {
        public final oxa.h j;
        public final Context k;
        public final p93[] l;
        public volatile Status m;

        public /* synthetic */ e(g gVar, oxa.h hVar, p93[] p93VarArr, a aVar) {
            this(hVar, p93VarArr);
        }

        public final Runnable A(t93 t93Var, String str) {
            Context contextB = this.k.b();
            try {
                o93 o93VarF = t93Var.f(this.j.c(), this.j.b(), this.j.a(), this.l);
                if (str != null) {
                    o93VarF.m(str);
                }
                return v(o93VarF);
            } finally {
                this.k.f(contextB);
            }
        }

        @Override // io.grpc.internal.h, com.oplus.aiunit.vision.o93
        public void h(p8a p8aVar) {
            if (this.j.a().j()) {
                p8aVar.a("wait_for_ready");
                Status status = this.m;
                if (status != null && !status.p()) {
                    p8aVar.b("Last Pick Failure", status);
                }
            }
            super.h(p8aVar);
        }

        @Override // io.grpc.internal.h, com.oplus.aiunit.vision.o93
        public void i(Status status) {
            super.i(status);
            synchronized (g.this.b) {
                try {
                    if (g.this.g != null) {
                        boolean zRemove = g.this.i.remove(this);
                        if (!g.this.p() && zRemove) {
                            g.this.d.b(g.this.f);
                            if (g.this.j.b != null) {
                                g.this.d.b(g.this.g);
                                g.this.g = null;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            g.this.d.a();
        }

        @Override // io.grpc.internal.h
        public void t(Status status) {
            for (p93 p93Var : this.l) {
                p93Var.i(status);
            }
        }

        public e(oxa.h hVar, p93[] p93VarArr) {
            this.k = Context.e();
            this.j = hVar;
            this.l = p93VarArr;
        }
    }

    public static final class f {
        public final oxa.k a;
        public final Status b;

        public /* synthetic */ f(oxa.k kVar, Status status, a aVar) {
            this(kVar, status);
        }

        public f a(oxa.k kVar) {
            return new f(kVar, this.b);
        }

        public f b(Status status) {
            return new f(this.a, status);
        }

        public f(oxa.k kVar, Status status) {
            this.a = kVar;
            this.b = status;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(Executor executor, yhm yhmVar) {
        this.c = executor;
        this.d = yhmVar;
    }

    @Override // com.oplus.aiunit.vision.pfa
    public lfa b() {
        return this.a;
    }

    @Override // io.grpc.internal.s
    public final Runnable d(s.a aVar) {
        this.h = aVar;
        this.e = new a(aVar);
        this.f = new b(aVar);
        this.g = new c(aVar);
        return null;
    }

    @Override // io.grpc.internal.s
    public final void e(Status status) {
        Collection<e> collection;
        Runnable runnable;
        g(status);
        synchronized (this.b) {
            try {
                collection = this.i;
                runnable = this.g;
                this.g = null;
                if (!collection.isEmpty()) {
                    this.i = Collections.EMPTY_LIST;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (runnable != null) {
            for (e eVar : collection) {
                Runnable runnableV = eVar.v(new k(status, ClientStreamListener.RpcProgress.REFUSED, eVar.l));
                if (runnableV != null) {
                    runnableV.run();
                }
            }
            this.d.execute(runnable);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        r3 = r1;
     */
    @Override // com.oplus.aiunit.vision.t93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o93 f(MethodDescriptor<?, ?> methodDescriptor, io.grpc.g gVar, ro2 ro2Var, p93[] p93VarArr) {
        oxa.g gVarA;
        o93 o93VarN;
        try {
            vne vneVar = new vne(methodDescriptor, gVar, ro2Var, new sne(p93VarArr));
            f fVar = this.j;
            while (fVar.b == null) {
                oxa.k kVar = fVar.a;
                if (kVar != null) {
                    gVarA = kVar.a(vneVar);
                    ro2 ro2VarA = vneVar.a();
                    if (ro2VarA.a() == null && gVarA.a() != null) {
                        ro2VarA = ro2VarA.l(gVarA.a());
                    }
                    t93 t93VarG = GrpcUtil.g(gVarA, ro2VarA.j());
                    if (t93VarG != null) {
                        o93VarN = t93VarG.f(vneVar.c(), vneVar.b(), ro2VarA, p93VarArr);
                        if (gVarA.a() != null) {
                            o93VarN.m(gVarA.a());
                        }
                    }
                    return o93VarN;
                }
                gVarA = null;
                synchronized (this.b) {
                    try {
                        f fVar2 = this.j;
                        if (fVar == fVar2) {
                            o93VarN = n(vneVar, p93VarArr, gVarA);
                        }
                    } finally {
                    }
                }
                return o93VarN;
            }
            return new k(fVar.b, p93VarArr);
        } finally {
            this.d.a();
        }
    }

    @Override // io.grpc.internal.s
    public final void g(Status status) {
        Runnable runnable;
        synchronized (this.b) {
            try {
                if (this.j.b != null) {
                    return;
                }
                this.j = this.j.b(status);
                this.d.b(new d(status));
                if (!p() && (runnable = this.g) != null) {
                    this.d.b(runnable);
                    this.g = null;
                }
                this.d.a();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final e n(oxa.h hVar, p93[] p93VarArr, oxa.g gVar) {
        e eVar = new e(this, hVar, p93VarArr, null);
        if (hVar.a().j() && gVar != null && gVar.e()) {
            eVar.m = gVar.b();
        }
        this.i.add(eVar);
        if (o() == 1) {
            this.d.b(this.e);
        }
        for (p93 p93Var : p93VarArr) {
            p93Var.j();
        }
        return eVar;
    }

    public final int o() {
        int size;
        synchronized (this.b) {
            size = this.i.size();
        }
        return size;
    }

    public final boolean p() {
        boolean z;
        synchronized (this.b) {
            z = !this.i.isEmpty();
        }
        return z;
    }

    public final void q(oxa.k kVar) {
        Runnable runnable;
        synchronized (this.b) {
            this.j = this.j.a(kVar);
            if (kVar != null && p()) {
                ArrayList arrayList = new ArrayList(this.i);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    e eVar = (e) it.next();
                    oxa.g gVarA = kVar.a(eVar.j);
                    ro2 ro2VarA = eVar.j.a();
                    if (ro2VarA.j() && gVarA.e()) {
                        eVar.m = gVarA.b();
                    }
                    t93 t93VarG = GrpcUtil.g(gVarA, ro2VarA.j());
                    if (t93VarG != null) {
                        Executor executorE = this.c;
                        if (ro2VarA.e() != null) {
                            executorE = ro2VarA.e();
                        }
                        Runnable runnableA = eVar.A(t93VarG, gVarA.a());
                        if (runnableA != null) {
                            executorE.execute(runnableA);
                        }
                        arrayList2.add(eVar);
                    }
                }
                synchronized (this.b) {
                    try {
                        if (p()) {
                            this.i.removeAll(arrayList2);
                            if (this.i.isEmpty()) {
                                this.i = new LinkedHashSet();
                            }
                            if (!p()) {
                                this.d.b(this.f);
                                if (this.j.b != null && (runnable = this.g) != null) {
                                    this.d.b(runnable);
                                    this.g = null;
                                }
                            }
                            this.d.a();
                        }
                    } finally {
                    }
                }
            }
        }
    }
}
