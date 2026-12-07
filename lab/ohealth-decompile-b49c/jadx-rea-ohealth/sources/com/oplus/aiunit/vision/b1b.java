package com.oplus.aiunit.vision;

import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes12.dex */
public final class b1b implements Runnable {
    public static final Logger j = Logger.getLogger(b1b.class.getName());
    public final Runnable i;

    public b1b(Runnable runnable) {
        this.i = (Runnable) jse.t(runnable, "task");
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.i.run();
        } catch (Throwable th) {
            j.log(Level.SEVERE, "Exception while executing runnable " + this.i, th);
            fcn.f(th);
            throw new AssertionError(th);
        }
    }

    public String toString() {
        return "LogExceptionRunnable(" + this.i + ")";
    }
}
