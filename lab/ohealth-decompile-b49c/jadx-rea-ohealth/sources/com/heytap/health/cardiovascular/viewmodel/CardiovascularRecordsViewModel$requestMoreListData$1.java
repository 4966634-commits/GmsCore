package com.heytap.health.cardiovascular.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cardiovascular.viewmodel.CardiovascularRecordsViewModel", f = "CardiovascularRecordsViewModel.kt", i = {0, 0, 0, 0}, l = {155}, m = "requestMoreListData", n = {"adapter", "dataList", "lastItem", "fetchEndTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes8.dex */
public final class CardiovascularRecordsViewModel$requestMoreListData$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CardiovascularRecordsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardiovascularRecordsViewModel$requestMoreListData$1(CardiovascularRecordsViewModel cardiovascularRecordsViewModel, Continuation<? super CardiovascularRecordsViewModel$requestMoreListData$1> continuation) {
        super(continuation);
        this.this$0 = cardiovascularRecordsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.G(null, this);
    }
}
