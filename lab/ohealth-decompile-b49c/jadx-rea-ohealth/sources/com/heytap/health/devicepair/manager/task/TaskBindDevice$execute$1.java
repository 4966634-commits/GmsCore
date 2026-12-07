package com.heytap.health.devicepair.manager.task;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.task.TaskBindDevice", f = "TaskBindDevice.kt", i = {1, 1}, l = {43, 50}, m = "execute", n = {"resultData", "$i$a$-runCatching-TaskBindDevice$execute$4"}, s = {"L$0", "I$0"})
/* loaded from: classes10.dex */
public final class TaskBindDevice$execute$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TaskBindDevice this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskBindDevice$execute$1(TaskBindDevice taskBindDevice, Continuation<? super TaskBindDevice$execute$1> continuation) {
        super(continuation);
        this.this$0 = taskBindDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
