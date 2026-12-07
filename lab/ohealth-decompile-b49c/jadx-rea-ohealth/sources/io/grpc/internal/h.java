package io.grpc.internal;

import com.oplus.aiunit.vision.awc;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.k75;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.p8a;
import com.oplus.aiunit.vision.qq3;
import com.oplus.aiunit.vision.s85;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.d0;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class h implements o93 {
    public volatile boolean a;
    public ClientStreamListener b;
    public o93 c;
    public Status d;
    public o f;
    public long g;
    public long h;
    public List<Runnable> e = new ArrayList();
    public List<Runnable> i = new ArrayList();

    public class a implements Runnable {
        public final /* synthetic */ int i;

        public a(int i) {
            this.i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.a(this.i);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.f();
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ qq3 i;

        public c(qq3 qq3Var) {
            this.i = qq3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.e(this.i);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ boolean i;

        public d(boolean z) {
            this.i = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.g(this.i);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ s85 i;

        public e(s85 s85Var) {
            this.i = s85Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.k(this.i);
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ int i;

        public f(int i) {
            this.i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.b(this.i);
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ int i;

        public g(int i) {
            this.i = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.c(this.i);
        }
    }

    /* renamed from: io.grpc.internal.h$h, reason: collision with other inner class name */
    public class RunnableC0616h implements Runnable {
        public final /* synthetic */ k75 i;

        public RunnableC0616h(k75 k75Var) {
            this.i = k75Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.l(this.i);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.r();
        }
    }

    public class j implements Runnable {
        public final /* synthetic */ String i;

        public j(String str) {
            this.i = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.m(this.i);
        }
    }

    public class k implements Runnable {
        public final /* synthetic */ InputStream i;

        public k(InputStream inputStream) {
            this.i = inputStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.d(this.i);
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.flush();
        }
    }

    public class m implements Runnable {
        public final /* synthetic */ Status i;

        public m(Status status) {
            this.i = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.i(this.i);
        }
    }

    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.c.j();
        }
    }

    public static class o implements ClientStreamListener {
        public final ClientStreamListener a;
        public volatile boolean b;
        public List<Runnable> c = new ArrayList();

        public class a implements Runnable {
            public final /* synthetic */ d0.a i;

            public a(d0.a aVar) {
                this.i = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.a.a(this.i);
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.a.c();
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ io.grpc.g i;

            public c(io.grpc.g gVar) {
                this.i = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.a.b(this.i);
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ Status i;
            public final /* synthetic */ ClientStreamListener.RpcProgress j;
            public final /* synthetic */ io.grpc.g k;

            public d(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.g gVar) {
                this.i = status;
                this.j = rpcProgress;
                this.k = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                o.this.a.d(this.i, this.j, this.k);
            }
        }

        public o(ClientStreamListener clientStreamListener) {
            this.a = clientStreamListener;
        }

        @Override // io.grpc.internal.d0
        public void a(d0.a aVar) {
            if (this.b) {
                this.a.a(aVar);
            } else {
                f(new a(aVar));
            }
        }

        @Override // io.grpc.internal.ClientStreamListener
        public void b(io.grpc.g gVar) {
            f(new c(gVar));
        }

        @Override // io.grpc.internal.d0
        public void c() {
            if (this.b) {
                this.a.c();
            } else {
                f(new b());
            }
        }

        @Override // io.grpc.internal.ClientStreamListener
        public void d(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.g gVar) {
            f(new d(status, rpcProgress, gVar));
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

    @Override // com.oplus.aiunit.vision.ogl
    public void a(int i2) {
        jse.z(this.b != null, "May only be called after start");
        if (this.a) {
            this.c.a(i2);
        } else {
            q(new a(i2));
        }
    }

    @Override // com.oplus.aiunit.vision.o93
    public void b(int i2) {
        jse.z(this.b == null, "May only be called before start");
        this.i.add(new f(i2));
    }

    @Override // com.oplus.aiunit.vision.o93
    public void c(int i2) {
        jse.z(this.b == null, "May only be called before start");
        this.i.add(new g(i2));
    }

    @Override // com.oplus.aiunit.vision.ogl
    public void d(InputStream inputStream) {
        jse.z(this.b != null, "May only be called after start");
        jse.t(inputStream, "message");
        if (this.a) {
            this.c.d(inputStream);
        } else {
            q(new k(inputStream));
        }
    }

    @Override // com.oplus.aiunit.vision.ogl
    public void e(qq3 qq3Var) {
        jse.z(this.b == null, "May only be called before start");
        jse.t(qq3Var, "compressor");
        this.i.add(new c(qq3Var));
    }

    @Override // com.oplus.aiunit.vision.ogl
    public void f() {
        jse.z(this.b == null, "May only be called before start");
        this.i.add(new b());
    }

    @Override // com.oplus.aiunit.vision.ogl
    public void flush() {
        jse.z(this.b != null, "May only be called after start");
        if (this.a) {
            this.c.flush();
        } else {
            q(new l());
        }
    }

    @Override // com.oplus.aiunit.vision.o93
    public void g(boolean z) {
        jse.z(this.b == null, "May only be called before start");
        this.i.add(new d(z));
    }

    @Override // com.oplus.aiunit.vision.o93
    public void h(p8a p8aVar) {
        synchronized (this) {
            try {
                if (this.b == null) {
                    return;
                }
                if (this.c != null) {
                    p8aVar.b("buffered_nanos", Long.valueOf(this.h - this.g));
                    this.c.h(p8aVar);
                } else {
                    p8aVar.b("buffered_nanos", Long.valueOf(System.nanoTime() - this.g));
                    p8aVar.a("waiting_for_connection");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.o93
    public void i(Status status) {
        boolean z = false;
        jse.z(this.b != null, "May only be called after start");
        jse.t(status, "reason");
        synchronized (this) {
            try {
                if (this.c == null) {
                    u(awc.a);
                    this.d = status;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            q(new m(status));
            return;
        }
        r();
        t(status);
        this.b.d(status, ClientStreamListener.RpcProgress.PROCESSED, new io.grpc.g());
    }

    @Override // com.oplus.aiunit.vision.ogl
    public boolean isReady() {
        if (this.a) {
            return this.c.isReady();
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.o93
    public void j() {
        jse.z(this.b != null, "May only be called after start");
        q(new n());
    }

    @Override // com.oplus.aiunit.vision.o93
    public void k(s85 s85Var) {
        jse.z(this.b == null, "May only be called before start");
        jse.t(s85Var, "decompressorRegistry");
        this.i.add(new e(s85Var));
    }

    @Override // com.oplus.aiunit.vision.o93
    public void l(k75 k75Var) {
        jse.z(this.b == null, "May only be called before start");
        this.i.add(new RunnableC0616h(k75Var));
    }

    @Override // com.oplus.aiunit.vision.o93
    public void m(String str) {
        jse.t(str, "authority");
        this.i.add(new j(str));
    }

    @Override // com.oplus.aiunit.vision.o93
    public void n(ClientStreamListener clientStreamListener) {
        Status status;
        boolean z;
        jse.t(clientStreamListener, "listener");
        jse.z(this.b == null, "already started");
        synchronized (this) {
            try {
                status = this.d;
                z = this.a;
                if (!z) {
                    o oVar = new o(clientStreamListener);
                    this.f = oVar;
                    clientStreamListener = oVar;
                }
                this.b = clientStreamListener;
                this.g = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (status != null) {
            clientStreamListener.d(status, ClientStreamListener.RpcProgress.PROCESSED, new io.grpc.g());
        } else if (z) {
            s(clientStreamListener);
        }
    }

    public final void q(Runnable runnable) {
        jse.z(this.b != null, "May only be called after start");
        synchronized (this) {
            try {
                if (this.a) {
                    runnable.run();
                } else {
                    this.e.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r() {
        o oVar;
        List list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.e.isEmpty()) {
                    break;
                }
                list = this.e;
                this.e = arrayList;
            }
            if (oVar == null) {
                oVar.g();
                return;
            }
            return;
            list.clear();
            arrayList = list;
        }
        this.e = null;
        this.a = true;
        oVar = this.f;
        if (oVar == null) {
        }
    }

    public final void s(ClientStreamListener clientStreamListener) {
        Iterator<Runnable> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.i = null;
        this.c.n(clientStreamListener);
    }

    public void t(Status status) {
    }

    public final void u(o93 o93Var) {
        o93 o93Var2 = this.c;
        jse.C(o93Var2 == null, "realStream already set to %s", o93Var2);
        this.c = o93Var;
        this.h = System.nanoTime();
    }

    public final Runnable v(o93 o93Var) {
        synchronized (this) {
            try {
                if (this.c != null) {
                    return null;
                }
                u((o93) jse.t(o93Var, "stream"));
                ClientStreamListener clientStreamListener = this.b;
                if (clientStreamListener == null) {
                    this.e = null;
                    this.a = true;
                }
                if (clientStreamListener == null) {
                    return null;
                }
                s(clientStreamListener);
                return new i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
