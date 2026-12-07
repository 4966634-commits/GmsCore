package com.heytap.health.devicepair.manager.task;

import com.heytap.accessory.pair.seeker.IDeviceEvent;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.task.TaskGetParentalControlStatus", f = "TaskGetParentalControlStatus.kt", i = {0, 0, 0}, l = {34}, m = "execute", n = {IDeviceEvent.FLAG_MAC, "deviceInfoByMac", "$i$a$-runCatching-TaskGetParentalControlStatus$execute$2"}, s = {"L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class TaskGetParentalControlStatus$execute$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TaskGetParentalControlStatus this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskGetParentalControlStatus$execute$1(TaskGetParentalControlStatus taskGetParentalControlStatus, Continuation<? super TaskGetParentalControlStatus$execute$1> continuation) {
        super(continuation);
        this.this$0 = taskGetParentalControlStatus;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}
