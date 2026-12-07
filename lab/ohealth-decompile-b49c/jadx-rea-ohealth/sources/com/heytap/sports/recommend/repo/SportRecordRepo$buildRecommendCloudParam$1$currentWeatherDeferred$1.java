package com.heytap.sports.recommend.repo;

import com.heytap.sports.recommend.bean.Environment;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/sports/recommend/bean/Environment;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.repo.SportRecordRepo$buildRecommendCloudParam$1$currentWeatherDeferred$1", f = "SportRecordRepo.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportRecordRepo$buildRecommendCloudParam$1$currentWeatherDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Environment>, Object> {
    int label;
    final /* synthetic */ SportRecordRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordRepo$buildRecommendCloudParam$1$currentWeatherDeferred$1(SportRecordRepo sportRecordRepo, Continuation<? super SportRecordRepo$buildRecommendCloudParam$1$currentWeatherDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = sportRecordRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordRepo$buildRecommendCloudParam$1$currentWeatherDeferred$1(this.this$0, continuation);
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
        SportRecordRepo sportRecordRepo = this.this$0;
        this.label = 1;
        Object objF = sportRecordRepo.f(this);
        return objF == coroutine_suspended ? coroutine_suspended : objF;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Environment> continuation) {
        return ((SportRecordRepo$buildRecommendCloudParam$1$currentWeatherDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
