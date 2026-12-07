package com.google.firebase.concurrent;

import androidx.annotation.GuardedBy;
import com.oplus.aiunit.vision.ise;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* loaded from: classes4.dex */
public final class SequentialExecutor implements Executor {
    public static final Logger n = Logger.getLogger(SequentialExecutor.class.getName());
    public final Executor i;

    @GuardedBy("queue")
    public final Deque<Runnable> j = new ArrayDeque();

    @GuardedBy("queue")
    public WorkerRunningState k = WorkerRunningState.IDLE;

    @GuardedBy("queue")
    public long l = 0;
    public final b m = new b(this, null);

    public enum WorkerRunningState {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    public class a implements Runnable {
        public final /* synthetic */ Runnable i;

        public a(Runnable runnable) {
            this.i = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.i.run();
        }

        public String toString() {
            return this.i.toString();
        }
    }

    public final class b implements Runnable {
        public Runnable i;

        public b() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
        
            if (r1 == false) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
        
            r1 = r1 | java.lang.Thread.interrupted();
            r2 = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
        
            r8.i.run();
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r3 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005d, code lost:
        
            com.google.firebase.concurrent.SequentialExecutor.n.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.i, (java.lang.Throwable) r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007a, code lost:
        
            r8.i = null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x007c, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
        
            return;
         */
        /* JADX WARN: Removed duplicated region for block: B:46:0x003d A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a() {
            Runnable runnable;
            boolean z = false;
            boolean zInterrupted = false;
            while (true) {
                try {
                    synchronized (SequentialExecutor.this.j) {
                        if (z) {
                            runnable = (Runnable) SequentialExecutor.this.j.poll();
                            this.i = runnable;
                            if (runnable != null) {
                            }
                        } else {
                            WorkerRunningState workerRunningState = SequentialExecutor.this.k;
                            WorkerRunningState workerRunningState2 = WorkerRunningState.RUNNING;
                            if (workerRunningState != workerRunningState2) {
                                SequentialExecutor.d(SequentialExecutor.this);
                                SequentialExecutor.this.k = workerRunningState2;
                                z = true;
                                runnable = (Runnable) SequentialExecutor.this.j.poll();
                                this.i = runnable;
                                if (runnable != null) {
                                    SequentialExecutor.this.k = WorkerRunningState.IDLE;
                                }
                            }
                        }
                    }
                    if (!zInterrupted) {
                        return;
                    }
                } finally {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                a();
            } catch (Error e) {
                synchronized (SequentialExecutor.this.j) {
                    SequentialExecutor.this.k = WorkerRunningState.IDLE;
                    throw e;
                }
            }
        }

        public String toString() {
            Runnable runnable = this.i;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + SequentialExecutor.this.k + "}";
        }

        public /* synthetic */ b(SequentialExecutor sequentialExecutor, a aVar) {
            this();
        }
    }

    public SequentialExecutor(Executor executor) {
        this.i = (Executor) ise.l(executor);
    }

    public static /* synthetic */ long d(SequentialExecutor sequentialExecutor) {
        long j = sequentialExecutor.l;
        sequentialExecutor.l = 1 + j;
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x005f  */
    @Override // java.util.concurrent.Executor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void execute(Runnable runnable) {
        WorkerRunningState workerRunningState;
        boolean z;
        ise.l(runnable);
        synchronized (this.j) {
            WorkerRunningState workerRunningState2 = this.k;
            if (workerRunningState2 != WorkerRunningState.RUNNING && workerRunningState2 != (workerRunningState = WorkerRunningState.QUEUED)) {
                long j = this.l;
                a aVar = new a(runnable);
                this.j.add(aVar);
                WorkerRunningState workerRunningState3 = WorkerRunningState.QUEUING;
                this.k = workerRunningState3;
                try {
                    this.i.execute(this.m);
                    if (this.k != workerRunningState3) {
                        return;
                    }
                    synchronized (this.j) {
                        try {
                            if (this.l == j && this.k == workerRunningState3) {
                                this.k = workerRunningState;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.j) {
                        try {
                            WorkerRunningState workerRunningState4 = this.k;
                            if (workerRunningState4 == WorkerRunningState.IDLE || workerRunningState4 == WorkerRunningState.QUEUING) {
                                z = this.j.removeLastOccurrence(aVar);
                            }
                            if (!(e instanceof RejectedExecutionException) || z) {
                                throw e;
                            }
                            return;
                        } finally {
                        }
                    }
                }
            }
            this.j.add(runnable);
        }
    }

    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.i + "}";
    }
}
