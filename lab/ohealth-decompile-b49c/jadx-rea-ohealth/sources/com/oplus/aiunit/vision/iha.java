package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.sporthealth.blib.Consistents;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes10.dex */
public class iha {
    public static final String a;
    public static String b;

    static {
        String strH = ml0.h();
        int iLastIndexOf = strH.lastIndexOf("_");
        if (iLastIndexOf > -1) {
            a = strH.substring(iLastIndexOf);
        } else {
            a = String.valueOf(ml0.g());
        }
        String strA = c0f.a();
        if (TextUtils.isEmpty(strA)) {
            b = "";
        }
        int iLastIndexOf2 = strA.lastIndexOf(58);
        if (iLastIndexOf2 > -1) {
            b = strA.substring(iLastIndexOf2 + 1);
        } else {
            b = "main";
        }
    }

    public static void a(Object... objArr) {
        d("DFJ.HEITAG", objArr);
    }

    public static void b(Object... objArr) {
        e("DFJ.HEITAG", objArr);
    }

    public static void c(Object... objArr) {
        f("DFJ.HEITAG", objArr);
    }

    public static void d(String str, Object... objArr) {
        f2b.o(str, h(objArr));
    }

    public static void e(String str, Object... objArr) {
        f2b.c(str, h(objArr));
    }

    public static void f(String str, Object... objArr) {
        f2b.v(str, h(objArr));
    }

    public static void g(String str, Throwable th) {
        if (ml0.n()) {
            f2b.g(str, h(Log.getStackTraceString(th)));
        } else {
            f2b.g(str, h(th.getMessage()));
        }
    }

    @NotNull
    public static String h(Object... objArr) {
        return j() + " =>> " + TextUtils.join(Consistents.SPLIT_DOS, objArr);
    }

    public static void i(Throwable th) {
        g("DFJ.HEITAG", th);
        if (ml0.n()) {
            f2b.g("DFJ.HEITAG", h(Log.getStackTraceString(th)));
        } else {
            f2b.g("DFJ.HEITAG", h(th.getMessage()));
        }
    }

    @NotNull
    public static String j() {
        return Thread.currentThread().getId() + zzfjs.zzaO + b + a;
    }
}
