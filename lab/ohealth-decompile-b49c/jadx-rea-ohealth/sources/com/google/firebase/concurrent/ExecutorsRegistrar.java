package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.oplus.aiunit.vision.c5f;
import com.oplus.aiunit.vision.dj5;
import com.oplus.aiunit.vision.hm3;
import com.oplus.aiunit.vision.lyn;
import com.oplus.aiunit.vision.mua;
import com.oplus.aiunit.vision.qsa;
import com.oplus.aiunit.vision.rz0;
import com.oplus.aiunit.vision.sf4;
import com.oplus.aiunit.vision.tl3;
import com.oplus.aiunit.vision.vo1;
import com.oplus.aiunit.vision.w2f;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

@SuppressLint({"ThreadPoolCreation"})
/* loaded from: classes4.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final qsa<ScheduledExecutorService> a = new qsa<>(new w2f() { // from class: com.oplus.aiunit.vision.r27
        @Override // com.oplus.aiunit.vision.w2f
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.k("Firebase Background", 10, ExecutorsRegistrar.i())));
        }
    });
    public static final qsa<ScheduledExecutorService> b = new qsa<>(new w2f() { // from class: com.oplus.aiunit.vision.s27
        @Override // com.oplus.aiunit.vision.w2f
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.k("Firebase Lite", 0, ExecutorsRegistrar.l())));
        }
    });
    public static final qsa<ScheduledExecutorService> c = new qsa<>(new w2f() { // from class: com.oplus.aiunit.vision.t27
        @Override // com.oplus.aiunit.vision.w2f
        public final Object get() {
            return ExecutorsRegistrar.m(Executors.newCachedThreadPool(ExecutorsRegistrar.j("Firebase Blocking", 11)));
        }
    });
    public static final qsa<ScheduledExecutorService> d = new qsa<>(new w2f() { // from class: com.oplus.aiunit.vision.u27
        @Override // com.oplus.aiunit.vision.w2f
        public final Object get() {
            return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.j("Firebase Scheduler", 0));
        }
    });

    public static StrictMode.ThreadPolicy i() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        builderDetectNetwork.detectResourceMismatches();
        builderDetectNetwork.detectUnbufferedIo();
        return builderDetectNetwork.penaltyLog().build();
    }

    public static ThreadFactory j(String str, int i) {
        return new sf4(str, i, null);
    }

    public static ThreadFactory k(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return new sf4(str, i, threadPolicy);
    }

    public static StrictMode.ThreadPolicy l() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    public static ScheduledExecutorService m(ExecutorService executorService) {
        return new dj5(executorService, d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<tl3<?>> getComponents() {
        return Arrays.asList(tl3.d(c5f.a(rz0.class, ScheduledExecutorService.class), c5f.a(rz0.class, ExecutorService.class), c5f.a(rz0.class, Executor.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.v27
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return ExecutorsRegistrar.a.get();
            }
        }).d(), tl3.d(c5f.a(vo1.class, ScheduledExecutorService.class), c5f.a(vo1.class, ExecutorService.class), c5f.a(vo1.class, Executor.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.w27
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return ExecutorsRegistrar.c.get();
            }
        }).d(), tl3.d(c5f.a(mua.class, ScheduledExecutorService.class), c5f.a(mua.class, ExecutorService.class), c5f.a(mua.class, Executor.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.x27
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return ExecutorsRegistrar.b.get();
            }
        }).d(), tl3.c(c5f.a(lyn.class, Executor.class)).f(new hm3() { // from class: com.oplus.aiunit.vision.y27
            @Override // com.oplus.aiunit.vision.hm3
            public final Object a(cm3 cm3Var) {
                return UiExecutor.INSTANCE;
            }
        }).d());
    }
}
