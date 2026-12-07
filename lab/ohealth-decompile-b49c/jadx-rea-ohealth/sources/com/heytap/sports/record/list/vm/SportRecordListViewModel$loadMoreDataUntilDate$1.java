package com.heytap.sports.record.list.vm;

import com.alibaba.fastjson.asm.Opcodes;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.list.vm.SportRecordListViewModel", f = "SportRecordListViewModel.kt", i = {0, 0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {FitnessProto$FitnessCmdId.CMD_MENSTRUAL_SYMPTOM_MODIFIED_ASK_VALUE, 142, Opcodes.IFNE}, m = "loadMoreDataUntilDate", n = {"sportMode", "dateTime", "recordsData", "moreOnce", "sportMode", "dateTime", "targetIndex", "recordsData", "sportMode", "dateTime"}, s = {"I$0", "J$0", "L$0", "L$1", "I$0", "J$0", "I$1", "L$0", "I$0", "J$0"})
/* loaded from: classes7.dex */
public final class SportRecordListViewModel$loadMoreDataUntilDate$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportRecordListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordListViewModel$loadMoreDataUntilDate$1(SportRecordListViewModel sportRecordListViewModel, Continuation<? super SportRecordListViewModel$loadMoreDataUntilDate$1> continuation) {
        super(continuation);
        this.this$0 = sportRecordListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.H(0, 0L, this);
    }
}
