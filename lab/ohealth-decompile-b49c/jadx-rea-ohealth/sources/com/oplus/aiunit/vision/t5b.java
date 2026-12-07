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

/* loaded from: classes9.dex */
public class t5b<T> {
    public static Executor e = Executors.newCachedThreadPool(new v5b());
    public final Set<k5b<T>> a;
    public final Set<k5b<Throwable>> b;
    public final Handler c;

    @Nullable
    public volatile q5b<T> d;

    public static class a<T> extends FutureTask<q5b<T>> {
        public t5b<T> i;

        public a(t5b<T> t5bVar, Callable<q5b<T>> callable) {
            super(callable);
            this.i = t5bVar;
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            try {
                if (isCancelled()) {
                    return;
                }
                try {
                    this.i.l(get());
                } catch (InterruptedException | ExecutionException e) {
                    this.i.l(new q5b(e));
                }
            } finally {
                this.i = null;
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public t5b(Callable<q5b<T>> callable) {
        this(callable, false);
    }

    public synchronized t5b<T> c(k5b<Throwable> k5bVar) {
        try {
            q5b<T> q5bVar = this.d;
            if (q5bVar != null && q5bVar.a() != null) {
                k5bVar.onResult(q5bVar.a());
            }
            this.b.add(k5bVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized t5b<T> d(k5b<T> k5bVar) {
        try {
            q5b<T> q5bVar = this.d;
            if (q5bVar != null && q5bVar.b() != null) {
                k5bVar.onResult(q5bVar.b());
            }
            this.a.add(k5bVar);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Nullable
    public q5b<T> e() {
        return this.d;
    }

    public final synchronized void f(Throwable th) {
        ArrayList arrayList = new ArrayList(this.b);
        if (arrayList.isEmpty()) {
            t2b.d("Lottie encountered an error but no failure listener was added:", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((k5b) it.next()).onResult(th);
        }
    }

    public final void g() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            h();
        } else {
            this.c.post(new Runnable() { // from class: com.oplus.aiunit.vision.s5b
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.h();
                }
            });
        }
    }

    public final void h() {
        q5b<T> q5bVar = this.d;
        if (q5bVar == null) {
            return;
        }
        if (q5bVar.b() != null) {
            i(q5bVar.b());
        } else {
            f(q5bVar.a());
        }
    }

    public final synchronized void i(T t) {
        Iterator it = new ArrayList(this.a).iterator();
        while (it.hasNext()) {
            ((k5b) it.next()).onResult(t);
        }
    }

    public synchronized t5b<T> j(k5b<Throwable> k5bVar) {
        this.b.remove(k5bVar);
        return this;
    }

    public synchronized t5b<T> k(k5b<T> k5bVar) {
        this.a.remove(k5bVar);
        return this;
    }

    public final void l(@Nullable q5b<T> q5bVar) {
        if (this.d != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.d = q5bVar;
        g();
    }

    public t5b(T t) {
        this.a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.c = new Handler(Looper.getMainLooper());
        this.d = null;
        l(new q5b<>(t));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public t5b(Callable<q5b<T>> callable, boolean z) {
        this.a = new LinkedHashSet(1);
        this.b = new LinkedHashSet(1);
        this.c = new Handler(Looper.getMainLooper());
        this.d = null;
        if (z) {
            try {
                l(callable.call());
                return;
            } catch (Throwable th) {
                l(new q5b<>(th));
                return;
            }
        }
        e.execute(new a(this, callable));
    }
}
