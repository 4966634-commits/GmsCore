package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.e;
import com.google.firebase.messaging.f;
import com.oplus.aiunit.vision.a07;
import com.oplus.aiunit.vision.a4f;
import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.e5o;
import com.oplus.aiunit.vision.fun;
import com.oplus.aiunit.vision.h07;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.jtl;
import com.oplus.aiunit.vision.kw4;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.ms7;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.ntl;
import com.oplus.aiunit.vision.opc;
import com.oplus.aiunit.vision.pgm;
import com.oplus.aiunit.vision.q6c;
import com.oplus.aiunit.vision.qgd;
import com.oplus.aiunit.vision.v90;
import com.oplus.aiunit.vision.vjn;
import com.oplus.aiunit.vision.w2f;
import com.oplus.aiunit.vision.xg8;
import com.oplus.aiunit.vision.xi7;
import com.oplus.aiunit.vision.y3f;
import com.oplus.aiunit.vision.yi7;
import com.oplus.aiunit.vision.zi7;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class FirebaseMessaging {

    @GuardedBy("FirebaseMessaging.class")
    public static f n;

    @GuardedBy("FirebaseMessaging.class")
    @VisibleForTesting
    public static ScheduledExecutorService p;
    public final nr7 a;

    @Nullable
    public final ms7 b;
    public final Context c;
    public final xg8 d;
    public final e e;
    public final a f;
    public final Executor g;
    public final Executor h;
    public final nkm<vjn> i;
    public final q6c j;

    @GuardedBy("this")
    public boolean k;
    public final Application.ActivityLifecycleCallbacks l;
    public static final long m = TimeUnit.HOURS.toSeconds(8);

    @VisibleForTesting
    public static w2f<fun> o = new w2f() { // from class: com.oplus.aiunit.vision.ps7
        @Override // com.oplus.aiunit.vision.w2f
        public final Object get() {
            return FirebaseMessaging.g();
        }
    };

    public class a {
        public final jtl a;

        @GuardedBy("this")
        public boolean b;

        @Nullable
        @GuardedBy("this")
        public h07<kw4> c;

        @Nullable
        @GuardedBy("this")
        public Boolean d;

        public a(jtl jtlVar) {
            this.a = jtlVar;
        }

        public static /* synthetic */ void a(a aVar, a07 a07Var) {
            if (aVar.c()) {
                FirebaseMessaging.this.I();
            }
        }

        public synchronized void b() {
            try {
                if (this.b) {
                    return;
                }
                Boolean boolD = d();
                this.d = boolD;
                if (boolD == null) {
                    h07<kw4> h07Var = new h07() { // from class: com.oplus.aiunit.vision.ct7
                        @Override // com.oplus.aiunit.vision.h07
                        public final void a(a07 a07Var) {
                            FirebaseMessaging.a.a(this.a, a07Var);
                        }
                    };
                    this.c = h07Var;
                    this.a.a(kw4.class, h07Var);
                }
                this.b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized boolean c() {
            Boolean bool;
            try {
                b();
                bool = this.d;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.a.t();
        }

        @Nullable
        public final Boolean d() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextK = FirebaseMessaging.this.a.k();
            SharedPreferences sharedPreferences = contextK.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextK.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextK.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        public synchronized void e(boolean z) {
            try {
                b();
                h07<kw4> h07Var = this.c;
                if (h07Var != null) {
                    this.a.b(kw4.class, h07Var);
                    this.c = null;
                }
                SharedPreferences.Editor editorEdit = FirebaseMessaging.this.a.k().getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", z);
                editorEdit.apply();
                if (z) {
                    FirebaseMessaging.this.I();
                }
                this.d = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public FirebaseMessaging(nr7 nr7Var, @Nullable ms7 ms7Var, w2f<e5o> w2fVar, w2f<HeartBeatInfo> w2fVar2, ds7 ds7Var, w2f<fun> w2fVar3, jtl jtlVar) {
        this(nr7Var, ms7Var, w2fVar, w2fVar2, ds7Var, w2fVar3, jtlVar, new q6c(nr7Var.k()));
    }

    public static /* synthetic */ nkm a(FirebaseMessaging firebaseMessaging, String str, f.a aVar, String str2) {
        u(firebaseMessaging.c).g(firebaseMessaging.v(), str, str2, firebaseMessaging.j.a());
        if (aVar == null || !str2.equals(aVar.a)) {
            firebaseMessaging.B(str2);
        }
        return mmm.f(str2);
    }

    public static /* synthetic */ void b(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.C()) {
            firebaseMessaging.I();
        }
    }

    public static /* synthetic */ void d(FirebaseMessaging firebaseMessaging, nlm nlmVar) {
        firebaseMessaging.getClass();
        try {
            nlmVar.c(firebaseMessaging.p());
        } catch (Exception e) {
            nlmVar.b(e);
        }
    }

    public static /* synthetic */ void e(FirebaseMessaging firebaseMessaging, nlm nlmVar) {
        firebaseMessaging.getClass();
        try {
            firebaseMessaging.b.b(q6c.c(firebaseMessaging.a), "FCM");
            nlmVar.c(null);
        } catch (Exception e) {
            nlmVar.b(e);
        }
    }

    public static /* synthetic */ fun g() {
        return null;
    }

    @NonNull
    @Keep
    public static synchronized FirebaseMessaging getInstance(@NonNull nr7 nr7Var) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) nr7Var.j(FirebaseMessaging.class);
        ise.m(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public static /* synthetic */ void i(FirebaseMessaging firebaseMessaging, CloudMessage cloudMessage) {
        firebaseMessaging.getClass();
        if (cloudMessage != null) {
            b.v(cloudMessage.getIntent());
            firebaseMessaging.z();
        }
    }

    public static /* synthetic */ void k(FirebaseMessaging firebaseMessaging, vjn vjnVar) {
        if (firebaseMessaging.C()) {
            vjnVar.p();
        }
    }

    public static /* synthetic */ void m(FirebaseMessaging firebaseMessaging, nlm nlmVar) {
        firebaseMessaging.getClass();
        try {
            mmm.a(firebaseMessaging.d.c());
            u(firebaseMessaging.c).d(firebaseMessaging.v(), q6c.c(firebaseMessaging.a));
            nlmVar.c(null);
        } catch (Exception e) {
            nlmVar.b(e);
        }
    }

    @NonNull
    public static synchronized FirebaseMessaging t() {
        return getInstance(nr7.l());
    }

    @NonNull
    public static synchronized f u(Context context) {
        try {
            if (n == null) {
                n = new f(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return n;
    }

    @Nullable
    public static fun y() {
        return o.get();
    }

    public final void A() {
        y3f.c(this.c);
        a4f.f(this.c, this.d, G());
        if (G()) {
            z();
        }
    }

    public final void B(String str) {
        if ("[DEFAULT]".equals(this.a.m())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.a.m());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra(zzfjs.zzad, str);
            new xi7(this.c).g(intent);
        }
    }

    public boolean C() {
        return this.f.c();
    }

    @VisibleForTesting
    public boolean D() {
        return this.j.g();
    }

    public void E(boolean z) {
        this.f.e(z);
    }

    public synchronized void F(boolean z) {
        this.k = z;
    }

    public final boolean G() {
        y3f.c(this.c);
        if (!y3f.d(this.c)) {
            return false;
        }
        if (this.a.j(v90.class) != null) {
            return true;
        }
        return b.a() && o != null;
    }

    public final synchronized void H() {
        if (!this.k) {
            K(0L);
        }
    }

    public final void I() {
        ms7 ms7Var = this.b;
        if (ms7Var != null) {
            ms7Var.a();
        } else if (L(x())) {
            H();
        }
    }

    @NonNull
    @SuppressLint({"TaskMainThread"})
    public nkm<Void> J(@NonNull final String str) {
        return this.i.q(new ntl() { // from class: com.oplus.aiunit.vision.xs7
            @Override // com.oplus.aiunit.vision.ntl
            public final nkm a(Object obj) {
                return ((vjn) obj).q(str);
            }
        });
    }

    public synchronized void K(long j) {
        r(new pgm(this, Math.min(Math.max(30L, 2 * j), m)), j);
        this.k = true;
    }

    @VisibleForTesting
    public boolean L(@Nullable f.a aVar) {
        return aVar == null || aVar.b(this.j.a());
    }

    @NonNull
    @SuppressLint({"TaskMainThread"})
    public nkm<Void> M(@NonNull final String str) {
        return this.i.q(new ntl() { // from class: com.oplus.aiunit.vision.at7
            @Override // com.oplus.aiunit.vision.ntl
            public final nkm a(Object obj) {
                return ((vjn) obj).t(str);
            }
        });
    }

    public String p() throws IOException {
        ms7 ms7Var = this.b;
        if (ms7Var != null) {
            try {
                return (String) mmm.a(ms7Var.d());
            } catch (InterruptedException | ExecutionException e) {
                throw new IOException(e);
            }
        }
        final f.a aVarX = x();
        if (!L(aVarX)) {
            return aVarX.a;
        }
        final String strC = q6c.c(this.a);
        try {
            return (String) mmm.a(this.e.b(strC, new e.a() { // from class: com.oplus.aiunit.vision.bt7
                @Override // com.google.firebase.messaging.e.a
                public final nkm start() {
                    FirebaseMessaging firebaseMessaging = this.a;
                    return firebaseMessaging.d.g().r(firebaseMessaging.h, new ntl() { // from class: com.oplus.aiunit.vision.ss7
                        @Override // com.oplus.aiunit.vision.ntl
                        public final nkm a(Object obj) {
                            return FirebaseMessaging.a(firebaseMessaging, str, aVar, (String) obj);
                        }
                    });
                }
            }));
        } catch (InterruptedException | ExecutionException e2) {
            throw new IOException(e2);
        }
    }

    @NonNull
    public nkm<Void> q() {
        if (this.b != null) {
            final nlm nlmVar = new nlm();
            this.g.execute(new Runnable() { // from class: com.oplus.aiunit.vision.qs7
                @Override // java.lang.Runnable
                public final void run() {
                    FirebaseMessaging.e(this.i, nlmVar);
                }
            });
            return nlmVar.a();
        }
        if (x() == null) {
            return mmm.f(null);
        }
        final nlm nlmVar2 = new nlm();
        yi7.e().execute(new Runnable() { // from class: com.oplus.aiunit.vision.rs7
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.m(this.i, nlmVar2);
            }
        });
        return nlmVar2.a();
    }

    @SuppressLint({"ThreadPoolCreation"})
    public void r(Runnable runnable, long j) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (p == null) {
                    p = new ScheduledThreadPoolExecutor(1, new opc("TAG"));
                }
                p.schedule(runnable, j, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Context s() {
        return this.c;
    }

    public final String v() {
        return "[DEFAULT]".equals(this.a.m()) ? "" : this.a.o();
    }

    @NonNull
    public nkm<String> w() {
        ms7 ms7Var = this.b;
        if (ms7Var != null) {
            return ms7Var.d();
        }
        final nlm nlmVar = new nlm();
        this.g.execute(new Runnable() { // from class: com.oplus.aiunit.vision.ys7
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.d(this.i, nlmVar);
            }
        });
        return nlmVar.a();
    }

    @Nullable
    @VisibleForTesting
    public f.a x() {
        return u(this.c).e(v(), q6c.c(this.a));
    }

    public final void z() {
        this.d.f().g(this.g, new qgd() { // from class: com.oplus.aiunit.vision.zs7
            @Override // com.oplus.aiunit.vision.qgd
            public final void onSuccess(Object obj) {
                FirebaseMessaging.i(this.a, (CloudMessage) obj);
            }
        });
    }

    public FirebaseMessaging(nr7 nr7Var, @Nullable ms7 ms7Var, w2f<e5o> w2fVar, w2f<HeartBeatInfo> w2fVar2, ds7 ds7Var, w2f<fun> w2fVar3, jtl jtlVar, q6c q6cVar) {
        this(nr7Var, ms7Var, w2fVar3, jtlVar, q6cVar, new xg8(nr7Var, q6cVar, w2fVar, w2fVar2, ds7Var), yi7.f(), yi7.c(), yi7.b());
    }

    public FirebaseMessaging(nr7 nr7Var, @Nullable ms7 ms7Var, w2f<fun> w2fVar, jtl jtlVar, q6c q6cVar, xg8 xg8Var, Executor executor, Executor executor2, Executor executor3) {
        this.k = false;
        o = w2fVar;
        this.a = nr7Var;
        this.b = ms7Var;
        this.f = new a(jtlVar);
        Context contextK = nr7Var.k();
        this.c = contextK;
        zi7 zi7Var = new zi7();
        this.l = zi7Var;
        this.j = q6cVar;
        this.d = xg8Var;
        this.e = new e(executor);
        this.g = executor2;
        this.h = executor3;
        Context contextK2 = nr7Var.k();
        if (contextK2 instanceof Application) {
            ((Application) contextK2).registerActivityLifecycleCallbacks(zi7Var);
        } else {
            Log.w("FirebaseMessaging", "Context " + contextK2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (ms7Var != null) {
            ms7Var.c(new ms7.a() { // from class: com.oplus.aiunit.vision.ts7
                @Override // com.oplus.aiunit.vision.ms7.a
                public final void a(String str) {
                    this.a.B(str);
                }
            });
        }
        executor2.execute(new Runnable() { // from class: com.oplus.aiunit.vision.us7
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.b(this.i);
            }
        });
        nkm<vjn> nkmVarF = vjn.f(this, q6cVar, xg8Var, contextK, yi7.g());
        this.i = nkmVarF;
        nkmVarF.g(executor2, new qgd() { // from class: com.oplus.aiunit.vision.vs7
            @Override // com.oplus.aiunit.vision.qgd
            public final void onSuccess(Object obj) {
                FirebaseMessaging.k(this.a, (vjn) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.oplus.aiunit.vision.ws7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.A();
            }
        });
    }
}
