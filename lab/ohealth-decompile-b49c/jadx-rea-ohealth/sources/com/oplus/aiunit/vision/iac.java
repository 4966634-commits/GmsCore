package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class iac extends upq {
    public static final ThreadLocal j = new ThreadLocal();
    public final ThreadPoolExecutor i;

    public iac() {
        final ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.oplus.aiunit.vision.x1s
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                return threadFactoryDefaultThreadFactory.newThread(new Runnable() { // from class: com.oplus.aiunit.vision.d7s
                    @Override // java.lang.Runnable
                    public final void run() {
                        iac.C(runnable);
                    }
                });
            }
        });
        this.i = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static /* synthetic */ void C(Runnable runnable) {
        j.set(new ArrayDeque());
        runnable.run();
    }

    public static void S(Deque deque, Runnable runnable) {
        ise.l(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull final Runnable runnable) {
        Deque deque = (Deque) j.get();
        if (deque == null || deque.size() > 1) {
            this.i.execute(new Runnable() { // from class: com.oplus.aiunit.vision.dxr
                @Override // java.lang.Runnable
                public final void run() {
                    iac.S((Deque) iac.j.get(), runnable);
                }
            });
        } else {
            S(deque, runnable);
        }
    }

    @Override // com.oplus.aiunit.vision.o5t
    @NonNull
    public final /* synthetic */ Object h() {
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.upq
    @NonNull
    public final ExecutorService v() {
        return this.i;
    }
}
