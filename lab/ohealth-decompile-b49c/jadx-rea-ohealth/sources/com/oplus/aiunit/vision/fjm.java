package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sporthealth.blib.Consistents;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes7.dex */
public class fjm {
    public static void a(Object... objArr) {
        f2b.o("DFJ.AbsCourier", e(objArr));
    }

    public static void b(Object... objArr) {
        f2b.c("DFJ.AbsCourier", e(objArr));
    }

    public static void c(Object... objArr) {
        f2b.g("DFJ.AbsCourier", e(objArr));
    }

    public static void d(Object... objArr) {
        f2b.v("DFJ.AbsCourier", e(objArr));
    }

    @NotNull
    public static String e(Object... objArr) {
        return g() + " =>> " + TextUtils.join(Consistents.SPLIT_DOS, objArr);
    }

    public static void f(Throwable th) {
        if (th != null) {
            f2b.g("DFJ.AbsCourier", e(th.getMessage()));
        }
    }

    @NotNull
    public static String g() {
        return Thread.currentThread().getId() + zzfjs.zzaO + ml0.g();
    }
}
