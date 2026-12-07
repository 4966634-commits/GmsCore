package com.heytap.health.devicepair.manager.task.iwatch;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.task.iwatch.TaskIWatchConnectDevice", f = "TaskIWatchConnectDevice.kt", i = {0}, l = {20}, m = "execute", n = {"pairConnectHelper"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class TaskIWatchConnectDevice$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TaskIWatchConnectDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskIWatchConnectDevice$execute$1(TaskIWatchConnectDevice taskIWatchConnectDevice, Continuation<? super TaskIWatchConnectDevice$execute$1> continuation) {
        super(continuation);
        this.this$0 = taskIWatchConnectDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
