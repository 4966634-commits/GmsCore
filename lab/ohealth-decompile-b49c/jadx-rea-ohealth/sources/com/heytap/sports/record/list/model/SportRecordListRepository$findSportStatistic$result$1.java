package com.heytap.sports.record.list.model;

import com.heytap.databaseengine.model.CommonBackBean;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.qeh;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/heytap/databaseengine/model/CommonBackBean;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.list.model.SportRecordListRepository$findSportStatistic$result$1", f = "SportRecordListRepository.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportRecordListRepository$findSportStatistic$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super CommonBackBean>, Object> {
    final /* synthetic */ DataReadOptionV2 $option;
    int label;
    final /* synthetic */ SportRecordListRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordListRepository$findSportStatistic$result$1(SportRecordListRepository sportRecordListRepository, DataReadOptionV2 dataReadOptionV2, Continuation<? super SportRecordListRepository$findSportStatistic$result$1> continuation) {
        super(2, continuation);
        this.this$0 = sportRecordListRepository;
        this.$option = dataReadOptionV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordListRepository$findSportStatistic$result$1(this.this$0, this.$option, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        ocd<CommonBackBean> sportHealthData = this.this$0.mSportHealthDataAPI.readSportHealthData(this.$option);
        Intrinsics.checkNotNullExpressionValue(sportHealthData, "readSportHealthData(...)");
        this.label = 1;
        Object objC = qeh.c(sportHealthData, this);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super CommonBackBean> continuation) {
        return ((SportRecordListRepository$findSportStatistic$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
