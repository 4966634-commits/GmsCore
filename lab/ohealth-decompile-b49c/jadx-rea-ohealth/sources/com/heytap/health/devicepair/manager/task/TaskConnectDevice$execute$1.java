package com.heytap.health.devicepair.manager.task;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.task.TaskConnectDevice", f = "TaskConnectDevice.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {89, 92, 97, 118, 129}, m = "execute", n = {"compatModel$delegate", "resultData", "uiResult", "scanCode", "compatModel$delegate", "resultData", "uiResult", "scanCode", "compatModel$delegate", "resultData", "uiResult", "scanCode", "compatModel$delegate", "resultData", "scanCode", "compatModel$delegate", "resultData", "scanCode"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class TaskConnectDevice$execute$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TaskConnectDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskConnectDevice$execute$1(TaskConnectDevice taskConnectDevice, Continuation<? super TaskConnectDevice$execute$1> continuation) {
        super(continuation);
        this.this$0 = taskConnectDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
