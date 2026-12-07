package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.oplus.aiunit.vision.zhm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public class y3o {
    public final Context a;
    public final pz0 b;
    public final o07 c;
    public final fvp d;
    public final Executor e;
    public final zhm f;
    public final aa3 g;
    public final aa3 h;
    public final f93 i;

    public y3o(Context context, pz0 pz0Var, o07 o07Var, fvp fvpVar, Executor executor, zhm zhmVar, aa3 aa3Var, aa3 aa3Var2, f93 f93Var) {
        this.a = context;
        this.b = pz0Var;
        this.c = o07Var;
        this.d = fvpVar;
        this.e = executor;
        this.f = zhmVar;
        this.g = aa3Var;
        this.h = aa3Var2;
        this.i = f93Var;
    }

    public static /* synthetic */ Object b(y3o y3oVar, Iterable iterable, eun eunVar, long j) {
        y3oVar.c.Z(iterable);
        y3oVar.c.k0(eunVar, y3oVar.g.getTime() + j);
        return null;
    }

    public static /* synthetic */ Object c(y3o y3oVar) {
        y3oVar.i.h();
        return null;
    }

    public static /* synthetic */ Object e(y3o y3oVar, Iterable iterable) {
        y3oVar.c.I(iterable);
        return null;
    }

    public static /* synthetic */ Object f(y3o y3oVar, eun eunVar, int i) {
        y3oVar.d.a(eunVar, i + 1);
        return null;
    }

    public static /* synthetic */ Object g(y3o y3oVar, eun eunVar, long j) {
        y3oVar.c.k0(eunVar, y3oVar.g.getTime() + j);
        return null;
    }

    public static /* synthetic */ Object h(y3o y3oVar, Map map) {
        y3oVar.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            y3oVar.i.C(((Integer) r0.getValue()).intValue(), LogEventDropped.Reason.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final y3o y3oVar, final eun eunVar, final int i, Runnable runnable) {
        y3oVar.getClass();
        try {
            try {
                zhm zhmVar = y3oVar.f;
                final o07 o07Var = y3oVar.c;
                Objects.requireNonNull(o07Var);
                zhmVar.v(new zhm.a() { // from class: com.oplus.aiunit.vision.p3o
                    @Override // com.oplus.aiunit.vision.zhm.a
                    public final Object execute() {
                        return Integer.valueOf(o07Var.cleanUp());
                    }
                });
                if (y3oVar.k()) {
                    y3oVar.l(eunVar, i);
                } else {
                    y3oVar.f.v(new zhm.a() { // from class: com.oplus.aiunit.vision.q3o
                        @Override // com.oplus.aiunit.vision.zhm.a
                        public final Object execute() {
                            return y3o.f(this.a, eunVar, i);
                        }
                    });
                }
                runnable.run();
            } catch (SynchronizationException unused) {
                y3oVar.d.a(eunVar, i + 1);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }

    @VisibleForTesting
    public i07 j(dun dunVar) {
        zhm zhmVar = this.f;
        final f93 f93Var = this.i;
        Objects.requireNonNull(f93Var);
        return dunVar.b(i07.a().i(this.g.getTime()).k(this.h.getTime()).j("GDT_CLIENT_METRICS").h(new kw6(hx6.b("proto"), ((l93) zhmVar.v(new zhm.a() { // from class: com.oplus.aiunit.vision.o3o
            @Override // com.oplus.aiunit.vision.zhm.a
            public final Object execute() {
                return f93Var.B();
            }
        })).f())).d());
    }

    public boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public BackendResponse l(final eun eunVar, int i) {
        BackendResponse backendResponseA;
        dun dunVar = this.b.get(eunVar.b());
        BackendResponse backendResponseE = BackendResponse.e(0L);
        final long j = 0;
        while (((Boolean) this.f.v(new zhm.a() { // from class: com.oplus.aiunit.vision.r3o
            @Override // com.oplus.aiunit.vision.zhm.a
            public final Object execute() {
                return Boolean.valueOf(this.a.c.L(eunVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f.v(new zhm.a() { // from class: com.oplus.aiunit.vision.s3o
                @Override // com.oplus.aiunit.vision.zhm.a
                public final Object execute() {
                    return this.a.c.w(eunVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return backendResponseE;
            }
            if (dunVar == null) {
                x2b.a("Uploader", "Unknown backend for %s, deleting event batch for it...", eunVar);
                backendResponseA = BackendResponse.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((iee) it.next()).b());
                }
                if (eunVar.e()) {
                    arrayList.add(this.j(dunVar));
                }
                backendResponseA = dunVar.a(qz0.a().b(arrayList).c(eunVar.c()).a());
            }
            backendResponseE = backendResponseA;
            if (backendResponseE.c() == BackendResponse.Status.TRANSIENT_ERROR) {
                final y3o y3oVar = this;
                final eun eunVar2 = eunVar;
                this.f.v(new zhm.a() { // from class: com.oplus.aiunit.vision.t3o
                    @Override // com.oplus.aiunit.vision.zhm.a
                    public final Object execute() {
                        return y3o.b(this.a, iterable, eunVar2, j);
                    }
                });
                y3oVar.d.b(eunVar2, i + 1, true);
                return backendResponseE;
            }
            final y3o y3oVar2 = this;
            eun eunVar3 = eunVar;
            y3oVar2.f.v(new zhm.a() { // from class: com.oplus.aiunit.vision.u3o
                @Override // com.oplus.aiunit.vision.zhm.a
                public final Object execute() {
                    return y3o.e(this.a, iterable);
                }
            });
            if (backendResponseE.c() == BackendResponse.Status.OK) {
                long jMax = Math.max(j, backendResponseE.b());
                if (eunVar3.e()) {
                    y3oVar2.f.v(new zhm.a() { // from class: com.oplus.aiunit.vision.v3o
                        @Override // com.oplus.aiunit.vision.zhm.a
                        public final Object execute() {
                            return y3o.c(this.a);
                        }
                    });
                }
                j = jMax;
            } else if (backendResponseE.c() == BackendResponse.Status.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strJ = ((iee) it2.next()).b().j();
                    if (map.containsKey(strJ)) {
                        map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                    } else {
                        map.put(strJ, 1);
                    }
                }
                y3oVar2.f.v(new zhm.a() { // from class: com.oplus.aiunit.vision.w3o
                    @Override // com.oplus.aiunit.vision.zhm.a
                    public final Object execute() {
                        return y3o.h(this.a, map);
                    }
                });
            }
            this = y3oVar2;
            eunVar = eunVar3;
        }
        final y3o y3oVar3 = this;
        final eun eunVar4 = eunVar;
        y3oVar3.f.v(new zhm.a() { // from class: com.oplus.aiunit.vision.x3o
            @Override // com.oplus.aiunit.vision.zhm.a
            public final Object execute() {
                return y3o.g(this.a, eunVar4, j);
            }
        });
        return backendResponseE;
    }

    public void m(final eun eunVar, final int i, final Runnable runnable) {
        this.e.execute(new Runnable() { // from class: com.oplus.aiunit.vision.n3o
            @Override // java.lang.Runnable
            public final void run() {
                y3o.i(this.i, eunVar, i, runnable);
            }
        });
    }
}
