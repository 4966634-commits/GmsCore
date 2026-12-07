package com.oplus.aiunit.vision;

import android.os.Process;

/* loaded from: classes4.dex */
public abstract class tz0 implements Runnable {
    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(10);
        a();
    }
}
