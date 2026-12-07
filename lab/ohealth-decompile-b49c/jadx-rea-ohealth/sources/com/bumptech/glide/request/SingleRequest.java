package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.b;
import com.bumptech.glide.c;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.f;
import com.oplus.aiunit.vision.bqi;
import com.oplus.aiunit.vision.d0h;
import com.oplus.aiunit.vision.e9o;
import com.oplus.aiunit.vision.ff8;
import com.oplus.aiunit.vision.gxg;
import com.oplus.aiunit.vision.h97;
import com.oplus.aiunit.vision.i0h;
import com.oplus.aiunit.vision.ikm;
import com.oplus.aiunit.vision.q1b;
import com.oplus.aiunit.vision.qd1;
import com.oplus.aiunit.vision.syg;
import com.oplus.aiunit.vision.vtn;
import com.oplus.aiunit.vision.x5l;
import com.oplus.aiunit.vision.xk6;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class SingleRequest<R> implements gxg, bqi, i0h {
    public static final boolean E = Log.isLoggable("GlideRequest", 2);

    @GuardedBy("requestLock")
    public int A;

    @GuardedBy("requestLock")
    public int B;

    @GuardedBy("requestLock")
    public boolean C;

    @Nullable
    public RuntimeException D;
    public int a;

    @Nullable
    public final String b;
    public final x5l c;
    public final Object d;

    @Nullable
    public final syg<R> e;
    public final RequestCoordinator f;
    public final Context g;
    public final c h;

    @Nullable
    public final Object i;
    public final Class<R> j;
    public final qd1<?> k;
    public final int l;
    public final int m;
    public final Priority n;
    public final ikm<R> o;

    @Nullable
    public final List<syg<R>> p;
    public final vtn<? super R> q;
    public final Executor r;

    @GuardedBy("requestLock")
    public d0h<R> s;

    @GuardedBy("requestLock")
    public f.d t;

    @GuardedBy("requestLock")
    public long u;
    public volatile f v;

    @GuardedBy("requestLock")
    public Status w;

    @Nullable
    @GuardedBy("requestLock")
    public Drawable x;

    @Nullable
    @GuardedBy("requestLock")
    public Drawable y;

    @Nullable
    @GuardedBy("requestLock")
    public Drawable z;

    public enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public SingleRequest(Context context, c cVar, @NonNull Object obj, @Nullable Object obj2, Class<R> cls, qd1<?> qd1Var, int i, int i2, Priority priority, ikm<R> ikmVar, @Nullable syg<R> sygVar, @Nullable List<syg<R>> list, RequestCoordinator requestCoordinator, f fVar, vtn<? super R> vtnVar, Executor executor) {
        this.b = E ? String.valueOf(super.hashCode()) : null;
        this.c = x5l.a();
        this.d = obj;
        this.g = context;
        this.h = cVar;
        this.i = obj2;
        this.j = cls;
        this.k = qd1Var;
        this.l = i;
        this.m = i2;
        this.n = priority;
        this.o = ikmVar;
        this.e = sygVar;
        this.p = list;
        this.f = requestCoordinator;
        this.v = fVar;
        this.q = vtnVar;
        this.r = executor;
        this.w = Status.PENDING;
        if (this.D == null && cVar.g().a(b.d.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    public static int v(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    public static <R> SingleRequest<R> y(Context context, c cVar, Object obj, Object obj2, Class<R> cls, qd1<?> qd1Var, int i, int i2, Priority priority, ikm<R> ikmVar, syg<R> sygVar, @Nullable List<syg<R>> list, RequestCoordinator requestCoordinator, f fVar, vtn<? super R> vtnVar, Executor executor) {
        return new SingleRequest<>(context, cVar, obj, obj2, cls, qd1Var, i, i2, priority, ikmVar, sygVar, list, requestCoordinator, fVar, vtnVar, executor);
    }

    @GuardedBy("requestLock")
    public final void A(d0h<R> d0hVar, R r, DataSource dataSource, boolean z) {
        boolean z2;
        boolean z3;
        boolean zS = s();
        this.w = Status.COMPLETE;
        this.s = d0hVar;
        if (this.h.h() <= 3) {
            Log.d("Glide", "Finished loading " + r.getClass().getSimpleName() + " from " + dataSource + " for " + this.i + " with size [" + this.A + "x" + this.B + "] in " + q1b.a(this.u) + " ms");
        }
        x();
        boolean z4 = true;
        this.C = true;
        try {
            List<syg<R>> list = this.p;
            if (list != null) {
                z2 = false;
                for (syg<R> sygVar : list) {
                    R r2 = r;
                    DataSource dataSource2 = dataSource;
                    boolean zE = sygVar.e(r2, this.i, this.o, dataSource2, zS) | z2;
                    if (sygVar instanceof h97) {
                        z3 = z;
                        zE |= ((h97) sygVar).c(r2, this.i, this.o, dataSource2, zS, z3);
                    } else {
                        z3 = z;
                    }
                    dataSource = dataSource2;
                    z = z3;
                    z2 = zE;
                    r = r2;
                }
            } else {
                z2 = false;
            }
            R r3 = r;
            DataSource dataSource3 = dataSource;
            syg<R> sygVar2 = this.e;
            if (sygVar2 == null || !sygVar2.e(r3, this.i, this.o, dataSource3, zS)) {
                z4 = false;
            }
            if (!(z4 | z2)) {
                this.o.f(r3, this.q.a(dataSource3, zS));
            }
            this.C = false;
            ff8.f("GlideRequest", this.a);
        } catch (Throwable th) {
            this.C = false;
            throw th;
        }
    }

    @GuardedBy("requestLock")
    public final void B() {
        if (l()) {
            Drawable drawableQ = this.i == null ? q() : null;
            if (drawableQ == null) {
                drawableQ = p();
            }
            if (drawableQ == null) {
                drawableQ = r();
            }
            this.o.h(drawableQ);
        }
    }

    @Override // com.oplus.aiunit.vision.gxg
    public boolean a() {
        boolean z;
        synchronized (this.d) {
            z = this.w == Status.COMPLETE;
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.i0h
    public void b(GlideException glideException) {
        z(glideException, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.aiunit.vision.i0h
    public void c(d0h<?> d0hVar, DataSource dataSource, boolean z) {
        this.c.c();
        d0h<?> d0hVar2 = null;
        try {
            synchronized (this.d) {
                try {
                    this.t = null;
                    if (d0hVar == null) {
                        b(new GlideException("Expected to receive a Resource<R> with an object of " + this.j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = d0hVar.get();
                    try {
                        if (obj == null || !this.j.isAssignableFrom(obj.getClass())) {
                            this.s = null;
                            StringBuilder sb = new StringBuilder();
                            sb.append("Expected to receive an object of ");
                            sb.append(this.j);
                            sb.append(" but instead got ");
                            sb.append(obj != null ? obj.getClass() : "");
                            sb.append("{");
                            sb.append(obj);
                            sb.append("} inside Resource{");
                            sb.append(d0hVar);
                            sb.append("}.");
                            sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            b(new GlideException(sb.toString()));
                        } else if (m()) {
                            A(d0hVar, obj, dataSource, z);
                            return;
                        } else {
                            this.s = null;
                            this.w = Status.COMPLETE;
                            ff8.f("GlideRequest", this.a);
                        }
                        this.v.k(d0hVar);
                    } catch (Throwable th) {
                        d0hVar2 = d0hVar;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (d0hVar2 != null) {
                this.v.k(d0hVar2);
            }
            throw th3;
        }
    }

    @Override // com.oplus.aiunit.vision.gxg
    public void clear() {
        synchronized (this.d) {
            try {
                i();
                this.c.c();
                Status status = this.w;
                Status status2 = Status.CLEARED;
                if (status == status2) {
                    return;
                }
                n();
                d0h<R> d0hVar = this.s;
                if (d0hVar != null) {
                    this.s = null;
                } else {
                    d0hVar = null;
                }
                if (k()) {
                    this.o.c(r());
                }
                ff8.f("GlideRequest", this.a);
                this.w = status2;
                if (d0hVar != null) {
                    this.v.k(d0hVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.bqi
    public void d(int i, int i2) {
        this.c.c();
        synchronized (this.d) {
            try {
                boolean z = E;
                if (z) {
                    u("Got onSizeReady in " + q1b.a(this.u));
                }
                if (this.w != Status.WAITING_FOR_SIZE) {
                    return;
                }
                Status status = Status.RUNNING;
                this.w = status;
                float fA = this.k.A();
                this.A = v(i, fA);
                this.B = v(i2, fA);
                if (z) {
                    u("finished setup for calling load in " + q1b.a(this.u));
                }
                this.t = this.v.f(this.h, this.i, this.k.z(), this.A, this.B, this.k.y(), this.j, this.n, this.k.m(), this.k.D(), this.k.O(), this.k.K(), this.k.s(), this.k.I(), this.k.F(), this.k.E(), this.k.r(), this, this.r);
                if (this.w != status) {
                    this.t = null;
                }
                if (z) {
                    u("finished onSizeReady in " + q1b.a(this.u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.gxg
    public boolean e() {
        boolean z;
        synchronized (this.d) {
            z = this.w == Status.CLEARED;
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.gxg
    public boolean f() {
        boolean z;
        synchronized (this.d) {
            z = this.w == Status.COMPLETE;
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.gxg
    public boolean g(gxg gxgVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        qd1<?> qd1Var;
        Priority priority;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        qd1<?> qd1Var2;
        Priority priority2;
        int size2;
        if (!(gxgVar instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.d) {
            try {
                i = this.l;
                i2 = this.m;
                obj = this.i;
                cls = this.j;
                qd1Var = this.k;
                priority = this.n;
                List<syg<R>> list = this.p;
                size = list != null ? list.size() : 0;
            } finally {
            }
        }
        SingleRequest singleRequest = (SingleRequest) gxgVar;
        synchronized (singleRequest.d) {
            try {
                i3 = singleRequest.l;
                i4 = singleRequest.m;
                obj2 = singleRequest.i;
                cls2 = singleRequest.j;
                qd1Var2 = singleRequest.k;
                priority2 = singleRequest.n;
                List<syg<R>> list2 = singleRequest.p;
                size2 = list2 != null ? list2.size() : 0;
            } finally {
            }
        }
        return i == i3 && i2 == i4 && e9o.d(obj, obj2) && cls.equals(cls2) && e9o.c(qd1Var, qd1Var2) && priority == priority2 && size == size2;
    }

    @Override // com.oplus.aiunit.vision.i0h
    public Object h() {
        this.c.c();
        return this.d;
    }

    @GuardedBy("requestLock")
    public final void i() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // com.oplus.aiunit.vision.gxg
    public boolean isRunning() {
        boolean z;
        synchronized (this.d) {
            try {
                Status status = this.w;
                z = status == Status.RUNNING || status == Status.WAITING_FOR_SIZE;
            } finally {
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.gxg
    public void j() {
        synchronized (this.d) {
            try {
                i();
                this.c.c();
                this.u = q1b.b();
                Object obj = this.i;
                if (obj == null) {
                    if (e9o.v(this.l, this.m)) {
                        this.A = this.l;
                        this.B = this.m;
                    }
                    z(new GlideException("Received null model"), q() == null ? 5 : 3);
                    return;
                }
                Status status = this.w;
                Status status2 = Status.RUNNING;
                if (status == status2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (status == Status.COMPLETE) {
                    c(this.s, DataSource.MEMORY_CACHE, false);
                    return;
                }
                o(obj);
                this.a = ff8.b("GlideRequest");
                Status status3 = Status.WAITING_FOR_SIZE;
                this.w = status3;
                if (e9o.v(this.l, this.m)) {
                    d(this.l, this.m);
                } else {
                    this.o.i(this);
                }
                Status status4 = this.w;
                if ((status4 == status2 || status4 == status3) && l()) {
                    this.o.g(r());
                }
                if (E) {
                    u("finished run method in " + q1b.a(this.u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @GuardedBy("requestLock")
    public final boolean k() {
        RequestCoordinator requestCoordinator = this.f;
        return requestCoordinator == null || requestCoordinator.d(this);
    }

    @GuardedBy("requestLock")
    public final boolean l() {
        RequestCoordinator requestCoordinator = this.f;
        return requestCoordinator == null || requestCoordinator.h(this);
    }

    @GuardedBy("requestLock")
    public final boolean m() {
        RequestCoordinator requestCoordinator = this.f;
        return requestCoordinator == null || requestCoordinator.b(this);
    }

    @GuardedBy("requestLock")
    public final void n() {
        i();
        this.c.c();
        this.o.d(this);
        f.d dVar = this.t;
        if (dVar != null) {
            dVar.a();
            this.t = null;
        }
    }

    public final void o(Object obj) {
        List<syg<R>> list = this.p;
        if (list == null) {
            return;
        }
        for (syg<R> sygVar : list) {
            if (sygVar instanceof h97) {
                ((h97) sygVar).a(obj);
            }
        }
    }

    @GuardedBy("requestLock")
    public final Drawable p() {
        if (this.x == null) {
            Drawable drawableO = this.k.o();
            this.x = drawableO;
            if (drawableO == null && this.k.n() > 0) {
                this.x = t(this.k.n());
            }
        }
        return this.x;
    }

    @Override // com.oplus.aiunit.vision.gxg
    public void pause() {
        synchronized (this.d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @GuardedBy("requestLock")
    public final Drawable q() {
        if (this.z == null) {
            Drawable drawableP = this.k.p();
            this.z = drawableP;
            if (drawableP == null && this.k.q() > 0) {
                this.z = t(this.k.q());
            }
        }
        return this.z;
    }

    @GuardedBy("requestLock")
    public final Drawable r() {
        if (this.y == null) {
            Drawable drawableV = this.k.v();
            this.y = drawableV;
            if (drawableV == null && this.k.w() > 0) {
                this.y = t(this.k.w());
            }
        }
        return this.y;
    }

    @GuardedBy("requestLock")
    public final boolean s() {
        RequestCoordinator requestCoordinator = this.f;
        return requestCoordinator == null || !requestCoordinator.getRoot().a();
    }

    @GuardedBy("requestLock")
    public final Drawable t(@DrawableRes int i) {
        return xk6.a(this.g, i, this.k.C() != null ? this.k.C() : this.g.getTheme());
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.d) {
            obj = this.i;
            cls = this.j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    public final void u(String str) {
        Log.v("GlideRequest", str + " this: " + this.b);
    }

    @GuardedBy("requestLock")
    public final void w() {
        RequestCoordinator requestCoordinator = this.f;
        if (requestCoordinator != null) {
            requestCoordinator.c(this);
        }
    }

    @GuardedBy("requestLock")
    public final void x() {
        RequestCoordinator requestCoordinator = this.f;
        if (requestCoordinator != null) {
            requestCoordinator.i(this);
        }
    }

    public final void z(GlideException glideException, int i) {
        boolean zB;
        this.c.c();
        synchronized (this.d) {
            try {
                glideException.setOrigin(this.D);
                int iH = this.h.h();
                if (iH <= i) {
                    Log.w("Glide", "Load failed for [" + this.i + "] with dimensions [" + this.A + "x" + this.B + "]", glideException);
                    if (iH <= 4) {
                        glideException.logRootCauses("Glide");
                    }
                }
                this.t = null;
                this.w = Status.FAILED;
                w();
                boolean z = true;
                this.C = true;
                try {
                    List<syg<R>> list = this.p;
                    if (list != null) {
                        Iterator<syg<R>> it = list.iterator();
                        zB = false;
                        while (it.hasNext()) {
                            zB |= it.next().b(glideException, this.i, this.o, s());
                        }
                    } else {
                        zB = false;
                    }
                    syg<R> sygVar = this.e;
                    if (sygVar == null || !sygVar.b(glideException, this.i, this.o, s())) {
                        z = false;
                    }
                    if (!(zB | z)) {
                        B();
                    }
                    this.C = false;
                    ff8.f("GlideRequest", this.a);
                } catch (Throwable th) {
                    this.C = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
