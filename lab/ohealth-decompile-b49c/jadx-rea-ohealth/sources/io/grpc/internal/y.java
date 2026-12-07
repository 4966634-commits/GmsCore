package io.grpc.internal;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.oplus.aiunit.vision.awc;
import com.oplus.aiunit.vision.jcd;
import com.oplus.aiunit.vision.jse;
import com.oplus.aiunit.vision.k75;
import com.oplus.aiunit.vision.lb9;
import com.oplus.aiunit.vision.o93;
import com.oplus.aiunit.vision.p8a;
import com.oplus.aiunit.vision.p93;
import com.oplus.aiunit.vision.qq3;
import com.oplus.aiunit.vision.r3h;
import com.oplus.aiunit.vision.s85;
import com.oplus.aiunit.vision.yhm;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.g;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.d0;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes12.dex */
public abstract class y<ReqT> implements o93 {
    public static final g.AbstractC0611g<String> A;
    public static final g.AbstractC0611g<String> B;
    public static final Status C;
    public static Random D;
    public static final boolean E;
    public final MethodDescriptor<ReqT, ?> a;
    public final Executor b;
    public final ScheduledExecutorService d;
    public final io.grpc.g e;
    public final r3h f;
    public final lb9 g;
    public final boolean h;
    public final t j;
    public final long k;
    public final long l;
    public final d0 m;
    public C0618y s;
    public long t;
    public ClientStreamListener u;
    public u v;
    public u w;
    public long x;
    public Status y;
    public boolean z;
    public final Executor c = new yhm(new a());
    public final Object i = new Object();
    public final p8a n = new p8a();
    public volatile a0 o = new a0(new ArrayList(8), Collections.EMPTY_LIST, null, null, false, false, false, 0);
    public final AtomicBoolean p = new AtomicBoolean();
    public final AtomicInteger q = new AtomicInteger();
    public final AtomicInteger r = new AtomicInteger();

    public class a implements Thread.UncaughtExceptionHandler {
        public a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            throw Status.l(th).r("Uncaught exception in the SynchronizationContext. Re-thrown.").d();
        }
    }

    public static final class a0 {
        public final boolean a;
        public final List<r> b;
        public final Collection<c0> c;
        public final Collection<c0> d;
        public final int e;
        public final c0 f;
        public final boolean g;
        public final boolean h;

        public a0(List<r> list, Collection<c0> collection, Collection<c0> collection2, c0 c0Var, boolean z, boolean z2, boolean z3, int i) {
            this.b = list;
            this.c = (Collection) jse.t(collection, "drainedSubstreams");
            this.f = c0Var;
            this.d = collection2;
            this.g = z;
            this.a = z2;
            this.h = z3;
            this.e = i;
            jse.z(!z2 || list == null, "passThrough should imply buffer is null");
            jse.z((z2 && c0Var == null) ? false : true, "passThrough should imply winningSubstream != null");
            jse.z(!z2 || (collection.size() == 1 && collection.contains(c0Var)) || (collection.size() == 0 && c0Var.b), "passThrough should imply winningSubstream is drained");
            jse.z((z && c0Var == null) ? false : true, "cancelled should imply committed");
        }

        public a0 a(c0 c0Var) {
            Collection collectionUnmodifiableCollection;
            jse.z(!this.h, "hedging frozen");
            jse.z(this.f == null, "already committed");
            if (this.d == null) {
                collectionUnmodifiableCollection = Collections.singleton(c0Var);
            } else {
                ArrayList arrayList = new ArrayList(this.d);
                arrayList.add(c0Var);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
            return new a0(this.b, this.c, collectionUnmodifiableCollection, this.f, this.g, this.a, this.h, this.e + 1);
        }

        public a0 b() {
            return new a0(this.b, this.c, this.d, this.f, true, this.a, this.h, this.e);
        }

        public a0 c(c0 c0Var) {
            List<r> list;
            boolean z;
            Collection collectionSingleton;
            jse.z(this.f == null, "Already committed");
            List<r> list2 = this.b;
            if (this.c.contains(c0Var)) {
                collectionSingleton = Collections.singleton(c0Var);
                list = null;
                z = true;
            } else {
                list = list2;
                z = false;
                collectionSingleton = Collections.EMPTY_LIST;
            }
            return new a0(list, collectionSingleton, this.d, c0Var, this.g, z, this.h, this.e);
        }

        public a0 d() {
            return this.h ? this : new a0(this.b, this.c, this.d, this.f, this.g, this.a, true, this.e);
        }

        public a0 e(c0 c0Var) {
            ArrayList arrayList = new ArrayList(this.d);
            arrayList.remove(c0Var);
            return new a0(this.b, this.c, Collections.unmodifiableCollection(arrayList), this.f, this.g, this.a, this.h, this.e);
        }

        public a0 f(c0 c0Var, c0 c0Var2) {
            ArrayList arrayList = new ArrayList(this.d);
            arrayList.remove(c0Var);
            arrayList.add(c0Var2);
            return new a0(this.b, this.c, Collections.unmodifiableCollection(arrayList), this.f, this.g, this.a, this.h, this.e);
        }

        public a0 g(c0 c0Var) {
            c0Var.b = true;
            if (!this.c.contains(c0Var)) {
                return this;
            }
            ArrayList arrayList = new ArrayList(this.c);
            arrayList.remove(c0Var);
            return new a0(this.b, Collections.unmodifiableCollection(arrayList), this.d, this.f, this.g, this.a, this.h, this.e);
        }

        public a0 h(c0 c0Var) {
            Collection collectionUnmodifiableCollection;
            jse.z(!this.a, "Already passThrough");
            if (c0Var.b) {
                collectionUnmodifiableCollection = this.c;
            } else if (this.c.isEmpty()) {
                collectionUnmodifiableCollection = Collections.singletonList(c0Var);
            } else {
                ArrayList arrayList = new ArrayList(this.c);
                arrayList.add(c0Var);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
            Collection collection = collectionUnmodifiableCollection;
            c0 c0Var2 = this.f;
            boolean z = c0Var2 != null;
            List<r> list = this.b;
            if (z) {
                jse.z(c0Var2 == c0Var, "Another RPC attempt has already committed");
                list = null;
            }
            return new a0(list, collection, this.d, this.f, this.g, z, this.h, this.e);
        }
    }

    public class b implements r {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.m(this.a);
        }
    }

    public final class b0 implements ClientStreamListener {
        public final c0 a;

        public class a implements Runnable {
            public final /* synthetic */ io.grpc.g i;

            public a(io.grpc.g gVar) {
                this.i = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                y.this.u.b(this.i);
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ u i;
            public final /* synthetic */ c0 j;

            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    b bVar = b.this;
                    y.this.d0(bVar.j);
                }
            }

            public b(u uVar, c0 c0Var) {
                this.i = uVar;
                this.j = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (this.i.a) {
                    try {
                        if (this.i.a()) {
                            return;
                        }
                        this.i.b();
                        y.this.b.execute(new a());
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                y.this.z = true;
                y.this.u.d(y.this.s.a, y.this.s.b, y.this.s.c);
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ c0 i;

            public d(c0 c0Var) {
                this.i = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                y.this.d0(this.i);
            }
        }

        public class e implements Runnable {
            public final /* synthetic */ d0.a i;

            public e(d0.a aVar) {
                this.i = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                y.this.u.a(this.i);
            }
        }

        public class f implements Runnable {
            public f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (y.this.z) {
                    return;
                }
                y.this.u.c();
            }
        }

        public b0(c0 c0Var) {
            this.a = c0Var;
        }

        @Override // io.grpc.internal.d0
        public void a(d0.a aVar) throws IOException {
            a0 a0Var = y.this.o;
            jse.z(a0Var.f != null, "Headers should be received prior to messages.");
            if (a0Var.f != this.a) {
                GrpcUtil.b(aVar);
            } else {
                y.this.c.execute(new e(aVar));
            }
        }

        @Override // io.grpc.internal.ClientStreamListener
        public void b(io.grpc.g gVar) {
            if (this.a.d > 0) {
                g.AbstractC0611g<String> abstractC0611g = y.A;
                gVar.e(abstractC0611g);
                gVar.o(abstractC0611g, String.valueOf(this.a.d));
            }
            y.this.a0(this.a);
            if (y.this.o.f == this.a) {
                if (y.this.m != null) {
                    y.this.m.c();
                }
                y.this.c.execute(new a(gVar));
            }
        }

        @Override // io.grpc.internal.d0
        public void c() {
            if (y.this.isReady()) {
                y.this.c.execute(new f());
            }
        }

        @Override // io.grpc.internal.ClientStreamListener
        public void d(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.g gVar) {
            u uVar;
            synchronized (y.this.i) {
                y yVar = y.this;
                yVar.o = yVar.o.g(this.a);
                y.this.n.a(status.n());
            }
            if (y.this.r.decrementAndGet() == Integer.MIN_VALUE) {
                y.this.c.execute(new c());
                return;
            }
            c0 c0Var = this.a;
            if (c0Var.c) {
                y.this.a0(c0Var);
                if (y.this.o.f == this.a) {
                    y.this.l0(status, rpcProgress, gVar);
                    return;
                }
                return;
            }
            ClientStreamListener.RpcProgress rpcProgress2 = ClientStreamListener.RpcProgress.MISCARRIED;
            if (rpcProgress == rpcProgress2 && y.this.q.incrementAndGet() > 1000) {
                y.this.a0(this.a);
                if (y.this.o.f == this.a) {
                    y.this.l0(Status.s.r("Too many transparent retries. Might be a bug in gRPC").q(status.d()), rpcProgress, gVar);
                    return;
                }
                return;
            }
            if (y.this.o.f == null) {
                if (rpcProgress == rpcProgress2 || (rpcProgress == ClientStreamListener.RpcProgress.REFUSED && y.this.p.compareAndSet(false, true))) {
                    c0 c0VarB0 = y.this.b0(this.a.d, true);
                    if (c0VarB0 == null) {
                        return;
                    }
                    if (y.this.h) {
                        synchronized (y.this.i) {
                            y yVar2 = y.this;
                            yVar2.o = yVar2.o.f(this.a, c0VarB0);
                        }
                    }
                    y.this.b.execute(new d(c0VarB0));
                    return;
                }
                if (rpcProgress != ClientStreamListener.RpcProgress.DROPPED) {
                    y.this.p.set(true);
                    if (y.this.h) {
                        v vVarF = f(status, gVar);
                        if (vVarF.a) {
                            y.this.k0(vVarF.b);
                        }
                        synchronized (y.this.i) {
                            try {
                                y yVar3 = y.this;
                                yVar3.o = yVar3.o.e(this.a);
                                if (vVarF.a) {
                                    y yVar4 = y.this;
                                    if (!yVar4.f0(yVar4.o)) {
                                        if (!y.this.o.d.isEmpty()) {
                                        }
                                    }
                                    return;
                                }
                            } finally {
                            }
                        }
                    } else {
                        x xVarG = g(status, gVar);
                        if (xVarG.a) {
                            c0 c0VarB02 = y.this.b0(this.a.d + 1, false);
                            if (c0VarB02 == null) {
                                return;
                            }
                            synchronized (y.this.i) {
                                y yVar5 = y.this;
                                uVar = new u(yVar5.i);
                                yVar5.v = uVar;
                            }
                            uVar.c(y.this.d.schedule(new b(uVar, c0VarB02), xVarG.b, TimeUnit.NANOSECONDS));
                            return;
                        }
                    }
                } else if (y.this.h) {
                    y.this.e0();
                }
            }
            y.this.a0(this.a);
            if (y.this.o.f == this.a) {
                y.this.l0(status, rpcProgress, gVar);
            }
        }

        public final Integer e(io.grpc.g gVar) {
            String str = (String) gVar.g(y.B);
            if (str == null) {
                return null;
            }
            try {
                return Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                return -1;
            }
        }

        public final v f(Status status, io.grpc.g gVar) {
            Integer numE = e(gVar);
            boolean zContains = y.this.g.c.contains(status.n());
            boolean z = (y.this.m == null || (!zContains && (numE == null || numE.intValue() >= 0))) ? false : !y.this.m.b();
            if (zContains && !z && !status.p() && numE != null && numE.intValue() > 0) {
                numE = 0;
            }
            return new v(zContains && !z, numE);
        }

        public final x g(Status status, io.grpc.g gVar) {
            long nanos = 0;
            boolean z = false;
            if (y.this.f == null) {
                return new x(false, 0L);
            }
            boolean zContains = y.this.f.f.contains(status.n());
            Integer numE = e(gVar);
            boolean z2 = (y.this.m == null || (!zContains && (numE == null || numE.intValue() >= 0))) ? false : !y.this.m.b();
            if (y.this.f.a > this.a.d + 1 && !z2) {
                if (numE == null) {
                    if (zContains) {
                        nanos = y.g0(y.this.x);
                        y.this.x = Math.min((long) (r10.x * y.this.f.d), y.this.f.c);
                        z = true;
                    }
                } else if (numE.intValue() >= 0) {
                    nanos = TimeUnit.MILLISECONDS.toNanos(numE.intValue());
                    y yVar = y.this;
                    yVar.x = yVar.f.b;
                    z = true;
                }
            }
            return new x(z, nanos);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ Collection i;
        public final /* synthetic */ c0 j;
        public final /* synthetic */ Future k;
        public final /* synthetic */ boolean l;
        public final /* synthetic */ Future m;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                y.this.z = true;
                y.this.u.d(y.this.s.a, y.this.s.b, y.this.s.c);
            }
        }

        public c(Collection collection, c0 c0Var, Future future, boolean z, Future future2) {
            this.i = collection;
            this.j = c0Var;
            this.k = future;
            this.l = z;
            this.m = future2;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (c0 c0Var : this.i) {
                if (c0Var != this.j) {
                    c0Var.a.i(y.C);
                }
            }
            Future future = this.k;
            if (future != null) {
                future.cancel(false);
                if (!this.l && y.this.r.decrementAndGet() == Integer.MIN_VALUE) {
                    y.this.c.execute(new a());
                }
            }
            Future future2 = this.m;
            if (future2 != null) {
                future2.cancel(false);
            }
            y.this.i0();
        }
    }

    public static final class c0 {
        public o93 a;
        public boolean b;
        public boolean c;
        public final int d;

        public c0(int i) {
            this.d = i;
        }
    }

    public class d implements r {
        public final /* synthetic */ qq3 a;

        public d(qq3 qq3Var) {
            this.a = qq3Var;
        }

        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.e(this.a);
        }
    }

    public static final class d0 {
        public final int a;
        public final int b;
        public final int c;
        public final AtomicInteger d;

        public d0(float f, float f2) {
            AtomicInteger atomicInteger = new AtomicInteger();
            this.d = atomicInteger;
            this.c = (int) (f2 * 1000.0f);
            int i = (int) (f * 1000.0f);
            this.a = i;
            this.b = i / 2;
            atomicInteger.set(i);
        }

        public boolean a() {
            return this.d.get() > this.b;
        }

        public boolean b() {
            int i;
            int i2;
            do {
                i = this.d.get();
                if (i == 0) {
                    return false;
                }
                i2 = i - 1000;
            } while (!this.d.compareAndSet(i, Math.max(i2, 0)));
            return i2 > this.b;
        }

        public void c() {
            int i;
            int i2;
            do {
                i = this.d.get();
                i2 = this.a;
                if (i == i2) {
                    return;
                }
            } while (!this.d.compareAndSet(i, Math.min(this.c + i, i2)));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d0)) {
                return false;
            }
            d0 d0Var = (d0) obj;
            return this.a == d0Var.a && this.c == d0Var.c;
        }

        public int hashCode() {
            return jcd.b(Integer.valueOf(this.a), Integer.valueOf(this.c));
        }
    }

    public class e implements r {
        public final /* synthetic */ k75 a;

        public e(k75 k75Var) {
            this.a = k75Var;
        }

        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.l(this.a);
        }
    }

    public class f implements r {
        public final /* synthetic */ s85 a;

        public f(s85 s85Var) {
            this.a = s85Var;
        }

        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.k(this.a);
        }
    }

    public class g implements r {
        public g() {
        }

        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.flush();
        }
    }

    public class h implements r {
        public final /* synthetic */ boolean a;

        public h(boolean z) {
            this.a = z;
        }

        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.g(this.a);
        }
    }

    public class i implements r {
        public i() {
        }

        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.j();
        }
    }

    public class j implements r {
        public final /* synthetic */ int a;

        public j(int i) {
            this.a = i;
        }

        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.b(this.a);
        }
    }

    public class k implements r {
        public final /* synthetic */ int a;

        public k(int i) {
            this.a = i;
        }

        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.c(this.a);
        }
    }

    public class l implements r {
        public l() {
        }

        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.f();
        }
    }

    public class m implements r {
        public final /* synthetic */ int a;

        public m(int i) {
            this.a = i;
        }

        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.a(this.a);
        }
    }

    public class n implements r {
        public final /* synthetic */ Object a;

        public n(Object obj) {
            this.a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.d(y.this.a.i(this.a));
            c0Var.a.flush();
        }
    }

    public class o extends p93.a {
        public final /* synthetic */ p93 a;

        public o(p93 p93Var) {
            this.a = p93Var;
        }

        @Override // com.oplus.aiunit.vision.p93.a
        public p93 a(p93.b bVar, io.grpc.g gVar) {
            return this.a;
        }
    }

    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y.this.z) {
                return;
            }
            y.this.u.c();
        }
    }

    public class q implements Runnable {
        public final /* synthetic */ Status i;
        public final /* synthetic */ ClientStreamListener.RpcProgress j;
        public final /* synthetic */ io.grpc.g k;

        public q(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.g gVar) {
            this.i = status;
            this.j = rpcProgress;
            this.k = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            y.this.z = true;
            y.this.u.d(this.i, this.j, this.k);
        }
    }

    public interface r {
        void a(c0 c0Var);
    }

    public class s extends p93 {
        public final c0 b;
        public long c;

        public s(c0 c0Var) {
            this.b = c0Var;
        }

        @Override // com.oplus.aiunit.vision.wgl
        public void h(long j) {
            if (y.this.o.f != null) {
                return;
            }
            synchronized (y.this.i) {
                try {
                    if (y.this.o.f == null && !this.b.b) {
                        long j2 = this.c + j;
                        this.c = j2;
                        if (j2 <= y.this.t) {
                            return;
                        }
                        if (this.c > y.this.k) {
                            this.b.c = true;
                        } else {
                            long jA = y.this.j.a(this.c - y.this.t);
                            y.this.t = this.c;
                            if (jA > y.this.l) {
                                this.b.c = true;
                            }
                        }
                        c0 c0Var = this.b;
                        Runnable runnableZ = c0Var.c ? y.this.Z(c0Var) : null;
                        if (runnableZ != null) {
                            runnableZ.run();
                        }
                    }
                } finally {
                }
            }
        }
    }

    public static final class t {
        public final AtomicLong a = new AtomicLong();

        public long a(long j) {
            return this.a.addAndGet(j);
        }
    }

    public static final class u {
        public final Object a;
        public Future<?> b;
        public boolean c;

        public u(Object obj) {
            this.a = obj;
        }

        public boolean a() {
            return this.c;
        }

        public Future<?> b() {
            this.c = true;
            return this.b;
        }

        public void c(Future<?> future) {
            boolean z;
            synchronized (this.a) {
                try {
                    z = this.c;
                    if (!z) {
                        this.b = future;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                future.cancel(false);
            }
        }
    }

    public static final class v {
        public final boolean a;
        public final Integer b;

        public v(boolean z, Integer num) {
            this.a = z;
            this.b = num;
        }
    }

    public final class w implements Runnable {
        public final u i;

        public class a implements Runnable {
            public final /* synthetic */ c0 i;

            public a(c0 c0Var) {
                this.i = c0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                u uVar;
                boolean z;
                synchronized (y.this.i) {
                    try {
                        uVar = null;
                        if (w.this.i.a()) {
                            z = true;
                        } else {
                            y yVar = y.this;
                            yVar.o = yVar.o.a(this.i);
                            y yVar2 = y.this;
                            if (yVar2.f0(yVar2.o) && (y.this.m == null || y.this.m.a())) {
                                y yVar3 = y.this;
                                uVar = new u(yVar3.i);
                                yVar3.w = uVar;
                            } else {
                                y yVar4 = y.this;
                                yVar4.o = yVar4.o.d();
                                y.this.w = null;
                            }
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    this.i.a.n(new b0(this.i));
                    this.i.a.i(Status.f.r("Unneeded hedging"));
                } else {
                    if (uVar != null) {
                        uVar.c(y.this.d.schedule(new w(uVar), y.this.g.b, TimeUnit.NANOSECONDS));
                    }
                    y.this.d0(this.i);
                }
            }
        }

        public w(u uVar) {
            this.i = uVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            y yVar = y.this;
            c0 c0VarB0 = yVar.b0(yVar.o.e, false);
            if (c0VarB0 == null) {
                return;
            }
            y.this.b.execute(new a(c0VarB0));
        }
    }

    public static final class x {
        public final boolean a;
        public final long b;

        public x(boolean z, long j) {
            this.a = z;
            this.b = j;
        }
    }

    /* renamed from: io.grpc.internal.y$y, reason: collision with other inner class name */
    public static final class C0618y {
        public final Status a;
        public final ClientStreamListener.RpcProgress b;
        public final io.grpc.g c;

        public C0618y(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.g gVar) {
            this.a = status;
            this.b = rpcProgress;
            this.c = gVar;
        }
    }

    public class z implements r {
        public z() {
        }

        @Override // io.grpc.internal.y.r
        public void a(c0 c0Var) {
            c0Var.a.n(new b0(c0Var));
        }
    }

    static {
        g.d<String> dVar = io.grpc.g.e;
        A = g.AbstractC0611g.d("grpc-previous-rpc-attempts", dVar);
        B = g.AbstractC0611g.d("grpc-retry-pushback-ms", dVar);
        C = Status.f.r("Stream thrown away because RetriableStream committed");
        D = new Random();
        E = GrpcUtil.e("GRPC_EXPERIMENTAL_XDS_RLS_LB", true);
    }

    public y(MethodDescriptor<ReqT, ?> methodDescriptor, io.grpc.g gVar, t tVar, long j2, long j3, Executor executor, ScheduledExecutorService scheduledExecutorService, r3h r3hVar, lb9 lb9Var, d0 d0Var) {
        this.a = methodDescriptor;
        this.j = tVar;
        this.k = j2;
        this.l = j3;
        this.b = executor;
        this.d = scheduledExecutorService;
        this.e = gVar;
        this.f = r3hVar;
        if (r3hVar != null) {
            this.x = r3hVar.b;
        }
        this.g = lb9Var;
        jse.e(r3hVar == null || lb9Var == null, "Should not provide both retryPolicy and hedgingPolicy");
        this.h = lb9Var != null;
        this.m = d0Var;
    }

    public static long g0(long j2) {
        return (long) (j2 * (E ? (D.nextDouble() * 0.8d) + 0.4d : D.nextDouble()));
    }

    public final Runnable Z(c0 c0Var) {
        Future<?> future;
        Future<?> future2;
        synchronized (this.i) {
            try {
                if (this.o.f != null) {
                    return null;
                }
                Collection<c0> collection = this.o.c;
                this.o = this.o.c(c0Var);
                this.j.a(-this.t);
                u uVar = this.v;
                boolean zA = uVar != null ? uVar.a() : false;
                u uVar2 = this.v;
                if (uVar2 != null) {
                    Future<?> futureB = uVar2.b();
                    this.v = null;
                    future = futureB;
                } else {
                    future = null;
                }
                u uVar3 = this.w;
                if (uVar3 != null) {
                    Future<?> futureB2 = uVar3.b();
                    this.w = null;
                    future2 = futureB2;
                } else {
                    future2 = null;
                }
                return new c(collection, c0Var, future, zA, future2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ogl
    public final void a(int i2) {
        a0 a0Var = this.o;
        if (a0Var.a) {
            a0Var.f.a.a(i2);
        } else {
            c0(new m(i2));
        }
    }

    public final void a0(c0 c0Var) {
        Runnable runnableZ = Z(c0Var);
        if (runnableZ != null) {
            this.b.execute(runnableZ);
        }
    }

    @Override // com.oplus.aiunit.vision.o93
    public final void b(int i2) {
        c0(new j(i2));
    }

    public final c0 b0(int i2, boolean z2) {
        int i3;
        do {
            i3 = this.r.get();
            if (i3 < 0) {
                return null;
            }
        } while (!this.r.compareAndSet(i3, i3 + 1));
        c0 c0Var = new c0(i2);
        c0Var.a = h0(n0(this.e, i2), new o(new s(c0Var)), i2, z2);
        return c0Var;
    }

    @Override // com.oplus.aiunit.vision.o93
    public final void c(int i2) {
        c0(new k(i2));
    }

    public final void c0(r rVar) {
        Collection<c0> collection;
        synchronized (this.i) {
            try {
                if (!this.o.a) {
                    this.o.b.add(rVar);
                }
                collection = this.o.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator<c0> it = collection.iterator();
        while (it.hasNext()) {
            rVar.a(it.next());
        }
    }

    @Override // com.oplus.aiunit.vision.ogl
    public final void d(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0036, code lost:
    
        if (r1 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0038, code lost:
    
        r8.c.execute(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003e, code lost:
    
        if (r2 != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0040, code lost:
    
        r9.a.n(new io.grpc.internal.y.b0(r8, r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x004a, code lost:
    
        r0 = r9.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0050, code lost:
    
        if (r8.o.f != r9) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0052, code lost:
    
        r8 = r8.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0055, code lost:
    
        r8 = io.grpc.internal.y.C;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0057, code lost:
    
        r0.i(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        r0 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
    
        if (r0.hasNext() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0092, code lost:
    
        r4 = (io.grpc.internal.y.r) r0.next();
        r4.a(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009d, code lost:
    
        if ((r4 instanceof io.grpc.internal.y.z) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x009f, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a0, code lost:
    
        r4 = r8.o;
        r5 = r4.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a4, code lost:
    
        if (r5 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a6, code lost:
    
        if (r5 == r9) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ab, code lost:
    
        if (r4.g == false) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d0(c0 c0Var) {
        int iMin;
        int i2 = 0;
        p pVar = null;
        boolean z2 = false;
        ArrayList arrayList = null;
        while (true) {
            synchronized (this.i) {
                try {
                    a0 a0Var = this.o;
                    c0 c0Var2 = a0Var.f;
                    if (c0Var2 == null || c0Var2 == c0Var) {
                        if (!a0Var.g) {
                            if (i2 == a0Var.b.size()) {
                                this.o = a0Var.h(c0Var);
                                if (!isReady()) {
                                    return;
                                } else {
                                    pVar = new p();
                                }
                            } else {
                                if (c0Var.b) {
                                    return;
                                }
                                iMin = Math.min(i2 + 128, a0Var.b.size());
                                if (arrayList == null) {
                                    arrayList = new ArrayList(a0Var.b.subList(i2, iMin));
                                } else {
                                    arrayList.clear();
                                    arrayList.addAll(a0Var.b.subList(i2, iMin));
                                }
                            }
                        }
                    }
                } finally {
                }
            }
            i2 = iMin;
        }
    }

    @Override // com.oplus.aiunit.vision.ogl
    public final void e(qq3 qq3Var) {
        c0(new d(qq3Var));
    }

    public final void e0() {
        Future<?> future;
        synchronized (this.i) {
            try {
                u uVar = this.w;
                future = null;
                if (uVar != null) {
                    Future<?> futureB = uVar.b();
                    this.w = null;
                    future = futureB;
                }
                this.o = this.o.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    @Override // com.oplus.aiunit.vision.ogl
    public void f() {
        c0(new l());
    }

    public final boolean f0(a0 a0Var) {
        return a0Var.f == null && a0Var.e < this.g.a && !a0Var.h;
    }

    @Override // com.oplus.aiunit.vision.ogl
    public final void flush() {
        a0 a0Var = this.o;
        if (a0Var.a) {
            a0Var.f.a.flush();
        } else {
            c0(new g());
        }
    }

    @Override // com.oplus.aiunit.vision.o93
    public final void g(boolean z2) {
        c0(new h(z2));
    }

    @Override // com.oplus.aiunit.vision.o93
    public void h(p8a p8aVar) {
        a0 a0Var;
        synchronized (this.i) {
            p8aVar.b("closed", this.n);
            a0Var = this.o;
        }
        if (a0Var.f != null) {
            p8a p8aVar2 = new p8a();
            a0Var.f.a.h(p8aVar2);
            p8aVar.b("committed", p8aVar2);
            return;
        }
        p8a p8aVar3 = new p8a();
        for (c0 c0Var : a0Var.c) {
            p8a p8aVar4 = new p8a();
            c0Var.a.h(p8aVar4);
            p8aVar3.a(p8aVar4);
        }
        p8aVar.b(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, p8aVar3);
    }

    public abstract o93 h0(io.grpc.g gVar, p93.a aVar, int i2, boolean z2);

    @Override // com.oplus.aiunit.vision.o93
    public final void i(Status status) {
        c0 c0Var;
        c0 c0Var2 = new c0(0);
        c0Var2.a = new awc();
        Runnable runnableZ = Z(c0Var2);
        if (runnableZ != null) {
            synchronized (this.i) {
                this.o = this.o.h(c0Var2);
            }
            runnableZ.run();
            l0(status, ClientStreamListener.RpcProgress.PROCESSED, new io.grpc.g());
            return;
        }
        synchronized (this.i) {
            try {
                if (this.o.c.contains(this.o.f)) {
                    c0Var = this.o.f;
                } else {
                    this.y = status;
                    c0Var = null;
                }
                this.o = this.o.b();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c0Var != null) {
            c0Var.a.i(status);
        }
    }

    public abstract void i0();

    @Override // com.oplus.aiunit.vision.ogl
    public final boolean isReady() {
        Iterator<c0> it = this.o.c.iterator();
        while (it.hasNext()) {
            if (it.next().a.isReady()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.o93
    public final void j() {
        c0(new i());
    }

    public abstract Status j0();

    @Override // com.oplus.aiunit.vision.o93
    public final void k(s85 s85Var) {
        c0(new f(s85Var));
    }

    public final void k0(Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            e0();
            return;
        }
        synchronized (this.i) {
            try {
                u uVar = this.w;
                if (uVar == null) {
                    return;
                }
                Future<?> futureB = uVar.b();
                u uVar2 = new u(this.i);
                this.w = uVar2;
                if (futureB != null) {
                    futureB.cancel(false);
                }
                uVar2.c(this.d.schedule(new w(uVar2), num.intValue(), TimeUnit.MILLISECONDS));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.o93
    public final void l(k75 k75Var) {
        c0(new e(k75Var));
    }

    public final void l0(Status status, ClientStreamListener.RpcProgress rpcProgress, io.grpc.g gVar) {
        this.s = new C0618y(status, rpcProgress, gVar);
        if (this.r.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            this.c.execute(new q(status, rpcProgress, gVar));
        }
    }

    @Override // com.oplus.aiunit.vision.o93
    public final void m(String str) {
        c0(new b(str));
    }

    public final void m0(ReqT reqt) {
        a0 a0Var = this.o;
        if (a0Var.a) {
            a0Var.f.a.d(this.a.i(reqt));
        } else {
            c0(new n(reqt));
        }
    }

    @Override // com.oplus.aiunit.vision.o93
    public final void n(ClientStreamListener clientStreamListener) {
        u uVar;
        d0 d0Var;
        this.u = clientStreamListener;
        Status statusJ0 = j0();
        if (statusJ0 != null) {
            i(statusJ0);
            return;
        }
        synchronized (this.i) {
            this.o.b.add(new z());
        }
        c0 c0VarB0 = b0(0, false);
        if (c0VarB0 == null) {
            return;
        }
        if (this.h) {
            synchronized (this.i) {
                try {
                    this.o = this.o.a(c0VarB0);
                    if (f0(this.o) && ((d0Var = this.m) == null || d0Var.a())) {
                        uVar = new u(this.i);
                        this.w = uVar;
                    } else {
                        uVar = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (uVar != null) {
                uVar.c(this.d.schedule(new w(uVar), this.g.b, TimeUnit.NANOSECONDS));
            }
        }
        d0(c0VarB0);
    }

    public final io.grpc.g n0(io.grpc.g gVar, int i2) {
        io.grpc.g gVar2 = new io.grpc.g();
        gVar2.l(gVar);
        if (i2 > 0) {
            gVar2.o(A, String.valueOf(i2));
        }
        return gVar2;
    }
}
