package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.v90;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class w90 implements v90 {
    public static volatile v90 c;

    @VisibleForTesting
    public final ki0 a;

    @VisibleForTesting
    public final Map<String, Object> b;

    public class a implements v90.a {
        public final /* synthetic */ String a;
        public final /* synthetic */ w90 b;

        public a(w90 w90Var, String str) {
            this.a = str;
            this.b = w90Var;
        }
    }

    public w90(ki0 ki0Var) {
        ise.l(ki0Var);
        this.a = ki0Var;
        this.b = new ConcurrentHashMap();
    }

    @NonNull
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE", "android.permission.WAKE_LOCK"})
    public static v90 d(@NonNull nr7 nr7Var, @NonNull Context context, @NonNull jtl jtlVar) {
        ise.l(nr7Var);
        ise.l(context);
        ise.l(jtlVar);
        ise.l(context.getApplicationContext());
        if (c == null) {
            synchronized (w90.class) {
                try {
                    if (c == null) {
                        Bundle bundle = new Bundle(1);
                        if (nr7Var.u()) {
                            jtlVar.c(kw4.class, new Executor() { // from class: com.oplus.aiunit.vision.khq
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new h07() { // from class: com.oplus.aiunit.vision.vrq
                                @Override // com.oplus.aiunit.vision.h07
                                public final void a(a07 a07Var) {
                                    w90.e(a07Var);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", nr7Var.t());
                        }
                        c = new w90(zzdn.f(context, null, null, null, bundle).y());
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public static /* synthetic */ void e(a07 a07Var) {
        boolean z = ((kw4) a07Var.a()).a;
        synchronized (w90.class) {
            ((w90) ise.l(c)).a.c(z);
        }
    }

    @Override // com.oplus.aiunit.vision.v90
    public void a(@NonNull String str, @NonNull String str2, @NonNull Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (wrq.g(str) && wrq.c(str2, bundle) && wrq.e(str, str2, bundle)) {
            wrq.b(str, str2, bundle);
            this.a.a(str, str2, bundle);
        }
    }

    @Override // com.oplus.aiunit.vision.v90
    public void b(@NonNull String str, @NonNull String str2, @NonNull Object obj) {
        if (wrq.g(str) && wrq.d(str, str2)) {
            this.a.b(str, str2, obj);
        }
    }

    @Override // com.oplus.aiunit.vision.v90
    @NonNull
    @WorkerThread
    public v90.a c(@NonNull String str, @NonNull v90.b bVar) {
        ise.l(bVar);
        if (!wrq.g(str) || f(str)) {
            return null;
        }
        ki0 ki0Var = this.a;
        Object harVar = "fiam".equals(str) ? new har(ki0Var, bVar) : "clx".equals(str) ? new slr(ki0Var, bVar) : null;
        if (harVar == null) {
            return null;
        }
        this.b.put(str, harVar);
        return new a(this, str);
    }

    public final boolean f(@NonNull String str) {
        return (str.isEmpty() || !this.b.containsKey(str) || this.b.get(str) == null) ? false : true;
    }
}
