package com.oplus.aisubsystem.sdk.common.tasks;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$MainThreadExecutor;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
final class TaskExecutors$mainThreadExecutor$2 extends Lambda implements Function0<TaskExecutors$MainThreadExecutor> {
    public static final TaskExecutors$mainThreadExecutor$2 INSTANCE = new TaskExecutors$mainThreadExecutor$2();

    public TaskExecutors$mainThreadExecutor$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.oplus.aisubsystem.sdk.common.tasks.TaskExecutors$MainThreadExecutor] */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final TaskExecutors$MainThreadExecutor invoke() {
        return new Executor() { // from class: com.oplus.aisubsystem.sdk.common.tasks.TaskExecutors$MainThreadExecutor

            @NotNull
            public final Lazy i = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<Handler>() { // from class: com.oplus.aisubsystem.sdk.common.tasks.TaskExecutors$MainThreadExecutor$handler$2
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final Handler invoke() {
                    return new Handler(Looper.getMainLooper());
                }
            });

            @Override // java.util.concurrent.Executor
            public void execute(@Nullable Runnable command) {
                if (command != null) {
                    ((Handler) this.i.getValue()).post(command);
                }
            }
        };
    }
}
