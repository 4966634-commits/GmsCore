package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import java.util.Iterator;
import java.util.Stack;

/* loaded from: classes8.dex */
public class bt {
    public final Stack<Activity> a;

    public static class a {
        public static final bt a = new bt();
    }

    public static bt j() {
        return a.a;
    }

    public void a(Activity activity) {
        if (activity == null || f(activity)) {
            return;
        }
        f2b.c("ActivityUtils", "addActivity " + activity);
        this.a.push(activity);
    }

    public boolean b(Class<?> cls) {
        Iterator<Activity> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().equals(cls)) {
                return true;
            }
        }
        return false;
    }

    public boolean c(String str) {
        Iterator<Activity> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().getSimpleName().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean d(String str) {
        Iterator<Activity> it = this.a.iterator();
        while (it.hasNext()) {
            if (it.next().getClass().getName().equals(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(String str) {
        if (this.a.empty()) {
            return false;
        }
        return this.a.get(r1.size() - 1).getClass().getSimpleName().equals(str);
    }

    public final boolean f(Activity activity) {
        return false;
    }

    public void g(Class<?> cls) {
        Iterator<Activity> it = this.a.iterator();
        while (it.hasNext()) {
            Activity next = it.next();
            if (next != null && next.getClass().equals(cls)) {
                it.remove();
                next.finish();
            }
        }
    }

    public void h(String str) {
        try {
            Iterator<Activity> it = this.a.iterator();
            while (it.hasNext()) {
                Activity next = it.next();
                if (next.getClass().getSimpleName().equals(str)) {
                    next.finish();
                }
            }
        } catch (Exception unused) {
        }
    }

    public void i() {
        while (!this.a.empty()) {
            Activity activityPop = this.a.pop();
            if (activityPop != null) {
                activityPop.finish();
            }
        }
    }

    @Nullable
    public Activity k() {
        Iterator<Activity> it = this.a.iterator();
        while (it.hasNext()) {
            Activity next = it.next();
            if ((next instanceof AppCompatActivity) && ((AppCompatActivity) next).getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                return next;
            }
        }
        return l();
    }

    @Nullable
    public Activity l() {
        if (this.a.empty()) {
            return null;
        }
        return this.a.peek();
    }

    @Deprecated
    public Stack<Activity> m() {
        return this.a;
    }

    @Nullable
    public Activity n() {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            Activity activity = this.a.get(size);
            if (!activity.isFinishing() && !activity.isDestroyed()) {
                return activity;
            }
        }
        return l();
    }

    public boolean o() {
        return !this.a.isEmpty();
    }

    public void p(Activity activity) {
        if (activity == null || f(activity)) {
            return;
        }
        f2b.c("ActivityUtils", "removeActivity " + activity);
        this.a.remove(activity);
    }

    public bt() {
        this.a = new Stack<>();
    }
}
