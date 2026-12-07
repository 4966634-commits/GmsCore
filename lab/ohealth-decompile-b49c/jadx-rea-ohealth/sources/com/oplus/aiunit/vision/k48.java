package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class k48 {
    public static final String e = jf8.a().getCacheDir() + File.separator + "health_pagesState9899";
    public static final String f;
    public int a;
    public final List<b> b;
    public ArrayList<Application.ActivityLifecycleCallbacks> c;
    public boolean d;

    public class a implements ls {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            bt.j().a(activity);
            Iterator it = k48.this.c.iterator();
            while (it.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it.next()).onActivityCreated(activity, bundle);
            }
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            k48.this.d = false;
            bt.j().p(activity);
            Iterator it = k48.this.c.iterator();
            while (it.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it.next()).onActivityDestroyed(activity);
            }
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Iterator it = k48.this.c.iterator();
            while (it.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it.next()).onActivityPaused(activity);
            }
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Iterator it = k48.this.c.iterator();
            while (it.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it.next()).onActivityResumed(activity);
            }
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Iterator it = k48.this.c.iterator();
            while (it.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it.next()).onActivitySaveInstanceState(activity, bundle);
            }
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) throws IOException {
            if (k48.this.a == 0) {
                k48.this.d = true;
                f2b.o("ForeGroundUtil", "mCumulativeSteps------onActivityStarted---- isGoBackFore = true");
                k48.this.i(1);
            } else {
                k48.this.d = false;
            }
            k48.this.a++;
            f2b.o("ForeGroundUtil", "mCumulativeSteps------onActivityStarted---- = " + k48.this.a);
            Iterator it = k48.this.c.iterator();
            while (it.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it.next()).onActivityStarted(activity);
            }
        }

        @Override // com.oplus.aiunit.vision.ls, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) throws IOException {
            k48.this.d = false;
            k48 k48Var = k48.this;
            k48Var.a--;
            if (k48.this.a <= 0) {
                k48.this.i(0);
            }
            f2b.o("ForeGroundUtil", "mCumulativeSteps------onActivityStopped---- = " + k48.this.a);
            Iterator it = k48.this.c.iterator();
            while (it.hasNext()) {
                ((Application.ActivityLifecycleCallbacks) it.next()).onActivityStopped(activity);
            }
        }
    }

    public interface b {
        void a(int i);
    }

    public static class c {
        public static final k48 a = new k48();
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("SP_KEY_FOREGROUND");
        sb.append(c0f.a());
        f = sb.toString();
    }

    public static k48 k() {
        return c.a;
    }

    public void f(b bVar) {
        g(bVar, false);
    }

    public void g(b bVar, boolean z) {
        if (this.b.contains(bVar)) {
            return;
        }
        this.b.add(bVar);
        if (z) {
            bVar.a(l() ? 1 : 0);
        }
    }

    public final void h() {
        File file = new File(e);
        if (file.exists()) {
            if (file.isFile()) {
                f2b.c("ForeGroundUtil", "cleanForeGroundSp isFile delete " + file.delete());
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    f2b.c("ForeGroundUtil", "cleanForeGroundSp delete " + file2.delete());
                }
            }
        }
    }

    public final void i(int i) throws IOException {
        StringBuilder sb = new StringBuilder();
        String str = e;
        sb.append(str);
        sb.append(File.separator);
        sb.append(f);
        String string = sb.toString();
        if (i == 1) {
            File file = new File(str);
            if (!file.exists()) {
                f2b.o("ForeGroundUtil", "dispatchState mkdirs " + file.mkdirs());
            }
            File file2 = new File(string);
            if (!file2.exists()) {
                try {
                    f2b.o("ForeGroundUtil", "dispatchState createNewFile " + file2.createNewFile() + ", fileName " + string);
                } catch (IOException e2) {
                    f2b.o("ForeGroundUtil", "dispatchState " + e2.getMessage());
                }
            }
        } else if (i == 0) {
            File file3 = new File(string);
            if (file3.exists()) {
                f2b.o("ForeGroundUtil", "dispatchState delete " + file3.delete());
            }
        }
        Iterator<b> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().a(i);
        }
    }

    public void j(Application application) {
        application.registerActivityLifecycleCallbacks(new a());
    }

    public boolean l() {
        return this.a > 0;
    }

    public boolean m() {
        File file = new File(e);
        boolean z = false;
        if (!file.exists()) {
            return false;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null && fileArrListFiles.length > 0) {
            z = true;
        }
        f2b.c("ForeGroundUtil", "isForegroundInAllProcess = " + z);
        return z;
    }

    public boolean n() {
        return this.d;
    }

    public void o(Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        this.c.add(activityLifecycleCallbacks);
    }

    public void p(b bVar) {
        this.b.remove(bVar);
    }

    public k48() {
        this.a = 0;
        this.b = new CopyOnWriteArrayList();
        this.c = new ArrayList<>();
        this.d = false;
        if (c0f.b(jf8.a())) {
            h();
        } else {
            if (c0f.c(jf8.a())) {
                return;
            }
            h();
        }
    }
}
