package com.heytap.health.menstrual_period.device;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.device.CycleDeviceApi", f = "CycleDeviceApi.kt", i = {0, 0}, l = {512}, m = "queryAllCycle", n = {"defaultCycleDays", "defaultPeriodDays"}, s = {"I$0", "I$1"})
/* loaded from: classes10.dex */
public final class CycleDeviceApi$queryAllCycle$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CycleDeviceApi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CycleDeviceApi$queryAllCycle$1(CycleDeviceApi cycleDeviceApi, Continuation<? super CycleDeviceApi$queryAllCycle$1> continuation) {
        super(continuation);
        this.this$0 = cycleDeviceApi;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.W(this);
    }
}
