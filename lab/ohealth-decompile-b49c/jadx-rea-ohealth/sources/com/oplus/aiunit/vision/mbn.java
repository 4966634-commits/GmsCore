package com.oplus.aiunit.vision;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes2.dex */
public class mbn {
    public static mbn b = new mbn();
    public ExecutorService a = Executors.newSingleThreadExecutor();

    public static mbn a() {
        return b;
    }

    public ExecutorService b() {
        return this.a;
    }
}
