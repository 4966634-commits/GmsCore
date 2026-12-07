package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes3.dex */
public class i3d implements ThreadFactory {
    public final String i;
    public final AtomicInteger j = new AtomicInteger();
    public final ThreadFactory k = Executors.defaultThreadFactory();

    public i3d(@NonNull String str) {
        ise.m(str, "Name must not be null");
        this.i = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread threadNewThread = this.k.newThread(new xhq(runnable, 0));
        int andIncrement = this.j.getAndIncrement();
        int length = String.valueOf(andIncrement).length();
        String str = this.i;
        StringBuilder sb = new StringBuilder(str.length() + 1 + length + 1);
        sb.append(str);
        sb.append("[");
        sb.append(andIncrement);
        sb.append("]");
        threadNewThread.setName(sb.toString());
        return threadNewThread;
    }
}
