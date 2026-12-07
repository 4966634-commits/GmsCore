package com.heytap.sports.record.stat.vm;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.stat.vm.SportStatisticsViewModel", f = "SportStatisticsViewModel.kt", i = {0, 0}, l = {339}, m = "loadEachMonthStatData", n = {"startEndTime", "sportType"}, s = {"L$0", "I$0"})
/* loaded from: classes7.dex */
public final class SportStatisticsViewModel$loadEachMonthStatData$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportStatisticsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportStatisticsViewModel$loadEachMonthStatData$1(SportStatisticsViewModel sportStatisticsViewModel, Continuation<? super SportStatisticsViewModel$loadEachMonthStatData$1> continuation) {
        super(continuation);
        this.this$0 = sportStatisticsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.D(0, null, this);
    }
}
