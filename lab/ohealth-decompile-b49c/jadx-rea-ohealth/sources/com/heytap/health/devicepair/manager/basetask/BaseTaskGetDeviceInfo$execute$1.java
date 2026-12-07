package com.heytap.health.devicepair.manager.basetask;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.devicepair.manager.basetask.BaseTaskGetDeviceInfo", f = "BaseTaskGetDeviceInfo.kt", i = {0, 1, 1, 2, 2}, l = {43, 45, 47}, m = "execute$suspendImpl", n = {"$this", "$this", "resultData", "$this", "resultData"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class BaseTaskGetDeviceInfo$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseTaskGetDeviceInfo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTaskGetDeviceInfo$execute$1(BaseTaskGetDeviceInfo baseTaskGetDeviceInfo, Continuation<? super BaseTaskGetDeviceInfo$execute$1> continuation) {
        super(continuation);
        this.this$0 = baseTaskGetDeviceInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return BaseTaskGetDeviceInfo.r(this.this$0, this);
    }
}
