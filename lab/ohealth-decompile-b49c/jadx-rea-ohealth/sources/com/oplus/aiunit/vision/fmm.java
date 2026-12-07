package com.oplus.aiunit.vision;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes4.dex */
public class fmm {

    @GuardedBy("lock")
    public boolean b;
    public final Object a = new Object();

    @GuardedBy("lock")
    public final Queue c = new ArrayDeque();
    public final AtomicReference d = new AtomicReference();

    public void a(@NonNull Executor executor, @NonNull Runnable runnable) {
        synchronized (this.a) {
            try {
                if (this.b) {
                    this.c.add(new c2t(executor, runnable, null));
                } else {
                    this.b = true;
                    e(executor, runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                if (this.c.isEmpty()) {
                    this.b = false;
                } else {
                    c2t c2tVar = (c2t) this.c.remove();
                    e(c2tVar.a, c2tVar.b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(Executor executor, final Runnable runnable) {
        try {
            executor.execute(new Runnable() { // from class: com.oplus.aiunit.vision.ezs
                @Override // java.lang.Runnable
                public final void run() {
                    h5t h5tVar = new h5t(this.i, null);
                    try {
                        runnable.run();
                        h5tVar.close();
                    } catch (Throwable th) {
                        try {
                            h5tVar.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            d();
        }
    }
}
