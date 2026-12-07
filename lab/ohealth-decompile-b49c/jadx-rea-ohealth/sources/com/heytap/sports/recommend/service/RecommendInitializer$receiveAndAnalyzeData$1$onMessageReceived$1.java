package com.heytap.sports.recommend.service;

import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.repo.RecommendRepo;
import com.heytap.sports.recommend.service.RecommendInitializer;
import com.heytap.sportwatch.proto.RecommendProto;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.service.RecommendInitializer$receiveAndAnalyzeData$1$onMessageReceived$1", f = "RecommendInitializer.kt", i = {0}, l = {296}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class RecommendInitializer$receiveAndAnalyzeData$1$onMessageReceived$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ HealthStatus $healthData;
    final /* synthetic */ String $mac;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendInitializer$receiveAndAnalyzeData$1$onMessageReceived$1(HealthStatus healthStatus, String str, Continuation<? super RecommendInitializer$receiveAndAnalyzeData$1$onMessageReceived$1> continuation) {
        super(2, continuation);
        this.$healthData = healthStatus;
        this.$mac = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendInitializer$receiveAndAnalyzeData$1$onMessageReceived$1 recommendInitializer$receiveAndAnalyzeData$1$onMessageReceived$1 = new RecommendInitializer$receiveAndAnalyzeData$1$onMessageReceived$1(this.$healthData, this.$mac, continuation);
        recommendInitializer$receiveAndAnalyzeData$1$onMessageReceived$1.L$0 = obj;
        return recommendInitializer$receiveAndAnalyzeData$1$onMessageReceived$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            euf.a.z("com.heytap.sports.recommend.action.RECOMMEND_ANALYZING_RESULT");
            RecommendRepo recommendRepo = new RecommendRepo();
            HealthStatus healthStatus = this.$healthData;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = recommendRepo.a(healthStatus, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Pair pair = (Pair) obj;
        AnalyzeResult analyzeResult = (AnalyzeResult) pair.component1();
        int iIntValue = ((Number) pair.component2()).intValue();
        if (!CoroutineScopeKt.isActive(coroutineScope)) {
            f2b.o("RecommendInitializer", "receiveAndAnalyzeData() coroutineScope is not active");
            return Unit.INSTANCE;
        }
        euf.a.z("com.heytap.sports.recommend.action.HEALTH_DATA_BROADCAST_ACTION");
        RecommendInitializer.Companion companion = RecommendInitializer.INSTANCE;
        RecommendProto.REQUEST_TYPE request_typeForNumber = RecommendProto.REQUEST_TYPE.forNumber(this.$healthData.getRequest());
        if (request_typeForNumber == null) {
            request_typeForNumber = RecommendProto.REQUEST_TYPE.REQUEST_NULL;
        }
        companion.b(analyzeResult, 59, iIntValue, request_typeForNumber, this.$mac);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecommendInitializer$receiveAndAnalyzeData$1$onMessageReceived$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
