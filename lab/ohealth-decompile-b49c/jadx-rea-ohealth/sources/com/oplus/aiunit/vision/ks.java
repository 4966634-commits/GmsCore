package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public class ks {
    public List<yo9> a;
    public com.heytap.log.a c;
    public int b = 0;
    public boolean d = false;
    public Application.ActivityLifecycleCallbacks e = new a();

    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            if (ks.this.a == null || ks.this.a.size() <= 0) {
                return;
            }
            Iterator it = ks.this.a.iterator();
            while (it.hasNext()) {
                ((yo9) it.next()).a(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            ks.a(ks.this);
            ks.this.d = false;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (ks.this.a == null || ks.this.a.size() <= 0) {
                return;
            }
            Iterator it = ks.this.a.iterator();
            while (it.hasNext()) {
                ((yo9) it.next()).b(activity);
            }
            ks.b(ks.this);
            if (ks.this.c == null || ks.this.h() || ks.this.d) {
                return;
            }
            ks.this.d = true;
            ks.this.c.h("HLog", "onActivityStopped : flush ...");
            ks.this.c.k(false);
        }
    }

    public static /* synthetic */ int a(ks ksVar) {
        int i = ksVar.b;
        ksVar.b = i + 1;
        return i;
    }

    public static /* synthetic */ int b(ks ksVar) {
        int i = ksVar.b;
        ksVar.b = i - 1;
        return i;
    }

    public void g(Context context, aq9 aq9Var, kji kjiVar, com.heytap.log.a aVar) {
        this.c = aVar;
        if (ll0.b() != null) {
            ((Application) ll0.b()).registerActivityLifecycleCallbacks(this.e);
            ArrayList arrayList = new ArrayList();
            this.a = arrayList;
            arrayList.add(new js(aq9Var, kjiVar));
        }
    }

    public boolean h() {
        return this.b > 0;
    }
}
