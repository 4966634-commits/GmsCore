package com.heytap.health.menstrual_period.service;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.service.MenstrualServiceImpl", f = "MenstrualServiceImpl.kt", i = {0, 0, 0, 0}, l = {287}, m = "calculatePhaseDays", n = {"startTime", "endTime", "defaultCycleDays", "defaultPeriodDays"}, s = {"J$0", "J$1", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class MenstrualServiceImpl$calculatePhaseDays$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MenstrualServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenstrualServiceImpl$calculatePhaseDays$1(MenstrualServiceImpl menstrualServiceImpl, Continuation<? super MenstrualServiceImpl$calculatePhaseDays$1> continuation) {
        super(continuation);
        this.this$0 = menstrualServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.G0(0L, 0L, this);
    }
}
