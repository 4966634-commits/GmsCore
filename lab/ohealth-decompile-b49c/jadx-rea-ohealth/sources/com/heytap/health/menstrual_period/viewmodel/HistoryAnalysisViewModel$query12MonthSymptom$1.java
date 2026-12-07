package com.heytap.health.menstrual_period.viewmodel;

import com.alibaba.fastjson.asm.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.viewmodel.HistoryAnalysisViewModel", f = "HistoryAnalysisViewModel.kt", i = {0, 0}, l = {Opcodes.IFNE}, m = "query12MonthSymptom", n = {"startTime", "endTime"}, s = {"J$0", "J$1"})
/* loaded from: classes10.dex */
public final class HistoryAnalysisViewModel$query12MonthSymptom$1 extends ContinuationImpl {
    long J$0;
    long J$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HistoryAnalysisViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryAnalysisViewModel$query12MonthSymptom$1(HistoryAnalysisViewModel historyAnalysisViewModel, Continuation<? super HistoryAnalysisViewModel$query12MonthSymptom$1> continuation) {
        super(continuation);
        this.this$0 = historyAnalysisViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.R(this);
    }
}
