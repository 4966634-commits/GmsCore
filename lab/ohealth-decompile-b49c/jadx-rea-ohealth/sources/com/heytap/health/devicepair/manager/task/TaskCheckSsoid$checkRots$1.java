package com.heytap.health.devicepair.manager.task;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.task.TaskCheckSsoid", f = "TaskCheckSsoid.kt", i = {}, l = {120}, m = "checkRots", n = {}, s = {})
/* loaded from: classes10.dex */
public final class TaskCheckSsoid$checkRots$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TaskCheckSsoid this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskCheckSsoid$checkRots$1(TaskCheckSsoid taskCheckSsoid, Continuation<? super TaskCheckSsoid$checkRots$1> continuation) {
        super(continuation);
        this.this$0 = taskCheckSsoid;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.t(this);
    }
}
