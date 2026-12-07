package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class hac {
    public static final Object b = new Object();

    @Nullable
    public static hac c;

    @Nullable
    public rm3 a;

    @NonNull
    public static hac c() {
        hac hacVar;
        synchronized (b) {
            ise.s(c != null, "MlKitContext has not been initialized");
            hacVar = (hac) ise.l(c);
        }
        return hacVar;
    }

    @NonNull
    public static hac d(@NonNull Context context) {
        hac hacVarE;
        synchronized (b) {
            hacVarE = e(context, ylm.a);
        }
        return hacVarE;
    }

    @NonNull
    public static hac e(@NonNull Context context, @NonNull Executor executor) {
        hac hacVar;
        synchronized (b) {
            ise.s(c == null, "MlKitContext is already initialized");
            hac hacVar2 = new hac();
            c = hacVar2;
            Context contextF = f(context);
            rm3 rm3VarE = rm3.m(executor).d(gm3.c(contextF, MlKitComponentDiscoveryService.class).b()).b(tl3.q(contextF, Context.class, new Class[0])).b(tl3.q(hacVar2, hac.class, new Class[0])).e();
            hacVar2.a = rm3VarE;
            rm3VarE.p(true);
            hacVar = c;
        }
        return hacVar;
    }

    public static Context f(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    @NonNull
    public <T> T a(@NonNull Class<T> cls) {
        ise.s(c == this, "MlKitContext has been deleted");
        ise.l(this.a);
        return (T) this.a.a(cls);
    }

    @NonNull
    public Context b() {
        return (Context) a(Context.class);
    }
}
