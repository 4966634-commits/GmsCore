package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes8.dex */
public final class nz8 implements Runnable {
    public final String i;
    public final int j;
    public final Runnable k;

    public nz8(@NonNull String str, @NonNull Runnable runnable) {
        this(str, 5, runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        int priority = threadCurrentThread.getPriority();
        threadCurrentThread.setName(this.i);
        threadCurrentThread.setPriority(this.j);
        this.k.run();
        if (lmm.b) {
            threadCurrentThread.setName(name);
            threadCurrentThread.setPriority(priority);
        }
    }

    public nz8(String str, int i, @NonNull Runnable runnable) {
        lse.c(runnable, "Runnable must be not null");
        this.k = runnable;
        lse.c(str, "Thread name must be not null");
        this.i = str;
        lse.a(i >= 1, "Thread priority (%s) must be >= %s", i, 1);
        lse.a(i <= 10, "Thread priority (%s) must be <= %s", i, 10);
        this.j = i;
    }
}
