package com.heytap.health.menstrual_period.device;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.device.CycleDeviceApi", f = "CycleDeviceApi.kt", i = {1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4}, l = {187, 192, 193, 205, 206}, m = "askDeviceCycleData", n = {"it", "cycle", "$i$a$-let-CycleDeviceApi$askDeviceCycleData$2", "insertResult", "it", "cycle", "$i$a$-let-CycleDeviceApi$askDeviceCycleData$2", "insertResult", "it", "cycle", "$i$a$-let-CycleDeviceApi$askDeviceCycleData$2", "insertResult", "it", "cycle", "$i$a$-let-CycleDeviceApi$askDeviceCycleData$2", "insertResult"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class CycleDeviceApi$askDeviceCycleData$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CycleDeviceApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleDeviceApi$askDeviceCycleData$1(CycleDeviceApi cycleDeviceApi, Continuation<? super CycleDeviceApi$askDeviceCycleData$1> continuation) {
        super(continuation);
        this.this$0 = cycleDeviceApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.u(this);
    }
}
