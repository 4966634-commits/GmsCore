package com.heytap.health.devicepair.manager.task;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.task.TaskConnectDevice", f = "TaskConnectDevice.kt", i = {0}, l = {177}, m = "requestBind", n = {"$i$a$-runCatching-TaskConnectDevice$requestBind$rsp$1"}, s = {"I$0"})
/* loaded from: classes10.dex */
public final class TaskConnectDevice$requestBind$1 extends ContinuationImpl {
    int I$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TaskConnectDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskConnectDevice$requestBind$1(TaskConnectDevice taskConnectDevice, Continuation<? super TaskConnectDevice$requestBind$1> continuation) {
        super(continuation);
        this.this$0 = taskConnectDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.R(this);
    }
}
