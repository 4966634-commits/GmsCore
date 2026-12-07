package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* loaded from: classes3.dex */
public class opc implements ThreadFactory {
    public final String i;
    public final ThreadFactory j = Executors.defaultThreadFactory();

    public opc(@NonNull String str) {
        ise.m(str, "Name must not be null");
        this.i = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread threadNewThread = this.j.newThread(new xhq(runnable, 0));
        threadNewThread.setName(this.i);
        return threadNewThread;
    }
}
