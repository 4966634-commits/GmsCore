package com.heytap.health.step.detail.ui.stephistory2.view;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.view.StepRecycleAttrHelper", f = "StepRecycleAttrHelper.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {308, 311}, m = "refreshWeekStatView", n = {"beforeStartDate", "beforeEndDate", "startDate", "endDate", "beforeData", "afterData", "beforeStartDate", "beforeEndDate", "startDate", "endDate", "beforeData", "afterData"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes11.dex */
public final class StepRecycleAttrHelper$refreshWeekStatView$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ StepRecycleAttrHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepRecycleAttrHelper$refreshWeekStatView$1(StepRecycleAttrHelper stepRecycleAttrHelper, Continuation<? super StepRecycleAttrHelper$refreshWeekStatView$1> continuation) {
        super(continuation);
        this.this$0 = stepRecycleAttrHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.t(null, null, null, null, null, null, this);
    }
}
