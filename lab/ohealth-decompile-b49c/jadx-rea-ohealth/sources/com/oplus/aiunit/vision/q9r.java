package com.oplus.aiunit.vision;

import com.google.android.gms.internal.measurement.zzdn;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes3.dex */
public final class q9r implements ThreadFactory {
    public ThreadFactory i = Executors.defaultThreadFactory();

    public q9r(zzdn zzdnVar) {
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.i.newThread(runnable);
        threadNewThread.setName("ScionFrontendApi");
        return threadNewThread;
    }
}
