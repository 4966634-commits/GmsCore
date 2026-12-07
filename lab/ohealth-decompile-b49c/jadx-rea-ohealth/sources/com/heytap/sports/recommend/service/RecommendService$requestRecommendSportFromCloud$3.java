package com.heytap.sports.recommend.service;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.sports.recommend.bean.AnalyzeParam;
import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.heytap.sports.recommend.bean.Data2;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.bean.Task2;
import com.oplus.aiunit.vision.btf;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.xrf;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "", "analyzeParam", "Lcom/heytap/sports/recommend/bean/AnalyzeParam;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.recommend.service.RecommendService$requestRecommendSportFromCloud$3", f = "RecommendService.kt", i = {0}, l = {59}, m = "invokeSuspend", n = {"analyzeParam"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class RecommendService$requestRecommendSportFromCloud$3 extends SuspendLambda implements Function2<AnalyzeParam, Continuation<? super Pair<? extends AnalyzeResult, ? extends Integer>>, Object> {
    final /* synthetic */ HealthStatus $healthStatusData;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommendService$requestRecommendSportFromCloud$3(HealthStatus healthStatus, Continuation<? super RecommendService$requestRecommendSportFromCloud$3> continuation) {
        super(2, continuation);
        this.$healthStatusData = healthStatus;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RecommendService$requestRecommendSportFromCloud$3 recommendService$requestRecommendSportFromCloud$3 = new RecommendService$requestRecommendSportFromCloud$3(this.$healthStatusData, continuation);
        recommendService$requestRecommendSportFromCloud$3.L$0 = obj;
        return recommendService$requestRecommendSportFromCloud$3;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(AnalyzeParam analyzeParam, Continuation<? super Pair<AnalyzeResult, Integer>> continuation) {
        return ((RecommendService$requestRecommendSportFromCloud$3) create(analyzeParam, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iY;
        AnalyzeParam analyzeParam = (AnalyzeParam) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            xrf xrfVarC = RecommendService.a.c();
            this.L$0 = SpillingKt.nullOutSpilledVariable(analyzeParam);
            this.label = 1;
            obj = xrfVarC.b(analyzeParam, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        BaseResponse baseResponse = (BaseResponse) obj;
        AnalyzeResult analyzeResult = (AnalyzeResult) baseResponse.getBody();
        if (!baseResponse.isSuccess() || analyzeResult == null) {
            return TuplesKt.to(null, Boxing.boxInt(baseResponse.getErrorCode() == 10000 ? 4 : 6));
        }
        Task2 task2 = analyzeResult.getTask2();
        List<Data2> data2 = task2 != null ? task2.getData2() : null;
        if (data2 == null) {
            data2 = CollectionsKt.emptyList();
        }
        List<Data2> listA = btf.a.a(data2);
        if (listA.size() != data2.size()) {
            f2b.g("RecommendService", "Filtered unsupported course recommendation from cloud response");
        }
        Task2 task22 = analyzeResult.getTask2();
        AnalyzeResult analyzeResultCopy$default = AnalyzeResult.copy$default(analyzeResult, 0, null, task22 != null ? Task2.copy$default(task22, 0, null, listA, 3, null) : null, 0, 11, null);
        if (this.$healthStatusData.getUpdateTimestamp() > 0) {
            iY = this.$healthStatusData.getUpdateTimestamp();
        } else {
            LocalDateTime localDateTimeAtStartOfDay = z45.t(System.currentTimeMillis()).atStartOfDay();
            Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
            iY = (int) z45.y(localDateTimeAtStartOfDay);
        }
        analyzeResultCopy$default.setDeviceUpdateTime(iY);
        analyzeResultCopy$default.setRetTimestamp((int) (System.currentTimeMillis() / 1000));
        return TuplesKt.to(analyzeResultCopy$default, Boxing.boxInt(1));
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(AnalyzeParam analyzeParam, Continuation<? super Pair<? extends AnalyzeResult, ? extends Integer>> continuation) {
        return invoke2(analyzeParam, (Continuation<? super Pair<AnalyzeResult, Integer>>) continuation);
    }
}
