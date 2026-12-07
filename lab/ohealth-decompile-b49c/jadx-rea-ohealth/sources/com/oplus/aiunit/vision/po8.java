package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public class po8 implements Executor {
    public final Handler i;

    public po8(@NonNull Looper looper) {
        this.i = new flr(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.i.post(runnable);
    }
}
