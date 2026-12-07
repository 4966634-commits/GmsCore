package com.oplus.aiunit.vision;

import android.os.Handler;
import java.util.concurrent.Executor;

/* loaded from: classes5.dex */
public final /* synthetic */ class xq3 implements Executor {
    public final /* synthetic */ Handler i;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.i.post(runnable);
    }
}
