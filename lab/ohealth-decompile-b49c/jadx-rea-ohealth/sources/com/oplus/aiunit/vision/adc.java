package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public abstract class adc {
    public final AtomicInteger b = new AtomicInteger(0);
    public final AtomicBoolean c = new AtomicBoolean(false);

    @NonNull
    public final fmm a = new fmm();

    @NonNull
    public <T> nkm<T> a(@NonNull final Executor executor, @NonNull final Callable<T> callable, @NonNull final kt2 kt2Var) {
        ise.r(this.b.get() > 0);
        if (kt2Var.a()) {
            return mmm.d();
        }
        final lt2 lt2Var = new lt2();
        final nlm nlmVar = new nlm(lt2Var.b());
        this.a.a(new Executor() { // from class: com.oplus.aiunit.vision.tgs
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e) {
                    if (kt2Var.a()) {
                        lt2Var.a();
                    } else {
                        nlmVar.b(e);
                    }
                    throw e;
                }
            }
        }, new Runnable() { // from class: com.oplus.aiunit.vision.vks
            @Override // java.lang.Runnable
            public final void run() throws Exception {
                this.i.g(kt2Var, lt2Var, callable, nlmVar);
            }
        });
        return nlmVar.a();
    }

    @VisibleForTesting
    @WorkerThread
    public abstract void b() throws MlKitException;

    public void c() {
        this.b.incrementAndGet();
    }

    @WorkerThread
    public abstract void d();

    public void e(@NonNull Executor executor) {
        f(executor);
    }

    @NonNull
    public nkm<Void> f(@NonNull Executor executor) {
        ise.r(this.b.get() > 0);
        final nlm nlmVar = new nlm();
        this.a.a(executor, new Runnable() { // from class: com.oplus.aiunit.vision.ccs
            @Override // java.lang.Runnable
            public final void run() {
                this.i.h(nlmVar);
            }
        });
        return nlmVar.a();
    }

    public final /* synthetic */ void g(kt2 kt2Var, lt2 lt2Var, Callable callable, nlm nlmVar) throws Exception {
        try {
            if (kt2Var.a()) {
                lt2Var.a();
                return;
            }
            try {
                if (!this.c.get()) {
                    b();
                    this.c.set(true);
                }
                if (kt2Var.a()) {
                    lt2Var.a();
                    return;
                }
                Object objCall = callable.call();
                if (kt2Var.a()) {
                    lt2Var.a();
                } else {
                    nlmVar.c(objCall);
                }
            } catch (RuntimeException e) {
                throw new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e);
            }
        } catch (Exception e2) {
            if (kt2Var.a()) {
                lt2Var.a();
            } else {
                nlmVar.b(e2);
            }
        }
    }

    public final /* synthetic */ void h(nlm nlmVar) {
        int iDecrementAndGet = this.b.decrementAndGet();
        ise.r(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            d();
            this.c.set(false);
        }
        iws.a();
        nlmVar.c(null);
    }
}
