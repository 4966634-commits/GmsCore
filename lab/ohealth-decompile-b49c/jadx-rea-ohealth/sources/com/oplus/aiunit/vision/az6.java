package com.oplus.aiunit.vision;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import com.oplus.epona.Request;
import com.oplus.epona.interceptor.IPCInterceptor;
import com.oplus.epona.provider.ProviderInfo;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public class az6 {
    public static az6 n;
    public Application h;
    public Context j;
    public static final ewg k = new xh5();
    public static final tu9 l = new kde();
    public static final Object m = new Object();
    public static AtomicBoolean o = new AtomicBoolean(false);
    public Map<String, om6> a = new ConcurrentHashMap();
    public final List<zea> b = new ArrayList();
    public ewg c = k;
    public tu9 d = l;
    public zea e = new IPCInterceptor();
    public xwg g = new n3f();
    public v6h f = new v6h();
    public ys i = new ys();

    public static boolean a(@NonNull om6 om6Var) {
        Map<String, om6> map = j().a;
        if (om6Var == null || map.containsKey(om6Var.key())) {
            return false;
        }
        map.put(om6Var.key(), om6Var);
        return true;
    }

    public static void c() {
    }

    public static void d(PrintWriter printWriter) {
        j().g.c(printWriter);
    }

    public static ym6 e(String str) {
        return j().g.a(str);
    }

    public static ProviderInfo f(String str) {
        return j().g.b(str);
    }

    public static Context g() {
        return j().j;
    }

    public static om6 h(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return j().a.get(str);
    }

    public static zea i() {
        return j().e;
    }

    public static az6 j() {
        synchronized (m) {
            try {
                if (n == null) {
                    n = new az6();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return n;
    }

    public static List<zea> k() {
        return j().b;
    }

    public static tu9 l() {
        return j().d;
    }

    public static ewg m() {
        return j().c;
    }

    public static void n(Context context) {
        if (o.getAndSet(true)) {
            return;
        }
        j().b(context);
        a(eb6.d());
        s2b.g().h(context);
        c();
    }

    public static dmf o(Request request) {
        return j().f.h(request);
    }

    public static void p(zea zeaVar) {
        j().e = zeaVar;
    }

    public static void q(tu9 tu9Var) {
        j().d = tu9Var;
    }

    public static void r(ewg ewgVar) {
        j().c = ewgVar;
    }

    public final void b(Context context) {
        this.j = context;
        if (context instanceof Application) {
            this.h = (Application) context;
        } else {
            this.h = (Application) context.getApplicationContext();
        }
        this.i.c(this.h);
    }
}
