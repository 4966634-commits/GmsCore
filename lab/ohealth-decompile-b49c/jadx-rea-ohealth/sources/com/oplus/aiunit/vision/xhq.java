package com.oplus.aiunit.vision;

import android.os.Process;

/* loaded from: classes3.dex */
public final class xhq implements Runnable {
    public final Runnable i;

    public xhq(Runnable runnable, int i) {
        this.i = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(0);
        this.i.run();
    }
}
