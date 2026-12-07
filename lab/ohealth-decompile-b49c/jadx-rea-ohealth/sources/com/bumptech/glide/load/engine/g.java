package com.bumptech.glide.load.engine;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.h;
import com.oplus.aiunit.vision.be7;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.i0h;
import com.oplus.aiunit.vision.nka;
import com.oplus.aiunit.vision.pse;
import com.oplus.aiunit.vision.q27;
import com.oplus.aiunit.vision.rx6;
import com.oplus.aiunit.vision.x5l;
import com.oplus.aiunit.vision.ze8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes9.dex */
public class g<R> implements DecodeJob.b<R>, be7.f {
    public static final c H = new c();
    public boolean A;
    public GlideException B;
    public boolean C;
    public h<?> D;
    public DecodeJob<R> E;
    public volatile boolean F;
    public boolean G;
    public final e i;
    public final x5l j;
    public final h.a k;
    public final Pools.Pool<g<?>> l;
    public final c m;
    public final rx6 n;
    public final ze8 o;
    public final ze8 p;
    public final ze8 q;
    public final ze8 r;
    public final AtomicInteger s;
    public nka t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public d0h<?> y;
    public DataSource z;

    public class a implements Runnable {
        public final i0h i;

        public a(i0h i0hVar) {
            this.i = i0hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.i.h()) {
                synchronized (g.this) {
                    try {
                        if (g.this.i.b(this.i)) {
                            g.this.e(this.i);
                        }
                        g.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public class b implements Runnable {
        public final i0h i;

        public b(i0h i0hVar) {
            this.i = i0hVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.i.h()) {
                synchronized (g.this) {
                    try {
                        if (g.this.i.b(this.i)) {
                            g.this.D.b();
                            g.this.g(this.i);
                            g.this.r(this.i);
                        }
                        g.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    @VisibleForTesting
    public static class c {
        public <R> h<R> a(d0h<R> d0hVar, boolean z, nka nkaVar, h.a aVar) {
            return new h<>(d0hVar, z, true, nkaVar, aVar);
        }
    }

    public static final class d {
        public final i0h a;
        public final Executor b;

        public d(i0h i0hVar, Executor executor) {
            this.a = i0hVar;
            this.b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.a.equals(((d) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public static final class e implements Iterable<d> {
        public final List<d> i;

        public e() {
            this(new ArrayList(2));
        }

        public static d d(i0h i0hVar) {
            return new d(i0hVar, q27.a());
        }

        public void a(i0h i0hVar, Executor executor) {
            this.i.add(new d(i0hVar, executor));
        }

        public boolean b(i0h i0hVar) {
            return this.i.contains(d(i0hVar));
        }

        public e c() {
            return new e(new ArrayList(this.i));
        }

        public void clear() {
            this.i.clear();
        }

        public void e(i0h i0hVar) {
            this.i.remove(d(i0hVar));
        }

        public boolean isEmpty() {
            return this.i.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<d> iterator() {
            return this.i.iterator();
        }

        public int size() {
            return this.i.size();
        }

        public e(List<d> list) {
            this.i = list;
        }
    }

    public g(ze8 ze8Var, ze8 ze8Var2, ze8 ze8Var3, ze8 ze8Var4, rx6 rx6Var, h.a aVar, Pools.Pool<g<?>> pool) {
        this(ze8Var, ze8Var2, ze8Var3, ze8Var4, rx6Var, aVar, pool, H);
    }

    private synchronized void q() {
        if (this.t == null) {
            throw new IllegalArgumentException();
        }
        this.i.clear();
        this.t = null;
        this.D = null;
        this.y = null;
        this.C = false;
        this.F = false;
        this.A = false;
        this.G = false;
        this.E.M(false);
        this.E = null;
        this.B = null;
        this.z = null;
        this.l.release(this);
    }

    public synchronized void a(i0h i0hVar, Executor executor) {
        try {
            this.j.c();
            this.i.a(i0hVar, executor);
            if (this.A) {
                k(1);
                executor.execute(new b(i0hVar));
            } else if (this.C) {
                k(1);
                executor.execute(new a(i0hVar));
            } else {
                pse.a(!this.F, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void b(GlideException glideException) {
        synchronized (this) {
            this.B = glideException;
        }
        n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void c(d0h<R> d0hVar, DataSource dataSource, boolean z) {
        synchronized (this) {
            this.y = d0hVar;
            this.z = dataSource;
            this.G = z;
        }
        o();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.b
    public void d(DecodeJob<?> decodeJob) {
        j().execute(decodeJob);
    }

    @GuardedBy("this")
    public void e(i0h i0hVar) {
        try {
            i0hVar.b(this.B);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    @Override // com.oplus.aiunit.vision.be7.f
    @NonNull
    public x5l f() {
        return this.j;
    }

    @GuardedBy("this")
    public void g(i0h i0hVar) {
        try {
            i0hVar.c(this.D, this.z, this.G);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    public void h() {
        if (m()) {
            return;
        }
        this.F = true;
        this.E.i();
        this.n.d(this, this.t);
    }

    public void i() {
        h<?> hVar;
        synchronized (this) {
            try {
                this.j.c();
                pse.a(m(), "Not yet complete!");
                int iDecrementAndGet = this.s.decrementAndGet();
                pse.a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    hVar = this.D;
                    q();
                } else {
                    hVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (hVar != null) {
            hVar.e();
        }
    }

    public final ze8 j() {
        return this.v ? this.q : this.w ? this.r : this.p;
    }

    public synchronized void k(int i) {
        h<?> hVar;
        pse.a(m(), "Not yet complete!");
        if (this.s.getAndAdd(i) == 0 && (hVar = this.D) != null) {
            hVar.b();
        }
    }

    @VisibleForTesting
    public synchronized g<R> l(nka nkaVar, boolean z, boolean z2, boolean z3, boolean z4) {
        this.t = nkaVar;
        this.u = z;
        this.v = z2;
        this.w = z3;
        this.x = z4;
        return this;
    }

    public final boolean m() {
        return this.C || this.A || this.F;
    }

    public void n() {
        synchronized (this) {
            try {
                this.j.c();
                if (this.F) {
                    q();
                    return;
                }
                if (this.i.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.C) {
                    throw new IllegalStateException("Already failed once");
                }
                this.C = true;
                nka nkaVar = this.t;
                e eVarC = this.i.c();
                k(eVarC.size() + 1);
                this.n.c(this, nkaVar, null);
                Iterator<d> it = eVarC.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    next.b.execute(new a(next.a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o() {
        synchronized (this) {
            try {
                this.j.c();
                if (this.F) {
                    this.y.recycle();
                    q();
                    return;
                }
                if (this.i.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.A) {
                    throw new IllegalStateException("Already have resource");
                }
                this.D = this.m.a(this.y, this.u, this.t, this.k);
                this.A = true;
                e eVarC = this.i.c();
                k(eVarC.size() + 1);
                this.n.c(this, this.t, this.D);
                Iterator<d> it = eVarC.iterator();
                while (it.hasNext()) {
                    d next = it.next();
                    next.b.execute(new b(next.a));
                }
                i();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean p() {
        return this.x;
    }

    public synchronized void r(i0h i0hVar) {
        try {
            this.j.c();
            this.i.e(i0hVar);
            if (this.i.isEmpty()) {
                h();
                if (this.A || this.C) {
                    if (this.s.get() == 0) {
                        q();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void s(DecodeJob<R> decodeJob) {
        try {
            this.E = decodeJob;
            (decodeJob.T() ? this.o : j()).execute(decodeJob);
        } catch (Throwable th) {
            throw th;
        }
    }

    @VisibleForTesting
    public g(ze8 ze8Var, ze8 ze8Var2, ze8 ze8Var3, ze8 ze8Var4, rx6 rx6Var, h.a aVar, Pools.Pool<g<?>> pool, c cVar) {
        this.i = new e();
        this.j = x5l.a();
        this.s = new AtomicInteger();
        this.o = ze8Var;
        this.p = ze8Var2;
        this.q = ze8Var3;
        this.r = ze8Var4;
        this.n = rx6Var;
        this.k = aVar;
        this.l = pool;
        this.m = cVar;
    }
}
