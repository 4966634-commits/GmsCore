package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public class sf8 {
    public static final AtomicInteger a = new AtomicInteger(0);

    public static int a() {
        return a.getAndIncrement();
    }
}
