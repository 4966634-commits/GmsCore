package com.heytap.health.devicepair.manager.task;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.task.TaskReportDeviceInfo", f = "TaskReportDeviceInfo.kt", i = {0}, l = {46}, m = "execute", n = {"resultData"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class TaskReportDeviceInfo$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TaskReportDeviceInfo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskReportDeviceInfo$execute$1(TaskReportDeviceInfo taskReportDeviceInfo, Continuation<? super TaskReportDeviceInfo$execute$1> continuation) {
        super(continuation);
        this.this$0 = taskReportDeviceInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
