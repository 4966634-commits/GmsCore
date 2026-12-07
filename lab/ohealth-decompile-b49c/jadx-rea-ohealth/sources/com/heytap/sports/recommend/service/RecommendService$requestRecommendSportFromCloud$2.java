package com.heytap.sports.recommend.service;

import com.heytap.sports.recommend.bean.AnalyzeParam;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.repo.SportRecordRepo;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/heytap/sports/recommend/bean/AnalyzeParam;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.service.RecommendService$requestRecommendSportFromCloud$2", f = "RecommendService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class RecommendService$requestRecommendSportFromCloud$2 extends SuspendLambda implements Function1<Continuation<? super AnalyzeParam>, Object> {
    final /* synthetic */ HealthStatus $healthStatusData;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendService$requestRecommendSportFromCloud$2(HealthStatus healthStatus, Continuation<? super RecommendService$requestRecommendSportFromCloud$2> continuation) {
        super(1, continuation);
        this.$healthStatusData = healthStatus;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RecommendService$requestRecommendSportFromCloud$2(this.$healthStatusData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return new SportRecordRepo().c(this.$healthStatusData);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AnalyzeParam> continuation) {
        return ((RecommendService$requestRecommendSportFromCloud$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
