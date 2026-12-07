package com.oplus.aisubsystem.sdk.common.tasks;

import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$BackgroundExecutor;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
final class TaskExecutors$backgroundExecutor$2 extends Lambda implements Function0<TaskExecutors$BackgroundExecutor> {
    public static final TaskExecutors$backgroundExecutor$2 INSTANCE = new TaskExecutors$backgroundExecutor$2();

    public TaskExecutors$backgroundExecutor$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.aisubsystem.sdk.common.tasks.TaskExecutors$BackgroundExecutor] */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final TaskExecutors$BackgroundExecutor invoke() {
        return new Executor() { // from class: com.oplus.aisubsystem.sdk.common.tasks.TaskExecutors$BackgroundExecutor

            @NotNull
            public final Lazy i = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ThreadPoolExecutor>() { // from class: com.oplus.aisubsystem.sdk.common.tasks.TaskExecutors$BackgroundExecutor$executor$2
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final ThreadPoolExecutor invoke() {
                    return new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadPoolExecutor.DiscardPolicy());
                }
            });

            @Override // java.util.concurrent.Executor
            public void execute(@Nullable Runnable command) {
                if (command != null) {
                    ((ThreadPoolExecutor) this.i.getValue()).execute(command);
                }
            }
        };
    }
}
