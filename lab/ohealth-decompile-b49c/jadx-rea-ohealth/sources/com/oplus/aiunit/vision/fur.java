package com.oplus.aiunit.vision;

import android.os.Process;
import androidx.annotation.GuardedBy;
import java.util.concurrent.BlockingQueue;

/* loaded from: classes3.dex */
public final class fur extends Thread {
    public final Object i;
    public final BlockingQueue<com.google.android.gms.measurement.internal.f<?>> j;

    @GuardedBy("threadLifeCycleLock")
    public boolean k = false;
    public final /* synthetic */ ntr l;

    public fur(ntr ntrVar, String str, BlockingQueue<com.google.android.gms.measurement.internal.f<?>> blockingQueue) {
        this.l = ntrVar;
        ise.l(str);
        ise.l(blockingQueue);
        this.i = new Object();
        this.j = blockingQueue;
        setName(str);
    }

    public final void a() {
        synchronized (this.i) {
            this.i.notifyAll();
        }
    }

    public final void b(InterruptedException interruptedException) {
        this.l.zzj().G().b(getName() + " was interrupted", interruptedException);
    }

    public final void c() {
        synchronized (this.l.i) {
            try {
                if (!this.k) {
                    this.l.j.release();
                    this.l.i.notifyAll();
                    if (this == this.l.c) {
                        this.l.c = null;
                    } else if (this == this.l.d) {
                        this.l.d = null;
                    } else {
                        this.l.zzj().B().a("Current scheduler thread is neither worker nor network");
                    }
                    this.k = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws InterruptedException {
        boolean z = false;
        while (!z) {
            try {
                this.l.j.acquire();
                z = true;
            } catch (InterruptedException e) {
                b(e);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                com.google.android.gms.measurement.internal.f<?> fVarPoll = this.j.poll();
                if (fVarPoll != null) {
                    Process.setThreadPriority(fVarPoll.j ? threadPriority : 10);
                    fVarPoll.run();
                } else {
                    synchronized (this.i) {
                        if (this.j.peek() == null && !this.l.k) {
                            try {
                                this.i.wait(30000L);
                            } catch (InterruptedException e2) {
                                b(e2);
                            }
                        }
                    }
                    synchronized (this.l.i) {
                        if (this.j.peek() == null) {
                            c();
                            c();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            c();
            throw th;
        }
    }
}
