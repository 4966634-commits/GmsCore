package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public class jm8 {
    public static com.heytap.log.a a;
    public static l80.i b;
    public static kji c;
    public static final ReentrantLock d = new ReentrantLock();
    public static Boolean e = Boolean.FALSE;
    public static s0b f = new s0b();

    public static void a(String str, String str2) {
        kji kjiVar = c;
        if (kjiVar != null) {
            kjiVar.d(str, str2);
            return;
        }
        if (f.e()) {
            f.a(str, str2, (byte) 2, false);
        }
        Log.e(str, "HLog未初始化-->" + str2);
    }

    public static void b(String str, String str2) {
        kji kjiVar = c;
        if (kjiVar != null) {
            kjiVar.e(str, str2);
            return;
        }
        if (f.e()) {
            f.a(str, str2, (byte) 5, false);
        }
        Log.e(str, "HLog未初始化-->" + str2);
    }

    public static void c() {
        if (c == null) {
            return;
        }
        List<rk2> listC = f.c();
        if (listC != null && !listC.isEmpty()) {
            Iterator<rk2> it = listC.iterator();
            while (it.hasNext()) {
                i(it.next());
            }
        }
        f.b();
    }

    public static com.heytap.log.a d() {
        return a;
    }

    public static void e(String str, String str2) {
        kji kjiVar = c;
        if (kjiVar != null) {
            kjiVar.h(str, str2);
            return;
        }
        if (f.e()) {
            f.a(str, str2, (byte) 3, false);
        }
        Log.e(str, "HLog未初始化-->" + str2);
    }

    public static void f(Context context, l80.i iVar) {
        ReentrantLock reentrantLock = d;
        reentrantLock.lock();
        try {
            if (e.booleanValue()) {
                reentrantLock.unlock();
                return;
            }
            f.d();
            if (context == null || iVar == null) {
                throw new IllegalStateException("init log context or settings is null !");
            }
            if (!TextUtils.isEmpty(iVar.v()) && context.getFilesDir() != null) {
                b = iVar;
                if (a != null) {
                    a = null;
                }
                com.heytap.log.a aVar = new com.heytap.log.a();
                a = aVar;
                aVar.x(iVar);
                c = a.s() != null ? (kji) a.s() : new kji(null);
                c();
                e = Boolean.TRUE;
                reentrantLock.unlock();
                return;
            }
            f.b();
            reentrantLock.unlock();
        } catch (Throwable th) {
            d.unlock();
            throw th;
        }
    }

    public static void g(String str, String str2) {
        kji kjiVar = c;
        if (kjiVar != null) {
            kjiVar.p(str, str2);
            return;
        }
        if (f.e()) {
            f.a(str, str2, (byte) 1, false);
        }
        Log.e(str, "HLog未初始化-->" + str2);
    }

    public static void h(String str, String str2) {
        kji kjiVar = c;
        if (kjiVar != null) {
            kjiVar.r(str, str2);
            return;
        }
        if (f.e()) {
            f.a(str, str2, (byte) 4, false);
        }
        Log.e(str, "HLog未初始化-->" + str2);
    }

    public static void i(rk2 rk2Var) {
        if (c == null) {
            return;
        }
        byte bA = rk2Var.a();
        if (bA == 1) {
            c.q(rk2Var.c(), rk2Var.b(), rk2Var.d());
            return;
        }
        if (bA == 2) {
            c.e(rk2Var.c(), rk2Var.b(), rk2Var.d());
            return;
        }
        if (bA == 3) {
            c.i(rk2Var.c(), rk2Var.b(), rk2Var.d());
        } else if (bA == 4) {
            c.s(rk2Var.c(), rk2Var.b(), rk2Var.d());
        } else {
            if (bA != 5) {
                return;
            }
            c.f(rk2Var.c(), rk2Var.b(), rk2Var.d());
        }
    }
}
