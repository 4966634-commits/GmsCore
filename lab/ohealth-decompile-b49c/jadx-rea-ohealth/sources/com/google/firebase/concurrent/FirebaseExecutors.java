package com.google.firebase.concurrent;

import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class FirebaseExecutors {

    public enum DirectExecutor implements Executor {
        INSTANCE;

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    }

    public static Executor a(Executor executor) {
        return new SequentialExecutor(executor);
    }
}
