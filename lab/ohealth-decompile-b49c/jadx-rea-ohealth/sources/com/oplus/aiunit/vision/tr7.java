package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public class tr7 {

    @VisibleForTesting
    public final w94 a;

    public class a implements b74<Void, Object> {
        @Override // com.oplus.aiunit.vision.b74
        public Object a(@NonNull nkm<Void> nkmVar) throws Exception {
            if (nkmVar.p()) {
                return null;
            }
            m2b.f().e("Error fetching settings.", nkmVar.k());
            return null;
        }
    }

    public class b implements Callable<Void> {
        public final /* synthetic */ boolean i;
        public final /* synthetic */ w94 j;
        public final /* synthetic */ com.google.firebase.crashlytics.internal.settings.a k;

        public b(boolean z, w94 w94Var, com.google.firebase.crashlytics.internal.settings.a aVar) {
            this.i = z;
            this.j = w94Var;
            this.k = aVar;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            if (!this.i) {
                return null;
            }
            this.j.g(this.k);
            return null;
        }
    }

    public tr7(@NonNull w94 w94Var) {
        this.a = w94Var;
    }

    @NonNull
    public static tr7 a() {
        tr7 tr7Var = (tr7) nr7.l().j(tr7.class);
        if (tr7Var != null) {
            return tr7Var;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    @Nullable
    public static tr7 b(@NonNull nr7 nr7Var, @NonNull ds7 ds7Var, @NonNull gi5<y94> gi5Var, @NonNull gi5<v90> gi5Var2, @NonNull gi5<jt7> gi5Var3) throws Resources.NotFoundException {
        Context contextK = nr7Var.k();
        String packageName = contextK.getPackageName();
        m2b.f().g("Initializing Firebase Crashlytics " + w94.i() + " for " + packageName);
        vn7 vn7Var = new vn7(contextK);
        cw4 cw4Var = new cw4(nr7Var);
        oz9 oz9Var = new oz9(contextK, packageName, ds7Var, cw4Var);
        ba4 ba4Var = new ba4(gi5Var);
        aa0 aa0Var = new aa0(gi5Var2);
        ExecutorService executorServiceC = p27.c("Crashlytics Exception Handler");
        r94 r94Var = new r94(cw4Var, vn7Var);
        FirebaseSessionsDependencies.e(r94Var);
        w94 w94Var = new w94(nr7Var, oz9Var, ba4Var, cw4Var, aa0Var.e(), aa0Var.d(), vn7Var, executorServiceC, r94Var, new hvg(gi5Var3));
        String strC = nr7Var.n().c();
        String strM = CommonUtils.m(contextK);
        List<v32> listJ = CommonUtils.j(contextK);
        m2b.f().b("Mapping file ID is: " + strM);
        for (v32 v32Var : listJ) {
            m2b.f().b(String.format("Build id for %s on %s: %s", v32Var.c(), v32Var.a(), v32Var.b()));
        }
        try {
            xg0 xg0VarA = xg0.a(contextK, oz9Var, strC, strM, listJ, new qp5(contextK));
            m2b.f().i("Installer package name is: " + xg0VarA.d);
            ExecutorService executorServiceC2 = p27.c("com.google.firebase.crashlytics.startup");
            com.google.firebase.crashlytics.internal.settings.a aVarL = com.google.firebase.crashlytics.internal.settings.a.l(contextK, strC, oz9Var, new in9(), xg0VarA.f, xg0VarA.g, vn7Var, cw4Var);
            aVarL.p(executorServiceC2).i(executorServiceC2, new a());
            mmm.c(executorServiceC2, new b(w94Var.n(xg0VarA, aVarL), w94Var, aVarL));
            return new tr7(w94Var);
        } catch (PackageManager.NameNotFoundException e) {
            m2b.f().e("Error retrieving app package info.", e);
            return null;
        }
    }

    public void c(@NonNull String str) {
        this.a.k(str);
    }

    public void d(@NonNull String str, @NonNull String str2) {
        this.a.o(str, str2);
    }

    public void e(@NonNull String str) {
        this.a.p(str);
    }
}
