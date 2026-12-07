package com.heytap.health.menstrual_period.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel", f = "HistoryAnalysisViewModel.kt", i = {0, 0}, l = {76}, m = "queryAllCycleData", n = {"defaultCycleDays", "defaultPeriodDays"}, s = {"I$0", "I$1"})
/* loaded from: classes10.dex */
public final class HistoryAnalysisViewModel$queryAllCycleData$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HistoryAnalysisViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryAnalysisViewModel$queryAllCycleData$1(HistoryAnalysisViewModel historyAnalysisViewModel, Continuation<? super HistoryAnalysisViewModel$queryAllCycleData$1> continuation) {
        super(continuation);
        this.this$0 = historyAnalysisViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.S(this);
    }
}
