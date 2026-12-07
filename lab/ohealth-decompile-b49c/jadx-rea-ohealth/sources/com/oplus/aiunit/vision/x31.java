package com.oplus.aiunit.vision;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public interface x31 {
    public static final AtomicInteger O = new AtomicInteger(Integer.MIN_VALUE);

    default void reportAppStartDeep() {
        AtomicInteger atomicInteger = O;
        if (atomicInteger.get() != Integer.MIN_VALUE) {
            atomicInteger.set(Integer.MIN_VALUE);
        }
    }
}
