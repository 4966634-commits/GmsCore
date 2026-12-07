package com.oplus.aiunit.vision;

import android.app.Application;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes8.dex */
public class d7a {
    public final List<y6a> a;
    public final ch0 b;
    public final int c;

    public d7a(e7a e7aVar, ch0 ch0Var) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.b = ch0Var;
        this.c = 20;
        this.a = g(e7aVar.a());
        f2b.o("InitializerExecuter", "InitializerExecuter: cost time is " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", open DEBUG is false");
    }

    public static /* synthetic */ int b(y6a y6aVar, y6a y6aVar2) {
        return y6aVar2.getPriority() - y6aVar.getPriority();
    }

    public final void c(Runnable runnable) {
        if (runnable != null) {
            new Thread(runnable, "InitializerExecuter").start();
        }
    }

    public final /* synthetic */ void d(List list) {
        for (int i = 0; i < list.size(); i++) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            y6a y6aVar = (y6a) list.get(i);
            y6aVar.init();
            zu0.g().h(new z6a(y6aVar));
            zu0.g().i(new a7a(y6aVar));
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (jCurrentTimeMillis2 > this.c) {
                h(y6aVar, jCurrentTimeMillis2, "performInit background");
            }
            f2b.c("InitializerExecuter", "performInit background initializer is " + y6aVar + " cost time is " + jCurrentTimeMillis2);
        }
    }

    public void e(Application application) {
        aao.a("performAttachContext_start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (y6a y6aVar : this.a) {
            aao.a("performAttachContext_" + y6aVar.getClass().getSimpleName());
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            y6aVar.attachContext(application);
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
            if (jCurrentTimeMillis3 > this.c) {
                h(y6aVar, jCurrentTimeMillis3, "performAttachContext");
            }
            f2b.c("InitializerExecuter", "executeAttachContext initializer is " + y6aVar + " cost time is " + jCurrentTimeMillis3);
            aao.b();
        }
        f2b.o("InitializerExecuter", "executeAttachContext: total cost time is " + (System.currentTimeMillis() - jCurrentTimeMillis));
        aao.b();
    }

    public void f() {
        aao.a("performInit_start");
        final ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (y6a y6aVar : this.a) {
            if (y6aVar.getPriority() > 100) {
                aao.a("performInit_init_" + y6aVar.getClass().getSimpleName());
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                y6aVar.init();
                aao.b();
                aao.a("performInit_initAfterInternetAgreed_" + y6aVar.getClass().getSimpleName());
                zu0.g().h(new z6a(y6aVar));
                aao.b();
                aao.a("performInit_initAfterPrivacyAgreed_" + y6aVar.getClass().getSimpleName());
                zu0.g().i(new a7a(y6aVar));
                aao.b();
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (jCurrentTimeMillis3 > this.c) {
                    h(y6aVar, jCurrentTimeMillis3, "performInit main thread");
                }
                f2b.c("InitializerExecuter", "performInit initializer is " + y6aVar + " cost time is " + jCurrentTimeMillis3);
            } else {
                arrayList.add(y6aVar);
            }
        }
        c(arrayList.isEmpty() ? null : new Runnable() { // from class: com.oplus.aiunit.vision.b7a
            @Override // java.lang.Runnable
            public final void run() {
                this.i.d(arrayList);
            }
        });
        f2b.o("InitializerExecuter", "executeInit: total cost time is " + (System.currentTimeMillis() - jCurrentTimeMillis));
        aao.b();
    }

    public final List<y6a> g(List<y6a> list) {
        Collections.sort(list, new Comparator() { // from class: com.oplus.aiunit.vision.c7a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return d7a.b((y6a) obj, (y6a) obj2);
            }
        });
        return list;
    }

    public final void h(y6a y6aVar, long j, String str) {
        y6aVar.timeout(j);
        ain.a(y6aVar, j, this.b, str);
    }
}
