package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* loaded from: classes7.dex */
public class wt6<T> {
    public static final Executor e = Executors.newCachedThreadPool();
    public static boolean f = false;
    public final Set<st6<T>> a;
    public final Set<st6<Throwable>> b;
    public final Handler c;

    @Nullable
    public volatile ut6<T> d;

    public class a extends FutureTask<ut6<T>> {
        public a(Callable<ut6<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (isCancelled()) {
                return;
            }
            try {
                wt6.this.j(get());
            } catch (InterruptedException | ExecutionException e) {
                wt6.this.j(new ut6(e));
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public wt6(Callable<ut6<T>> callable) {
        this(callable, false);
    }

    public static /* synthetic */ void a(wt6 wt6Var) {
        ut6<T> ut6Var = wt6Var.d;
        if (ut6Var == null) {
            return;
        }
        if (ut6Var.b() != null) {
            wt6Var.g(ut6Var.b());
        } else {
            wt6Var.e(ut6Var.a());
        }
    }

    public synchronized wt6<T> c(st6<Throwable> st6Var) {
        try {
            ut6<T> ut6Var = this.d;
            if (ut6Var != null && ut6Var.a() != null) {
                st6Var.onResult(ut6Var.a());
            }
            this.b.add(st6Var);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized wt6<T> d(st6<T> st6Var) {
        try {
            ut6<T> ut6Var = this.d;
            if (ut6Var != null && ut6Var.b() != null) {
                st6Var.onResult(ut6Var.b());
            }
            this.a.add(st6Var);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public final synchronized void e(Throwable th) {
        ArrayList arrayList = new ArrayList(this.b);
        if (arrayList.isEmpty()) {
            p2b.d("EffectiveAnimation encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((st6) it.next()).onResult(th);
        }
    }

    public final void f() {
        this.c.post(new Runnable() { // from class: com.oplus.aiunit.vision.vt6
            @Override // java.lang.Runnable
            public final void run() {
                wt6.a(this.i);
            }
        });
    }

    public final synchronized void g(T t) {
        Iterator it = new ArrayList(this.a).iterator();
        while (it.hasNext()) {
            ((st6) it.next()).onResult(t);
        }
    }

    public synchronized wt6<T> h(st6<Throwable> st6Var) {
        this.b.remove(st6Var);
        return this;
    }

    public synchronized wt6<T> i(st6<T> st6Var) {
        this.a.remove(st6Var);
        return this;
    }

    public final void j(@Nullable ut6<T> ut6Var) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = ut6Var;
        f();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public wt6(Callable<ut6<T>> callable, boolean z) {
        this.a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.d = null;
        if (!f || Looper.myLooper() == null) {
            this.c = new Handler(Looper.getMainLooper());
        } else {
            this.c = new Handler(Looper.myLooper());
        }
        if (!z) {
            e.execute(new a(callable));
            return;
        }
        try {
            j(callable.call());
        } catch (Throwable th) {
            j(new ut6<>(th));
        }
    }
}
