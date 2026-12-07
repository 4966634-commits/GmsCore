package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.alibaba.android.arouter.exception.InitException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.template.ILogger;

/* loaded from: classes9.dex */
public final class u1 {
    public static volatile u1 a = null;
    public static volatile boolean b = false;
    public static ILogger c;

    public static boolean b() {
        return j2q.h();
    }

    public static u1 c() {
        if (!b) {
            throw new InitException("ARouter::Init::Invoke init(context) first!");
        }
        if (a == null) {
            synchronized (u1.class) {
                try {
                    if (a == null) {
                        a = new u1();
                    }
                } finally {
                }
            }
        }
        return a;
    }

    public static void d(Application application) {
        if (b) {
            return;
        }
        ILogger iLogger = j2q.a;
        c = iLogger;
        iLogger.info(ILogger.defaultTag, "ARouter init start.");
        b = j2q.k(application);
        if (b) {
            j2q.e();
        }
        j2q.a.info(ILogger.defaultTag, "ARouter init over.");
    }

    public Postcard a(String str) {
        return j2q.j().f(str);
    }

    public void e(Object obj) {
        j2q.l(obj);
    }

    public Object f(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        return j2q.j().m(context, postcard, i, navigationCallback);
    }

    public <T> T g(Class<? extends T> cls) {
        return (T) j2q.j().n(cls);
    }
}
