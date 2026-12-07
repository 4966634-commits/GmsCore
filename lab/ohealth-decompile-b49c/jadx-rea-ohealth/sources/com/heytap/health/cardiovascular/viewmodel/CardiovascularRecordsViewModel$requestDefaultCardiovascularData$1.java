package com.heytap.health.cardiovascular.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cardiovascular.viewmodel.CardiovascularRecordsViewModel", f = "CardiovascularRecordsViewModel.kt", i = {1, 2, 2, 2}, l = {90, 101, 104}, m = "requestDefaultCardiovascularData", n = {"m60sDataList", "m60sDataList", "bottomState", "show60s"}, s = {"L$0", "L$0", "L$1", "I$0"})
/* loaded from: classes8.dex */
public final class CardiovascularRecordsViewModel$requestDefaultCardiovascularData$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ CardiovascularRecordsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CardiovascularRecordsViewModel$requestDefaultCardiovascularData$1(CardiovascularRecordsViewModel cardiovascularRecordsViewModel, Continuation<? super CardiovascularRecordsViewModel$requestDefaultCardiovascularData$1> continuation) {
        super(continuation);
        this.this$0 = cardiovascularRecordsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.F(this);
    }
}
