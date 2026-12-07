package com.google.firebase.iid;

import android.os.Looper;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.libraries.wear.companion.odsa.push.esfcm.zza;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.a;
import com.google.firebase.iid.b;
import com.oplus.aiunit.vision.b74;
import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.e5o;
import com.oplus.aiunit.vision.gs7;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.ks7;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.ms7;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.ntl;
import com.oplus.aiunit.vision.opc;
import com.oplus.aiunit.vision.qgd;
import com.oplus.aiunit.vision.r6c;
import com.oplus.aiunit.vision.vca;
import com.oplus.aiunit.vision.vr7;
import com.oplus.aiunit.vision.w2f;
import com.oplus.aiunit.vision.wca;
import com.oplus.aiunit.vision.yg8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

@Deprecated
/* loaded from: classes4.dex */
public class FirebaseInstanceId {
    public static b j;

    @VisibleForTesting
    public static ScheduledExecutorService l;

    @VisibleForTesting
    public final Executor a;
    public final nr7 b;
    public final r6c c;
    public final yg8 d;
    public final a e;
    public final ds7 f;
    public boolean g;
    public final List<ms7.a> h;
    public static final long i = TimeUnit.HOURS.toSeconds(8);
    public static final Pattern k = Pattern.compile("\\AA[\\w-]{38}\\z");

    public FirebaseInstanceId(nr7 nr7Var, r6c r6cVar, Executor executor, Executor executor2, w2f<e5o> w2fVar, w2f<HeartBeatInfo> w2fVar2, ds7 ds7Var) {
        this.g = false;
        this.h = new ArrayList();
        if (r6c.c(nr7Var) == null) {
            throw new IllegalStateException("FirebaseInstanceId failed to initialize, FirebaseApp is missing project ID");
        }
        synchronized (FirebaseInstanceId.class) {
            try {
                if (j == null) {
                    j = new b(nr7Var.k());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.b = nr7Var;
        this.c = r6cVar;
        this.d = new yg8(nr7Var, r6cVar, w2fVar, w2fVar2, ds7Var);
        this.a = executor2;
        this.e = new a(executor);
        this.f = ds7Var;
    }

    public static String C(String str) {
        return (str.isEmpty() || str.equalsIgnoreCase("fcm") || str.equalsIgnoreCase("gcm")) ? "*" : str;
    }

    public static <T> T c(@NonNull nkm<T> nkmVar) throws InterruptedException {
        ise.m(nkmVar, "Task must not be null");
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        nkmVar.c(gs7.i, new lfd(countDownLatch) { // from class: com.oplus.aiunit.vision.hs7
            public final CountDownLatch a;

            {
                this.a = countDownLatch;
            }

            @Override // com.oplus.aiunit.vision.lfd
            public void onComplete(nkm nkmVar2) {
                this.a.countDown();
            }
        });
        countDownLatch.await(30000L, TimeUnit.MILLISECONDS);
        return (T) n(nkmVar);
    }

    public static void e(@NonNull nr7 nr7Var) {
        ise.g(nr7Var.n().e(), "Please set your project ID. A valid Firebase project ID is required to communicate with Firebase server APIs: It identifies your project with Google.");
        ise.g(nr7Var.n().c(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.");
        ise.g(nr7Var.n().b(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.");
        ise.b(w(nr7Var.n().c()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ise.b(v(nr7Var.n().b()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    @NonNull
    @Keep
    public static FirebaseInstanceId getInstance(@NonNull nr7 nr7Var) {
        e(nr7Var);
        FirebaseInstanceId firebaseInstanceId = (FirebaseInstanceId) nr7Var.j(FirebaseInstanceId.class);
        ise.m(firebaseInstanceId, "Firebase Instance ID component is not present");
        return firebaseInstanceId;
    }

    @NonNull
    public static FirebaseInstanceId k() {
        return getInstance(nr7.l());
    }

    public static <T> T n(@NonNull nkm<T> nkmVar) {
        if (nkmVar.p()) {
            return nkmVar.l();
        }
        if (nkmVar.n()) {
            throw new CancellationException("Task is already canceled");
        }
        if (nkmVar.o()) {
            throw new IllegalStateException(nkmVar.k());
        }
        throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
    }

    public static boolean t() {
        return Log.isLoggable("FirebaseInstanceId", 3);
    }

    public static boolean v(String str) {
        return k.matcher(str).matches();
    }

    public static boolean w(String str) {
        return str.contains(":");
    }

    public final /* synthetic */ nkm A(final String str, final String str2, final String str3, final b.a aVar) {
        return this.d.e(str, str2, str3).r(this.a, new ntl(this, str2, str3, str) { // from class: com.oplus.aiunit.vision.js7
            public final FirebaseInstanceId a;
            public final String b;
            public final String c;
            public final String d;

            {
                this.a = this;
                this.b = str2;
                this.c = str3;
                this.d = str;
            }

            @Override // com.oplus.aiunit.vision.ntl
            public nkm a(Object obj) {
                return this.a.y(this.b, this.c, this.d, (String) obj);
            }
        }).g(ks7.i, new qgd(this, aVar) { // from class: com.oplus.aiunit.vision.ls7
            public final FirebaseInstanceId a;
            public final b.a b;

            {
                this.a = this;
                this.b = aVar;
            }

            @Override // com.oplus.aiunit.vision.qgd
            public void onSuccess(Object obj) {
                this.a.z(this.b, (vca) obj);
            }
        });
    }

    public final /* synthetic */ nkm B(final String str, final String str2, nkm nkmVar) throws Exception {
        final String strJ = j();
        final b.a aVarS = s(str, str2);
        return !H(aVarS) ? mmm.f(new wca(strJ, aVarS.a)) : this.e.a(str, str2, new a.InterfaceC0250a(this, strJ, str, str2, aVarS) { // from class: com.oplus.aiunit.vision.is7
            public final FirebaseInstanceId a;
            public final String b;
            public final String c;
            public final String d;
            public final b.a e;

            {
                this.a = this;
                this.b = strJ;
                this.c = str;
                this.d = str2;
                this.e = aVarS;
            }

            @Override // com.google.firebase.iid.a.InterfaceC0250a
            public nkm start() {
                return this.a.A(this.b, this.c, this.d, this.e);
            }
        });
    }

    public synchronized void D() {
        j.d();
    }

    public synchronized void E(boolean z) {
        this.g = z;
    }

    public synchronized void F() {
        if (this.g) {
            return;
        }
        G(0L);
    }

    public synchronized void G(long j2) {
        h(new c(this, Math.min(Math.max(30L, j2 + j2), i)), j2);
        this.g = true;
    }

    public boolean H(@Nullable b.a aVar) {
        return aVar == null || aVar.c(this.c.a());
    }

    public void a(ms7.a aVar) {
        this.h.add(aVar);
    }

    public final <T> T b(nkm<T> nkmVar) throws IOException {
        try {
            return (T) mmm.b(nkmVar, 30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | TimeoutException unused) {
            throw new IOException(zza.zzb.zzb);
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause instanceof IOException) {
                if ("INSTANCE_ID_RESET".equals(cause.getMessage())) {
                    this.D();
                }
                throw ((IOException) cause);
            }
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new IOException(e);
        }
    }

    public String d() throws IOException {
        return q(r6c.c(this.b), "*");
    }

    @WorkerThread
    @Deprecated
    public void f() throws IOException {
        e(this.b);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        b(this.f.delete());
        D();
    }

    @WorkerThread
    @Deprecated
    public void g(@NonNull String str, @NonNull String str2) throws IOException {
        e(this.b);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new IOException("MAIN_THREAD");
        }
        String strC = C(str2);
        b(this.d.b(j(), str, strC));
        j.e(o(), str, strC);
    }

    public void h(Runnable runnable, long j2) {
        synchronized (FirebaseInstanceId.class) {
            try {
                if (l == null) {
                    l = new ScheduledThreadPoolExecutor(1, new opc("FirebaseInstanceId"));
                }
                l.schedule(runnable, j2, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public nr7 i() {
        return this.b;
    }

    public String j() {
        try {
            j.j(this.b.o());
            return (String) c(this.f.getId());
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }
    }

    @NonNull
    @Deprecated
    public nkm<vca> l() {
        e(this.b);
        return m(r6c.c(this.b), "*");
    }

    public final nkm<vca> m(final String str, String str2) {
        final String strC = C(str2);
        return mmm.f(null).j(this.a, new b74(this, str, strC) { // from class: com.oplus.aiunit.vision.fs7
            public final FirebaseInstanceId a;
            public final String b;
            public final String c;

            {
                this.a = this;
                this.b = str;
                this.c = strC;
            }

            @Override // com.oplus.aiunit.vision.b74
            public Object a(nkm nkmVar) {
                return this.a.B(this.b, this.c, nkmVar);
            }
        });
    }

    public final String o() {
        return "[DEFAULT]".equals(this.b.m()) ? "" : this.b.o();
    }

    @Nullable
    @Deprecated
    public String p() {
        e(this.b);
        b.a aVarR = r();
        if (H(aVarR)) {
            F();
        }
        return b.a.b(aVarR);
    }

    @Nullable
    @WorkerThread
    @Deprecated
    public String q(@NonNull String str, @NonNull String str2) throws IOException {
        e(this.b);
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return ((vca) b(m(str, str2))).a();
        }
        throw new IOException("MAIN_THREAD");
    }

    @Nullable
    public b.a r() {
        return s(r6c.c(this.b), "*");
    }

    @Nullable
    @VisibleForTesting
    public b.a s(String str, String str2) {
        return j.g(o(), str, str2);
    }

    @VisibleForTesting
    public boolean u() {
        return this.c.g();
    }

    public final /* synthetic */ nkm y(String str, String str2, String str3, String str4) throws Exception {
        j.i(o(), str, str2, str4, this.c.a());
        return mmm.f(new wca(str3, str4));
    }

    public final /* synthetic */ void z(b.a aVar, vca vcaVar) {
        String strA = vcaVar.a();
        if (aVar == null || !strA.equals(aVar.a)) {
            Iterator<ms7.a> it = this.h.iterator();
            while (it.hasNext()) {
                it.next().a(strA);
            }
        }
    }

    public FirebaseInstanceId(nr7 nr7Var, w2f<e5o> w2fVar, w2f<HeartBeatInfo> w2fVar2, ds7 ds7Var) {
        this(nr7Var, new r6c(nr7Var.k()), vr7.b(), vr7.b(), w2fVar, w2fVar2, ds7Var);
    }
}
