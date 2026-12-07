package com.heytap.sports.record.list.vm;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.list.vm.SportRecordListViewModel", f = "SportRecordListViewModel.kt", i = {0, 0, 1, 1, 1, 1}, l = {FitnessProto$FitnessCmdId.CMD_MCU_DOUBLE_CLICK_VOICE_BROADCAST_VALUE, 218}, m = "loadSportStatData", n = {"sportMode", "requestType", "allStatValue", "stat", "sportMode", "requestType"}, s = {"I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
/* loaded from: classes7.dex */
public final class SportRecordListViewModel$loadSportStatData$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportRecordListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordListViewModel$loadSportStatData$1(SportRecordListViewModel sportRecordListViewModel, Continuation<? super SportRecordListViewModel$loadSportStatData$1> continuation) {
        super(continuation);
        this.this$0 = sportRecordListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.I(0, this);
    }
}
