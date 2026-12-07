package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes4.dex */
public class w94 {
    public final Context a;
    public final nr7 b;
    public final cw4 c;
    public x94 f;
    public x94 g;
    public boolean h;
    public u94 i;
    public final oz9 j;
    public final vn7 k;

    @VisibleForTesting
    public final wz1 l;
    public final ba0 m;
    public final ExecutorService n;
    public final s94 o;
    public final r94 p;
    public final y94 q;
    public final hvg r;
    public final long e = System.currentTimeMillis();
    public final pfd d = new pfd();

    public class a implements Callable<nkm<Void>> {
        public final /* synthetic */ c8i i;

        public a(c8i c8iVar) {
            this.i = c8iVar;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public nkm<Void> call() throws Exception {
            return w94.this.f(this.i);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ c8i i;

        public b(c8i c8iVar) {
            this.i = c8iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            w94.this.f(this.i);
        }
    }

    public class c implements Callable<Boolean> {
        public c() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            try {
                boolean zD = w94.this.f.d();
                if (!zD) {
                    m2b.f().k("Initialization marker file was not properly removed.");
                }
                return Boolean.valueOf(zD);
            } catch (Exception e) {
                m2b.f().e("Problem encountered deleting Crashlytics initialization marker.", e);
                return Boolean.FALSE;
            }
        }
    }

    public class d implements Callable<Boolean> {
        public d() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            return Boolean.valueOf(w94.this.i.s());
        }
    }

    public w94(nr7 nr7Var, oz9 oz9Var, y94 y94Var, cw4 cw4Var, wz1 wz1Var, ba0 ba0Var, vn7 vn7Var, ExecutorService executorService, r94 r94Var, hvg hvgVar) {
        this.b = nr7Var;
        this.c = cw4Var;
        this.a = nr7Var.k();
        this.j = oz9Var;
        this.q = y94Var;
        this.l = wz1Var;
        this.m = ba0Var;
        this.n = executorService;
        this.k = vn7Var;
        this.o = new s94(executorService);
        this.p = r94Var;
        this.r = hvgVar;
    }

    public static String i() {
        return "19.0.1";
    }

    public static boolean j(String str, boolean z) {
        if (!z) {
            m2b.f().i("Configured not to require a build ID.");
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".     |  | ");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".   \\ |  | /");
        Log.e("FirebaseCrashlytics", ".    \\    /");
        Log.e("FirebaseCrashlytics", ".     \\  /");
        Log.e("FirebaseCrashlytics", ".      \\/");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        Log.e("FirebaseCrashlytics", ".");
        Log.e("FirebaseCrashlytics", ".      /\\");
        Log.e("FirebaseCrashlytics", ".     /  \\");
        Log.e("FirebaseCrashlytics", ".    /    \\");
        Log.e("FirebaseCrashlytics", ".   / |  | \\");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".     |  |");
        Log.e("FirebaseCrashlytics", ".");
        return false;
    }

    public final void d() {
        try {
            this.h = Boolean.TRUE.equals((Boolean) y9o.f(this.o.g(new d())));
        } catch (Exception unused) {
            this.h = false;
        }
    }

    public boolean e() {
        return this.f.c();
    }

    public final nkm<Void> f(c8i c8iVar) {
        m();
        try {
            this.l.a(new vz1() { // from class: com.oplus.aiunit.vision.v94
                @Override // com.oplus.aiunit.vision.vz1
                public final void a(String str) {
                    this.a.k(str);
                }
            });
            this.i.R();
            if (!c8iVar.a().b.a) {
                m2b.f().b("Collection of crash reports disabled in Crashlytics settings.");
                return mmm.e(new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
            }
            if (!this.i.z(c8iVar)) {
                m2b.f().k("Previous sessions could not be finalized.");
            }
            return this.i.V(c8iVar.b());
        } catch (Exception e) {
            m2b.f().e("Crashlytics encountered a problem during asynchronous initialization.", e);
            return mmm.e(e);
        } finally {
            l();
        }
    }

    public nkm<Void> g(c8i c8iVar) {
        return y9o.h(this.n, new a(c8iVar));
    }

    public final void h(c8i c8iVar) throws ExecutionException, InterruptedException, TimeoutException {
        Future<?> futureSubmit = this.n.submit(new b(c8iVar));
        m2b.f().b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            m2b.f().e("Crashlytics was interrupted during initialization.", e);
        } catch (ExecutionException e2) {
            m2b.f().e("Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            m2b.f().e("Crashlytics timed out during initialization.", e3);
        }
    }

    public void k(String str) {
        this.i.Y(System.currentTimeMillis() - this.e, str);
    }

    public void l() {
        this.o.g(new c());
    }

    public void m() {
        this.o.b();
        this.f.a();
        m2b.f().i("Initialization marker file was created.");
    }

    public boolean n(xg0 xg0Var, c8i c8iVar) {
        if (!j(xg0Var.b, CommonUtils.i(this.a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        }
        String string = new a92(this.j).toString();
        try {
            this.g = new x94("crash_marker", this.k);
            this.f = new x94("initialization_marker", this.k);
            r7o r7oVar = new r7o(string, this.k, this.o);
            d1b d1bVar = new d1b(this.k);
            t8c t8cVar = new t8c(1024, new kwg(10));
            this.r.b(r7oVar);
            this.i = new u94(this.a, this.o, this.j, this.c, this.k, this.g, xg0Var, r7oVar, d1bVar, l5i.h(this.a, this.j, this.k, xg0Var, d1bVar, r7oVar, t8cVar, c8iVar, this.d, this.p), this.q, this.m, this.p);
            boolean zE = e();
            d();
            this.i.x(string, Thread.getDefaultUncaughtExceptionHandler(), c8iVar);
            if (!zE || !CommonUtils.d(this.a)) {
                m2b.f().b("Successfully configured exception handler.");
                return true;
            }
            m2b.f().b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            h(c8iVar);
            return false;
        } catch (Exception e) {
            m2b.f().e("Crashlytics was not started due to an exception during initialization", e);
            this.i = null;
            return false;
        }
    }

    public void o(String str, String str2) {
        this.i.S(str, str2);
    }

    public void p(String str) {
        this.i.U(str);
    }
}
