package com.oplus.aiunit.vision;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* loaded from: classes4.dex */
public interface dwa<V> extends Future<V> {
    void addListener(Runnable runnable, Executor executor);
}
