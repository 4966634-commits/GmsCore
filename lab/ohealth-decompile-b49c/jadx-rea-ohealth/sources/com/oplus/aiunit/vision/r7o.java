package com.oplus.aiunit.vision;

import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.oplus.aiunit.vision.r7o;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public class r7o {
    public final p6c a;
    public final s94 b;
    public String c;
    public final a d = new a(false);
    public final a e = new a(true);
    public final b5h f = new b5h(128);
    public final AtomicMarkableReference<String> g = new AtomicMarkableReference<>(null, false);

    public class a {
        public final AtomicMarkableReference<pla> a;
        public final AtomicReference<Callable<Void>> b = new AtomicReference<>(null);
        public final boolean c;

        public a(boolean z) {
            this.c = z;
            this.a = new AtomicMarkableReference<>(new pla(64, z ? 8192 : 1024), false);
        }

        public static /* synthetic */ Void a(a aVar) {
            aVar.b.set(null);
            aVar.d();
            return null;
        }

        public Map<String, String> b() {
            return this.a.getReference().a();
        }

        public final void c() {
            Callable callable = new Callable() { // from class: com.oplus.aiunit.vision.q7o
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return r7o.a.a(this.i);
                }
            };
            if (qxe.a(this.b, null, callable)) {
                r7o.this.b.g(callable);
            }
        }

        public final void d() {
            Map<String, String> mapA;
            synchronized (this) {
                try {
                    if (this.a.isMarked()) {
                        mapA = this.a.getReference().a();
                        AtomicMarkableReference<pla> atomicMarkableReference = this.a;
                        atomicMarkableReference.set(atomicMarkableReference.getReference(), false);
                    } else {
                        mapA = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (mapA != null) {
                r7o.this.a.q(r7o.this.c, mapA, this.c);
            }
        }

        public boolean e(String str, String str2) {
            synchronized (this) {
                try {
                    if (!this.a.getReference().d(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference<pla> atomicMarkableReference = this.a;
                    atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                    c();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public r7o(String str, vn7 vn7Var, s94 s94Var) {
        this.c = str;
        this.a = new p6c(vn7Var);
        this.b = s94Var;
    }

    public static /* synthetic */ Object a(r7o r7oVar) {
        r7oVar.k();
        return null;
    }

    public static r7o i(String str, vn7 vn7Var, s94 s94Var) {
        p6c p6cVar = new p6c(vn7Var);
        r7o r7oVar = new r7o(str, vn7Var, s94Var);
        r7oVar.d.a.getReference().e(p6cVar.i(str, false));
        r7oVar.e.a.getReference().e(p6cVar.i(str, true));
        r7oVar.g.set(p6cVar.k(str), false);
        r7oVar.f.c(p6cVar.j(str));
        return r7oVar;
    }

    @Nullable
    public static String j(String str, vn7 vn7Var) {
        return new p6c(vn7Var).k(str);
    }

    public Map<String, String> e() {
        return this.d.b();
    }

    public Map<String, String> f() {
        return this.e.b();
    }

    public List<CrashlyticsReport.e.d.AbstractC0244e> g() {
        return this.f.a();
    }

    @Nullable
    public String h() {
        return this.g.getReference();
    }

    public final void k() {
        boolean z;
        String strH;
        synchronized (this.g) {
            try {
                z = false;
                if (this.g.isMarked()) {
                    strH = h();
                    this.g.set(strH, false);
                    z = true;
                } else {
                    strH = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.a.s(this.c, strH);
        }
    }

    public boolean l(String str, String str2) {
        return this.d.e(str, str2);
    }

    public boolean m(String str, String str2) {
        return this.e.e(str, str2);
    }

    public void n(String str) {
        synchronized (this.c) {
            try {
                this.c = str;
                Map<String, String> mapB = this.d.b();
                List<a5h> listB = this.f.b();
                if (h() != null) {
                    this.a.s(str, h());
                }
                if (!mapB.isEmpty()) {
                    this.a.p(str, mapB);
                }
                if (!listB.isEmpty()) {
                    this.a.r(str, listB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(String str) {
        String strC = pla.c(str, 1024);
        synchronized (this.g) {
            try {
                if (CommonUtils.y(strC, this.g.getReference())) {
                    return;
                }
                this.g.set(strC, true);
                this.b.g(new Callable() { // from class: com.oplus.aiunit.vision.p7o
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return r7o.a(this.i);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
