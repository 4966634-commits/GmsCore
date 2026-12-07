package com.heytap.health.devicepair.manager.task;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.task.TaskCheckSupportVersion", f = "TaskCheckSupportVersion.kt", i = {}, l = {39}, m = "execute", n = {}, s = {})
/* loaded from: classes10.dex */
public final class TaskCheckSupportVersion$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TaskCheckSupportVersion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskCheckSupportVersion$execute$1(TaskCheckSupportVersion taskCheckSupportVersion, Continuation<? super TaskCheckSupportVersion$execute$1> continuation) {
        super(continuation);
        this.this$0 = taskCheckSupportVersion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
