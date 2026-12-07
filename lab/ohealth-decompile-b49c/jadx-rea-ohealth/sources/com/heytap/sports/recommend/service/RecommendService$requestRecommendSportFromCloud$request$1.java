package com.heytap.sports.recommend.service;

import com.oplus.aiunit.vision.irg;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/heytap/sports/recommend/service/AiCoachRegionState;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.service.RecommendService$requestRecommendSportFromCloud$request$1", f = "RecommendService.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class RecommendService$requestRecommendSportFromCloud$request$1 extends SuspendLambda implements Function1<Continuation<? super AiCoachRegionState>, Object> {
    final /* synthetic */ String $country;
    final /* synthetic */ irg $refreshSession;
    final /* synthetic */ FeatureAvailabilityRuntime $runtime;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendService$requestRecommendSportFromCloud$request$1(FeatureAvailabilityRuntime featureAvailabilityRuntime, String str, irg irgVar, Continuation<? super RecommendService$requestRecommendSportFromCloud$request$1> continuation) {
        super(1, continuation);
        this.$runtime = featureAvailabilityRuntime;
        this.$country = str;
        this.$refreshSession = irgVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new RecommendService$requestRecommendSportFromCloud$request$1(this.$runtime, this.$country, this.$refreshSession, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FeatureAvailabilityRuntime featureAvailabilityRuntime = this.$runtime;
            if (featureAvailabilityRuntime != null) {
                String str = this.$country;
                irg irgVar = this.$refreshSession;
                this.label = 1;
                obj = featureAvailabilityRuntime.m(str, irgVar, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return AiCoachRegionState.UNKNOWN;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        AiCoachRegionState aiCoachRegionState = (AiCoachRegionState) obj;
        if (aiCoachRegionState != null) {
            return aiCoachRegionState;
        }
        return AiCoachRegionState.UNKNOWN;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super AiCoachRegionState> continuation) {
        return ((RecommendService$requestRecommendSportFromCloud$request$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
