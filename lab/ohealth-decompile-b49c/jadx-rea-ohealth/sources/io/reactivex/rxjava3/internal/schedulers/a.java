package io.reactivex.rxjava3.internal.schedulers;

import com.oplus.aiunit.vision.eda;
import com.oplus.aiunit.vision.fc6;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.jqh;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public class a extends fqh.c implements io.reactivex.rxjava3.disposables.a {
    public final ScheduledExecutorService i;
    public volatile boolean j;

    public a(ThreadFactory threadFactory) {
        this.i = jqh.a(threadFactory);
    }

    public ScheduledRunnable a(Runnable runnable, long j, TimeUnit timeUnit, fc6 fc6Var) {
        ScheduledRunnable scheduledRunnable = new ScheduledRunnable(gfh.x(runnable), fc6Var);
        if (fc6Var == null || fc6Var.a(scheduledRunnable)) {
            try {
                scheduledRunnable.setFuture(j <= 0 ? this.i.submit((Callable) scheduledRunnable) : this.i.schedule((Callable) scheduledRunnable, j, timeUnit));
                return scheduledRunnable;
            } catch (RejectedExecutionException e) {
                if (fc6Var != null) {
                    fc6Var.c(scheduledRunnable);
                }
                gfh.u(e);
            }
        }
        return scheduledRunnable;
    }

    public io.reactivex.rxjava3.disposables.a b(Runnable runnable, long j, TimeUnit timeUnit) {
        ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(gfh.x(runnable), true);
        try {
            scheduledDirectTask.setFuture(j <= 0 ? this.i.submit(scheduledDirectTask) : this.i.schedule(scheduledDirectTask, j, timeUnit));
            return scheduledDirectTask;
        } catch (RejectedExecutionException e) {
            gfh.u(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    public io.reactivex.rxjava3.disposables.a c(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        Runnable runnableX = gfh.x(runnable);
        if (j2 <= 0) {
            eda edaVar = new eda(runnableX, this.i);
            try {
                edaVar.b(j <= 0 ? this.i.submit(edaVar) : this.i.schedule(edaVar, j, timeUnit));
                return edaVar;
            } catch (RejectedExecutionException e) {
                gfh.u(e);
                return EmptyDisposable.INSTANCE;
            }
        }
        ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(runnableX, true);
        try {
            scheduledDirectPeriodicTask.setFuture(this.i.scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e2) {
            gfh.u(e2);
            return EmptyDisposable.INSTANCE;
        }
    }

    public void d() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.i.shutdown();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public void dispose() {
        if (this.j) {
            return;
        }
        this.j = true;
        this.i.shutdownNow();
    }

    @Override // io.reactivex.rxjava3.disposables.a
    public boolean isDisposed() {
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.fqh.c
    public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable) {
        return schedule(runnable, 0L, null);
    }

    @Override // com.oplus.aiunit.vision.fqh.c
    public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.j ? EmptyDisposable.INSTANCE : a(runnable, j, timeUnit, null);
    }
}
