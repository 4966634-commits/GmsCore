package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public class obn {
    public static final int a = Runtime.getRuntime().availableProcessors();

    public static final class a {
        public static final int a;
        public static final Executor b;

        static {
            int i = obn.a + 1;
            a = i;
            b = new dh5(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ch5("ThreadPool.WorkExecutor"));
        }
    }

    public static void b(@NonNull Runnable runnable) {
        a.b.execute(runnable);
    }
}
