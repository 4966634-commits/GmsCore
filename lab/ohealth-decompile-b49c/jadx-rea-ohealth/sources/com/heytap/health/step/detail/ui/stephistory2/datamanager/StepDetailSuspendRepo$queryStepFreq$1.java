package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailSuspendRepo", f = "StepDetailSuspendRepo.kt", i = {0, 0, 0, 0}, l = {248}, m = "queryStepFreq", n = {"startDate", "endDate", "dataReadOption", "queryStartTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes11.dex */
public final class StepDetailSuspendRepo$queryStepFreq$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StepDetailSuspendRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailSuspendRepo$queryStepFreq$1(StepDetailSuspendRepo stepDetailSuspendRepo, Continuation<? super StepDetailSuspendRepo$queryStepFreq$1> continuation) {
        super(continuation);
        this.this$0 = stepDetailSuspendRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.n(null, null, this);
    }
}
