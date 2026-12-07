package com.oplus.aiunit.vision;

import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public final /* synthetic */ class gs7 implements Executor {
    public static final Executor i = new gs7();

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
