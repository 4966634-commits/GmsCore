package com.oplus.aiunit.vision;

import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public class voh implements Executor {
    public final Executor i;

    public static class a implements Runnable {
        public final Runnable i;

        public a(Runnable runnable) {
            this.i = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.i.run();
            } catch (Exception e) {
                x2b.c("Executor", "Background execution failure.", e);
            }
        }
    }

    public voh(Executor executor) {
        this.i = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.i.execute(new a(runnable));
    }
}
