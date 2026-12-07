package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class sz0 implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
    public static final sz0 m = new sz0();
    public final AtomicBoolean i = new AtomicBoolean();
    public final AtomicBoolean j = new AtomicBoolean();
    public final ArrayList k = new ArrayList();
    public boolean l = false;

    public interface a {
        void a(boolean z);
    }

    @NonNull
    public static sz0 b() {
        return m;
    }

    public static void c(@NonNull Application application) {
        sz0 sz0Var = m;
        synchronized (sz0Var) {
            try {
                if (!sz0Var.l) {
                    application.registerActivityLifecycleCallbacks(sz0Var);
                    application.registerComponentCallbacks(sz0Var);
                    sz0Var.l = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(@NonNull a aVar) {
        synchronized (m) {
            this.k.add(aVar);
        }
    }

    public boolean d() {
        return this.i.get();
    }

    public boolean e(boolean z) {
        AtomicBoolean atomicBoolean = this.j;
        if (!atomicBoolean.get()) {
            if (d0f.b()) {
                return z;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!atomicBoolean.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.i.set(true);
            }
        }
        return d();
    }

    public final void f(boolean z) {
        synchronized (m) {
            try {
                Iterator it = this.k.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).a(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        AtomicBoolean atomicBoolean = this.j;
        boolean zCompareAndSet = this.i.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NonNull Activity activity) {
        AtomicBoolean atomicBoolean = this.j;
        boolean zCompareAndSet = this.i.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            f(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NonNull Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 20 && this.i.compareAndSet(false, true)) {
            this.j.set(true);
            f(true);
        }
    }
}
