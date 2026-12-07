package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@SourceDebugExtension({"SMAP\nWorkerPoolTaskExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerPoolTaskExecutor.kt\ncom/oplus/aiunit/aikit/base/plugin/utils/pipelining/WorkerPoolTaskExecutor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n1#2:232\n1253#3,4:233\n*S KotlinDebug\n*F\n+ 1 WorkerPoolTaskExecutor.kt\ncom/oplus/aiunit/aikit/base/plugin/utils/pipelining/WorkerPoolTaskExecutor\n*L\n34#1:233,4\n*E\n"})
/* loaded from: classes7.dex */
public final class WorkerPoolTaskExecutor implements AutoCloseable {

    @NotNull
    public static final a Companion = new a(null);

    @NotNull
    public final AtomicBoolean i;

    @NotNull
    public final ExecutorService j;

    @NotNull
    public final Map<String, b> k;

    public static final class Worker implements Runnable {

        @NotNull
        public com.oplus.aiunit.aikit.base.plugin.utils.pipelining.a i;

        @NotNull
        public final b j;

        @NotNull
        public final WeakReference<WorkerPoolTaskExecutor> k;

        public Worker(@NotNull com.oplus.aiunit.aikit.base.plugin.utils.pipelining.a runningTask, @NotNull b poolContext, @NotNull WeakReference<WorkerPoolTaskExecutor> taskExecutor) {
            Intrinsics.checkNotNullParameter(runningTask, "runningTask");
            Intrinsics.checkNotNullParameter(poolContext, "poolContext");
            Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
            this.i = runningTask;
            this.j = poolContext;
            this.k = taskExecutor;
        }

        public final boolean f() {
            AtomicBoolean atomicBoolean;
            WorkerPoolTaskExecutor workerPoolTaskExecutor = this.k.get();
            return (workerPoolTaskExecutor == null || (atomicBoolean = workerPoolTaskExecutor.i) == null || atomicBoolean.getAcquire()) ? false : true;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            BuildersKt__BuildersKt.runBlocking$default(null, new WorkerPoolTaskExecutor$Worker$run$1(this, null), 1, null);
        }
    }

    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b {

        @NotNull
        public final Object a;

        @NotNull
        public final AtomicInteger b;

        @NotNull
        public final PriorityBlockingQueue<com.oplus.aiunit.aikit.base.plugin.utils.pipelining.a> c;

        public final void a() {
            synchronized (this.a) {
                this.b.decrementAndGet();
            }
        }

        public final boolean b() {
            this.b.getAcquire();
            throw null;
        }

        public final void c(@NotNull com.oplus.aiunit.aikit.base.plugin.utils.pipelining.a runningTask) {
            Intrinsics.checkNotNullParameter(runningTask, "runningTask");
            this.c.offer(runningTask);
        }

        @Nullable
        public final com.oplus.aiunit.aikit.base.plugin.utils.pipelining.a d() {
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.a aVarPoll = this.c.poll();
            if (aVarPoll == null) {
                a();
            }
            return aVarPoll;
        }

        public final boolean e() {
            boolean z;
            synchronized (this.a) {
                if (b()) {
                    z = false;
                } else {
                    this.b.incrementAndGet();
                    z = true;
                }
            }
            return z;
        }
    }

    public final void B(com.oplus.aiunit.aikit.base.plugin.utils.pipelining.a aVar) {
        com.oplus.aiunit.aikit.base.plugin.utils.pipelining.a aVarD;
        if (this.i.getAcquire()) {
            return;
        }
        b bVar = this.k.get(aVar.c().a());
        if (bVar == null) {
            return;
        }
        bVar.c(aVar);
        if (bVar.b() || !bVar.e() || (aVarD = bVar.d()) == null) {
            return;
        }
        this.j.execute(new Worker(aVarD, bVar, new WeakReference(this)));
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.i.compareAndSet(false, true)) {
            this.j.shutdown();
        }
    }
}
