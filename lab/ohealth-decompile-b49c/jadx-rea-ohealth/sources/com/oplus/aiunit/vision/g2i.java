package com.oplus.aiunit.vision;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public class g2i implements Executor {
    public static final Logger k = Logger.getLogger(g2i.class.getName());
    public boolean i;
    public ArrayDeque<Runnable> j;

    public final void a() {
        while (true) {
            Runnable runnablePoll = this.j.poll();
            if (runnablePoll == null) {
                return;
            }
            try {
                runnablePoll.run();
            } catch (Throwable th) {
                k.log(Level.SEVERE, "Exception while executing runnable " + runnablePoll, th);
            }
        }
    }

    public final void b(Runnable runnable) {
        if (this.j == null) {
            this.j = new ArrayDeque<>(4);
        }
        this.j.add(runnable);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        jse.t(runnable, "'task' must not be null.");
        if (this.i) {
            b(runnable);
            return;
        }
        this.i = true;
        try {
            runnable.run();
        } catch (Throwable th) {
            try {
                k.log(Level.SEVERE, "Exception while executing runnable " + runnable, th);
                if (this.j != null) {
                }
            } finally {
                if (this.j != null) {
                    a();
                }
                this.i = false;
            }
        }
    }
}
