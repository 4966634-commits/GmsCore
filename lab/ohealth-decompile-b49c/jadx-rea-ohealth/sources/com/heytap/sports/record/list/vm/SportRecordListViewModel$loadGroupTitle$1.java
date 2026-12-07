package com.heytap.sports.record.list.vm;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.list.vm.SportRecordListViewModel", f = "SportRecordListViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {278}, m = "loadGroupTitle", n = {"startTime", "endTime", "sportMode", "requestStartTime", "requestEndTime", "requestType"}, s = {"L$0", "L$1", "I$0", "J$0", "J$1", "I$1"})
/* loaded from: classes7.dex */
public final class SportRecordListViewModel$loadGroupTitle$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SportRecordListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordListViewModel$loadGroupTitle$1(SportRecordListViewModel sportRecordListViewModel, Continuation<? super SportRecordListViewModel$loadGroupTitle$1> continuation) {
        super(continuation);
        this.this$0 = sportRecordListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.G(0, null, null, this);
    }
}
