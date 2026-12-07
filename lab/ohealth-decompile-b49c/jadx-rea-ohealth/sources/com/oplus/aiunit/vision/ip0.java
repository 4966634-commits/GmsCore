package com.oplus.aiunit.vision;

import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public class ip0 implements dc6 {
    public final ExecutorService i;

    public class a implements ThreadFactory {
        public final /* synthetic */ String i;

        public a(String str) {
            this.i = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.i);
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> implements Callable<T> {
        public final /* synthetic */ tp0 i;

        public b(tp0 tp0Var) {
            this.i = tp0Var;
        }

        @Override // java.util.concurrent.Callable
        public T call() throws Exception {
            return (T) this.i.call();
        }
    }

    public ip0(int i, String str) {
        this.i = Executors.newFixedThreadPool(i, new a(str));
    }

    public <T> qp0<T> b(tp0<T> tp0Var) {
        if (this.i.isShutdown()) {
            throw new GdxRuntimeException("Cannot run tasks on an executor that has been shutdown (disposed)");
        }
        return new qp0<>(this.i.submit(new b(tp0Var)));
    }

    @Override // com.oplus.aiunit.vision.dc6
    public void dispose() throws InterruptedException {
        this.i.shutdown();
        try {
            this.i.awaitTermination(Long.MAX_VALUE, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            throw new GdxRuntimeException("Couldn't shutdown loading thread", e);
        }
    }
}
