package com.google.firebase.installations;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.google.firebase.installations.remote.c;
import com.oplus.aiunit.vision.ds7;
import com.oplus.aiunit.vision.ed8;
import com.oplus.aiunit.vision.gd8;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.mmm;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.nr7;
import com.oplus.aiunit.vision.pz9;
import com.oplus.aiunit.vision.qsa;
import com.oplus.aiunit.vision.s19;
import com.oplus.aiunit.vision.sc4;
import com.oplus.aiunit.vision.sca;
import com.oplus.aiunit.vision.w2f;
import com.oplus.aiunit.vision.w5l;
import com.oplus.aiunit.vision.xk7;
import com.oplus.aiunit.vision.ykf;
import com.oplus.aiunit.vision.z9o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public class a implements ds7 {
    public static final Object m = new Object();
    public static final ThreadFactory n = new ThreadFactoryC0251a();
    public final nr7 a;
    public final c b;
    public final PersistedInstallation c;
    public final z9o d;
    public final qsa<pz9> e;
    public final ykf f;
    public final Object g;
    public final ExecutorService h;
    public final Executor i;

    @GuardedBy("this")
    public String j;

    @GuardedBy("FirebaseInstallations.this")
    public Set<xk7> k;

    @GuardedBy("lock")
    public final List<w5l> l;

    /* renamed from: com.google.firebase.installations.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0251a implements ThreadFactory {
        public final AtomicInteger i = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        @SuppressLint({"ThreadPoolCreation"})
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.i.getAndIncrement())));
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[TokenResult.ResponseCode.values().length];
            b = iArr;
            try {
                iArr[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[InstallationResponse.ResponseCode.values().length];
            a = iArr2;
            try {
                iArr2[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    public a(final nr7 nr7Var, @NonNull w2f<s19> w2fVar, @NonNull ExecutorService executorService, @NonNull Executor executor) {
        this(executorService, executor, nr7Var, new c(nr7Var.k(), w2fVar), new PersistedInstallation(nr7Var), z9o.c(), new qsa(new w2f() { // from class: com.oplus.aiunit.vision.yr7
            @Override // com.oplus.aiunit.vision.w2f
            public final Object get() {
                return com.google.firebase.installations.a.f(nr7Var);
            }
        }), new ykf());
    }

    public static /* synthetic */ pz9 f(nr7 nr7Var) {
        return new pz9(nr7Var);
    }

    @NonNull
    public static a r() {
        return s(nr7.l());
    }

    @NonNull
    public static a s(@NonNull nr7 nr7Var) {
        ise.b(nr7Var != null, "Null is not a valid value of FirebaseApp.");
        return (a) nr7Var.j(ds7.class);
    }

    public final void A(Exception exc) {
        synchronized (this.g) {
            try {
                Iterator<w5l> it = this.l.iterator();
                while (it.hasNext()) {
                    if (it.next().a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void B(com.google.firebase.installations.local.b bVar) {
        synchronized (this.g) {
            try {
                Iterator<w5l> it = this.l.iterator();
                while (it.hasNext()) {
                    if (it.next().b(bVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void C(String str) {
        this.j = str;
    }

    public final synchronized void D(com.google.firebase.installations.local.b bVar, com.google.firebase.installations.local.b bVar2) {
        if (this.k.size() != 0 && !TextUtils.equals(bVar.d(), bVar2.d())) {
            Iterator<xk7> it = this.k.iterator();
            while (it.hasNext()) {
                it.next().a(bVar2.d());
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ds7
    @NonNull
    public nkm<sca> a(final boolean z) {
        x();
        nkm<sca> nkmVarG = g();
        this.h.execute(new Runnable() { // from class: com.oplus.aiunit.vision.bs7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.l(z);
            }
        });
        return nkmVarG;
    }

    @Override // com.oplus.aiunit.vision.ds7
    @NonNull
    public nkm<Void> delete() {
        return mmm.c(this.h, new Callable() { // from class: com.oplus.aiunit.vision.as7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.i.j();
            }
        });
    }

    public final nkm<sca> g() {
        nlm nlmVar = new nlm();
        i(new ed8(this.d, nlmVar));
        return nlmVar.a();
    }

    @Override // com.oplus.aiunit.vision.ds7
    @NonNull
    public nkm<String> getId() {
        x();
        String strP = p();
        if (strP != null) {
            return mmm.f(strP);
        }
        nkm<String> nkmVarH = h();
        this.h.execute(new Runnable() { // from class: com.oplus.aiunit.vision.zr7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.l(false);
            }
        });
        return nkmVarH;
    }

    public final nkm<String> h() {
        nlm nlmVar = new nlm();
        i(new gd8(nlmVar));
        return nlmVar.a();
    }

    public final void i(w5l w5lVar) {
        synchronized (this.g) {
            this.l.add(w5lVar);
        }
    }

    public final Void j() throws FirebaseInstallationsException {
        C(null);
        com.google.firebase.installations.local.b bVarT = t();
        if (bVarT.k()) {
            this.b.e(n(), bVarT.d(), v(), bVarT.f());
        }
        w(bVarT.r());
        return null;
    }

    public final void k(boolean z) {
        com.google.firebase.installations.local.b bVarZ;
        com.google.firebase.installations.local.b bVarT = t();
        try {
            if (bVarT.i() || bVarT.l()) {
                bVarZ = z(bVarT);
            } else {
                if (!z && !this.d.f(bVarT)) {
                    return;
                }
                bVarZ = m(bVarT);
            }
            w(bVarZ);
            D(bVarT, bVarZ);
            if (bVarZ.k()) {
                C(bVarZ.d());
            }
            if (bVarZ.i()) {
                A(new FirebaseInstallationsException(FirebaseInstallationsException.Status.BAD_CONFIG));
            } else if (bVarZ.j()) {
                A(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                B(bVarZ);
            }
        } catch (FirebaseInstallationsException e) {
            A(e);
        }
    }

    public final void l(final boolean z) {
        com.google.firebase.installations.local.b bVarU = u();
        if (z) {
            bVarU = bVarU.p();
        }
        B(bVarU);
        this.i.execute(new Runnable() { // from class: com.oplus.aiunit.vision.cs7
            @Override // java.lang.Runnable
            public final void run() {
                this.i.k(z);
            }
        });
    }

    public final com.google.firebase.installations.local.b m(@NonNull com.google.firebase.installations.local.b bVar) throws FirebaseInstallationsException {
        TokenResult tokenResultF = this.b.f(n(), bVar.d(), v(), bVar.f());
        int i = b.b[tokenResultF.b().ordinal()];
        if (i == 1) {
            return bVar.o(tokenResultF.c(), tokenResultF.d(), this.d.b());
        }
        if (i == 2) {
            return bVar.q("BAD CONFIG");
        }
        if (i != 3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        C(null);
        return bVar.r();
    }

    @Nullable
    public String n() {
        return this.a.n().b();
    }

    @VisibleForTesting
    public String o() {
        return this.a.n().c();
    }

    public final synchronized String p() {
        return this.j;
    }

    public final pz9 q() {
        return this.e.get();
    }

    /* JADX WARN: Finally extract failed */
    public final com.google.firebase.installations.local.b t() {
        com.google.firebase.installations.local.b bVarD;
        synchronized (m) {
            try {
                sc4 sc4VarA = sc4.a(this.a.k(), "generatefid.lock");
                try {
                    bVarD = this.c.d();
                    if (sc4VarA != null) {
                        sc4VarA.b();
                    }
                } catch (Throwable th) {
                    if (sc4VarA != null) {
                        sc4VarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVarD;
    }

    /* JADX WARN: Finally extract failed */
    public final com.google.firebase.installations.local.b u() {
        com.google.firebase.installations.local.b bVarD;
        synchronized (m) {
            try {
                sc4 sc4VarA = sc4.a(this.a.k(), "generatefid.lock");
                try {
                    bVarD = this.c.d();
                    if (bVarD.j()) {
                        bVarD = this.c.b(bVarD.t(y(bVarD)));
                    }
                    if (sc4VarA != null) {
                        sc4VarA.b();
                    }
                } catch (Throwable th) {
                    if (sc4VarA != null) {
                        sc4VarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVarD;
    }

    @Nullable
    public String v() {
        return this.a.n().e();
    }

    /* JADX WARN: Finally extract failed */
    public final void w(com.google.firebase.installations.local.b bVar) {
        synchronized (m) {
            try {
                sc4 sc4VarA = sc4.a(this.a.k(), "generatefid.lock");
                try {
                    this.c.b(bVar);
                    if (sc4VarA != null) {
                        sc4VarA.b();
                    }
                } catch (Throwable th) {
                    if (sc4VarA != null) {
                        sc4VarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void x() {
        ise.g(o(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ise.g(v(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ise.g(n(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ise.b(z9o.h(o()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        ise.b(z9o.g(n()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    public final String y(com.google.firebase.installations.local.b bVar) {
        if ((!this.a.m().equals("CHIME_ANDROID_SDK") && !this.a.u()) || !bVar.m()) {
            return this.f.a();
        }
        String strF = q().f();
        return TextUtils.isEmpty(strF) ? this.f.a() : strF;
    }

    public final com.google.firebase.installations.local.b z(com.google.firebase.installations.local.b bVar) throws FirebaseInstallationsException {
        InstallationResponse installationResponseD = this.b.d(n(), bVar.d(), v(), o(), (bVar.d() == null || bVar.d().length() != 11) ? null : q().i());
        int i = b.a[installationResponseD.e().ordinal()];
        if (i == 1) {
            return bVar.s(installationResponseD.c(), installationResponseD.d(), this.d.b(), installationResponseD.b().c(), installationResponseD.b().d());
        }
        if (i == 2) {
            return bVar.q("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    @SuppressLint({"ThreadPoolCreation"})
    public a(ExecutorService executorService, Executor executor, nr7 nr7Var, c cVar, PersistedInstallation persistedInstallation, z9o z9oVar, qsa<pz9> qsaVar, ykf ykfVar) {
        this.g = new Object();
        this.k = new HashSet();
        this.l = new ArrayList();
        this.a = nr7Var;
        this.b = cVar;
        this.c = persistedInstallation;
        this.d = z9oVar;
        this.e = qsaVar;
        this.f = ykfVar;
        this.h = executorService;
        this.i = executor;
    }
}
