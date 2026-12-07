package io.reactivex.rxjava3.internal.schedulers;

import com.oplus.aiunit.vision.fc6;
import com.oplus.aiunit.vision.fqh;
import com.oplus.aiunit.vision.gfh;
import com.oplus.aiunit.vision.kc6;
import com.oplus.aiunit.vision.kq3;
import com.oplus.aiunit.vision.mqh;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.internal.functions.Functions;
import io.reactivex.rxjava3.internal.queue.MpscLinkedQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes12.dex */
public final class ExecutorScheduler extends fqh {
    public static final fqh l = mqh.f();
    public final boolean i;
    public final boolean j;
    public final Executor k;

    public static final class DelayedRunnable extends AtomicReference<Runnable> implements Runnable, io.reactivex.rxjava3.disposables.a {
        private static final long serialVersionUID = -4101336210206799084L;
        final SequentialDisposable direct;
        final SequentialDisposable timed;

        public DelayedRunnable(Runnable runnable) {
            super(runnable);
            this.timed = new SequentialDisposable();
            this.direct = new SequentialDisposable();
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (getAndSet(null) != null) {
                this.timed.dispose();
                this.direct.dispose();
            }
        }

        public Runnable getWrappedRunnable() {
            Runnable runnable = get();
            return runnable != null ? runnable : Functions.b;
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return get() == null;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    try {
                        runnable.run();
                        lazySet(null);
                        SequentialDisposable sequentialDisposable = this.timed;
                        DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                        sequentialDisposable.lazySet(disposableHelper);
                        this.direct.lazySet(disposableHelper);
                    } catch (Throwable th) {
                        lazySet(null);
                        this.timed.lazySet(DisposableHelper.DISPOSED);
                        this.direct.lazySet(DisposableHelper.DISPOSED);
                        throw th;
                    }
                } catch (Throwable th2) {
                    gfh.u(th2);
                    throw th2;
                }
            }
        }
    }

    public final class a implements Runnable {
        public final DelayedRunnable i;

        public a(DelayedRunnable delayedRunnable) {
            this.i = delayedRunnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            DelayedRunnable delayedRunnable = this.i;
            delayedRunnable.direct.replace(ExecutorScheduler.this.scheduleDirect(delayedRunnable));
        }
    }

    public ExecutorScheduler(Executor executor, boolean z, boolean z2) {
        this.k = executor;
        this.i = z;
        this.j = z2;
    }

    @Override // com.oplus.aiunit.vision.fqh
    public fqh.c createWorker() {
        return new ExecutorWorker(this.k, this.i, this.j);
    }

    @Override // com.oplus.aiunit.vision.fqh
    public io.reactivex.rxjava3.disposables.a scheduleDirect(Runnable runnable) {
        Runnable runnableX = gfh.x(runnable);
        try {
            if (this.k instanceof ExecutorService) {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableX, this.i);
                scheduledDirectTask.setFuture(((ExecutorService) this.k).submit(scheduledDirectTask));
                return scheduledDirectTask;
            }
            if (this.i) {
                ExecutorWorker.InterruptibleRunnable interruptibleRunnable = new ExecutorWorker.InterruptibleRunnable(runnableX, null);
                this.k.execute(interruptibleRunnable);
                return interruptibleRunnable;
            }
            ExecutorWorker.BooleanRunnable booleanRunnable = new ExecutorWorker.BooleanRunnable(runnableX);
            this.k.execute(booleanRunnable);
            return booleanRunnable;
        } catch (RejectedExecutionException e) {
            gfh.u(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.fqh
    public io.reactivex.rxjava3.disposables.a schedulePeriodicallyDirect(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        if (!(this.k instanceof ScheduledExecutorService)) {
            return super.schedulePeriodicallyDirect(runnable, j, j2, timeUnit);
        }
        try {
            ScheduledDirectPeriodicTask scheduledDirectPeriodicTask = new ScheduledDirectPeriodicTask(gfh.x(runnable), this.i);
            scheduledDirectPeriodicTask.setFuture(((ScheduledExecutorService) this.k).scheduleAtFixedRate(scheduledDirectPeriodicTask, j, j2, timeUnit));
            return scheduledDirectPeriodicTask;
        } catch (RejectedExecutionException e) {
            gfh.u(e);
            return EmptyDisposable.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.fqh
    public io.reactivex.rxjava3.disposables.a scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        Runnable runnableX = gfh.x(runnable);
        if (this.k instanceof ScheduledExecutorService) {
            try {
                ScheduledDirectTask scheduledDirectTask = new ScheduledDirectTask(runnableX, this.i);
                scheduledDirectTask.setFuture(((ScheduledExecutorService) this.k).schedule(scheduledDirectTask, j, timeUnit));
                return scheduledDirectTask;
            } catch (RejectedExecutionException e) {
                gfh.u(e);
                return EmptyDisposable.INSTANCE;
            }
        }
        DelayedRunnable delayedRunnable = new DelayedRunnable(runnableX);
        delayedRunnable.timed.replace(l.scheduleDirect(new a(delayedRunnable), j, timeUnit));
        return delayedRunnable;
    }

    public static final class ExecutorWorker extends fqh.c implements Runnable {
        public final boolean i;
        public final boolean j;
        public final Executor k;
        public volatile boolean m;
        public final AtomicInteger n = new AtomicInteger();
        public final kq3 o = new kq3();
        public final MpscLinkedQueue<Runnable> l = new MpscLinkedQueue<>();

        public static final class BooleanRunnable extends AtomicBoolean implements Runnable, io.reactivex.rxjava3.disposables.a {
            private static final long serialVersionUID = -2421395018820541164L;
            final Runnable actual;

            public BooleanRunnable(Runnable runnable) {
                this.actual = runnable;
            }

            @Override // io.reactivex.rxjava3.disposables.a
            public void dispose() {
                lazySet(true);
            }

            @Override // io.reactivex.rxjava3.disposables.a
            public boolean isDisposed() {
                return get();
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get()) {
                    return;
                }
                try {
                    this.actual.run();
                } finally {
                }
            }
        }

        public static final class InterruptibleRunnable extends AtomicInteger implements Runnable, io.reactivex.rxjava3.disposables.a {
            static final int FINISHED = 2;
            static final int INTERRUPTED = 4;
            static final int INTERRUPTING = 3;
            static final int READY = 0;
            static final int RUNNING = 1;
            private static final long serialVersionUID = -3603436687413320876L;
            final Runnable run;
            final fc6 tasks;
            volatile Thread thread;

            public InterruptibleRunnable(Runnable runnable, fc6 fc6Var) {
                this.run = runnable;
                this.tasks = fc6Var;
            }

            public void cleanup() {
                fc6 fc6Var = this.tasks;
                if (fc6Var != null) {
                    fc6Var.b(this);
                }
            }

            @Override // io.reactivex.rxjava3.disposables.a
            public void dispose() {
                while (true) {
                    int i = get();
                    if (i >= 2) {
                        return;
                    }
                    if (i == 0) {
                        if (compareAndSet(0, 4)) {
                            cleanup();
                            return;
                        }
                    } else if (compareAndSet(1, 3)) {
                        Thread thread = this.thread;
                        if (thread != null) {
                            thread.interrupt();
                            this.thread = null;
                        }
                        set(4);
                        cleanup();
                        return;
                    }
                }
            }

            @Override // io.reactivex.rxjava3.disposables.a
            public boolean isDisposed() {
                return get() >= 2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (get() == 0) {
                    this.thread = Thread.currentThread();
                    if (!compareAndSet(0, 1)) {
                        this.thread = null;
                        return;
                    }
                    try {
                        this.run.run();
                        this.thread = null;
                        if (compareAndSet(1, 2)) {
                            cleanup();
                            return;
                        }
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } catch (Throwable th) {
                        try {
                            gfh.u(th);
                            throw th;
                        } catch (Throwable th2) {
                            this.thread = null;
                            if (compareAndSet(1, 2)) {
                                cleanup();
                            } else {
                                while (get() == 3) {
                                    Thread.yield();
                                }
                                Thread.interrupted();
                            }
                            throw th2;
                        }
                    }
                }
            }
        }

        public final class a implements Runnable {
            public final SequentialDisposable i;
            public final Runnable j;

            public a(SequentialDisposable sequentialDisposable, Runnable runnable) {
                this.i = sequentialDisposable;
                this.j = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.i.replace(ExecutorWorker.this.schedule(this.j));
            }
        }

        public ExecutorWorker(Executor executor, boolean z, boolean z2) {
            this.k = executor;
            this.i = z;
            this.j = z2;
        }

        public void a() {
            MpscLinkedQueue<Runnable> mpscLinkedQueue = this.l;
            int iAddAndGet = 1;
            while (!this.m) {
                do {
                    Runnable runnablePoll = mpscLinkedQueue.poll();
                    if (runnablePoll != null) {
                        runnablePoll.run();
                    } else if (this.m) {
                        mpscLinkedQueue.clear();
                        return;
                    } else {
                        iAddAndGet = this.n.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } while (!this.m);
                mpscLinkedQueue.clear();
                return;
            }
            mpscLinkedQueue.clear();
        }

        public void b() {
            MpscLinkedQueue<Runnable> mpscLinkedQueue = this.l;
            if (this.m) {
                mpscLinkedQueue.clear();
                return;
            }
            mpscLinkedQueue.poll().run();
            if (this.m) {
                mpscLinkedQueue.clear();
            } else if (this.n.decrementAndGet() != 0) {
                this.k.execute(this);
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public void dispose() {
            if (this.m) {
                return;
            }
            this.m = true;
            this.o.dispose();
            if (this.n.getAndIncrement() == 0) {
                this.l.clear();
            }
        }

        @Override // io.reactivex.rxjava3.disposables.a
        public boolean isDisposed() {
            return this.m;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.j) {
                b();
            } else {
                a();
            }
        }

        @Override // com.oplus.aiunit.vision.fqh.c
        public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable) {
            io.reactivex.rxjava3.disposables.a booleanRunnable;
            if (this.m) {
                return EmptyDisposable.INSTANCE;
            }
            Runnable runnableX = gfh.x(runnable);
            if (this.i) {
                booleanRunnable = new InterruptibleRunnable(runnableX, this.o);
                this.o.a(booleanRunnable);
            } else {
                booleanRunnable = new BooleanRunnable(runnableX);
            }
            this.l.offer(booleanRunnable);
            if (this.n.getAndIncrement() != 0) {
                return booleanRunnable;
            }
            try {
                this.k.execute(this);
                return booleanRunnable;
            } catch (RejectedExecutionException e) {
                this.m = true;
                this.l.clear();
                gfh.u(e);
                return EmptyDisposable.INSTANCE;
            }
        }

        @Override // com.oplus.aiunit.vision.fqh.c
        public io.reactivex.rxjava3.disposables.a schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (j <= 0) {
                return schedule(runnable);
            }
            if (this.m) {
                return EmptyDisposable.INSTANCE;
            }
            SequentialDisposable sequentialDisposable = new SequentialDisposable();
            SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(new a(sequentialDisposable2, gfh.x(runnable)), this.o);
            this.o.a(scheduledRunnable);
            Executor executor = this.k;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    scheduledRunnable.setFuture(((ScheduledExecutorService) executor).schedule((Callable) scheduledRunnable, j, timeUnit));
                } catch (RejectedExecutionException e) {
                    this.m = true;
                    gfh.u(e);
                    return EmptyDisposable.INSTANCE;
                }
            } else {
                scheduledRunnable.setFuture(new kc6(ExecutorScheduler.l.scheduleDirect(scheduledRunnable, j, timeUnit)));
            }
            sequentialDisposable.replace(scheduledRunnable);
            return sequentialDisposable2;
        }
    }
}
