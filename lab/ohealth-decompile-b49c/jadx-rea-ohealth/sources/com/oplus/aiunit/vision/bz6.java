package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import com.heytap.epona.Request;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class bz6 {
    public static bz6 i;
    public Application d;
    public Context g;
    public static final Object h = new Object();
    public static AtomicBoolean j = new AtomicBoolean(false);
    public final List<wea> a = new ArrayList();
    public ywg c = new o3f();
    public w6h b = new w6h();
    public whj f = new w2b();
    public xs e = new xs();

    public static void b() {
    }

    public static zm6 c(String str) {
        return g().c.a(str);
    }

    public static k3f d(String str) {
        return g().c.b(str);
    }

    public static Application e() {
        return g().d;
    }

    public static Context f() {
        return g().g;
    }

    public static bz6 g() {
        synchronized (h) {
            try {
                if (i == null) {
                    i = new bz6();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public static List<wea> h() {
        return g().a;
    }

    public static void i(Context context) {
        if (j.getAndSet(true)) {
            return;
        }
        g().a(context);
        o2b.e(context);
        mde.a().b(context);
        b();
    }

    public static cmf j(Request request) {
        return g().b.h(request);
    }

    public final void a(Context context) {
        this.g = context;
        if (context instanceof Application) {
            this.d = (Application) context;
        } else {
            this.d = (Application) context.getApplicationContext();
        }
        this.e.c(this.d);
    }
}
