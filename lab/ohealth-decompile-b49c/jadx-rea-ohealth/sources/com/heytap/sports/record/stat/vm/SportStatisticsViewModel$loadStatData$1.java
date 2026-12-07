package com.heytap.sports.record.stat.vm;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.stat.vm.SportStatisticsViewModel", f = "SportStatisticsViewModel.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {182, 201}, m = "loadStatData", n = {"pageType", "startEndTime", "lastTimeStartEndTime", "readConfig", "sportType", "groupBy", "pageType", "startEndTime", "lastTimeStartEndTime", "readConfig", "result", "lastResult", "sportType", "groupBy", "lastGroupBy"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2"})
/* loaded from: classes7.dex */
public final class SportStatisticsViewModel$loadStatData$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportStatisticsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportStatisticsViewModel$loadStatData$1(SportStatisticsViewModel sportStatisticsViewModel, Continuation<? super SportStatisticsViewModel$loadStatData$1> continuation) {
        super(continuation);
        this.this$0 = sportStatisticsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.H(null, 0, null, null, this);
    }
}
