package com.heytap.health.devicepair.manager.task.iwatch;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.task.iwatch.TaskIWatchGetDeviceInfo", f = "TaskIWatchGetDeviceInfo.kt", i = {0, 0}, l = {24}, m = "getDeviceInfoByDevice", n = {"number", "$i$a$-runCatching-TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$2"}, s = {"L$0", "I$0"})
/* loaded from: classes10.dex */
public final class TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TaskIWatchGetDeviceInfo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$1(TaskIWatchGetDeviceInfo taskIWatchGetDeviceInfo, Continuation<? super TaskIWatchGetDeviceInfo$getDeviceInfoByDevice$1> continuation) {
        super(continuation);
        this.this$0 = taskIWatchGetDeviceInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.u(null, this);
    }
}
