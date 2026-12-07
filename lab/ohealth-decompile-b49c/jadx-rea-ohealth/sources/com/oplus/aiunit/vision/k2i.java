package com.oplus.aiunit.vision;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class k2i implements Executor, Runnable {
    public static final Logger l = Logger.getLogger(k2i.class.getName());
    public static final b m = c();
    public Executor i;
    public final Queue<Runnable> j = new ConcurrentLinkedQueue();
    public volatile int k = 0;

    public static abstract class b {
        public b() {
        }

        public abstract boolean a(k2i k2iVar, int i, int i2);

        public abstract void b(k2i k2iVar, int i);
    }

    public static final class c extends b {
        public final AtomicIntegerFieldUpdater<k2i> a;

        @Override // com.oplus.aiunit.vision.k2i.b
        public boolean a(k2i k2iVar, int i, int i2) {
            return this.a.compareAndSet(k2iVar, i, i2);
        }

        @Override // com.oplus.aiunit.vision.k2i.b
        public void b(k2i k2iVar, int i) {
            this.a.set(k2iVar, i);
        }

        public c(AtomicIntegerFieldUpdater<k2i> atomicIntegerFieldUpdater) {
            super();
            this.a = atomicIntegerFieldUpdater;
        }
    }

    public static final class d extends b {
        public d() {
            super();
        }

        @Override // com.oplus.aiunit.vision.k2i.b
        public boolean a(k2i k2iVar, int i, int i2) {
            synchronized (k2iVar) {
                try {
                    if (k2iVar.k != i) {
                        return false;
                    }
                    k2iVar.k = i2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.oplus.aiunit.vision.k2i.b
        public void b(k2i k2iVar, int i) {
            synchronized (k2iVar) {
                k2iVar.k = i;
            }
        }
    }

    public k2i(Executor executor) {
        jse.t(executor, "'executor' must not be null.");
        this.i = executor;
    }

    public static b c() {
        try {
            return new c(AtomicIntegerFieldUpdater.newUpdater(k2i.class, "k"));
        } catch (Throwable th) {
            l.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th);
            return new d();
        }
    }

    public final void d(Runnable runnable) {
        if (m.a(this, 0, -1)) {
            try {
                this.i.execute(this);
            } catch (Throwable th) {
                if (runnable != null) {
                    this.j.remove(runnable);
                }
                m.b(this, 0);
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.j.add((Runnable) jse.t(runnable, "'r' must not be null."));
        d(runnable);
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnablePoll;
        try {
            Executor executor = this.i;
            while (executor == this.i && (runnablePoll = this.j.poll()) != null) {
                try {
                    runnablePoll.run();
                } catch (RuntimeException e) {
                    l.log(Level.SEVERE, "Exception while executing runnable " + runnablePoll, (Throwable) e);
                }
            }
            m.b(this, 0);
            if (this.j.isEmpty()) {
                return;
            }
            d(null);
        } catch (Throwable th) {
            m.b(this, 0);
            throw th;
        }
    }
}
