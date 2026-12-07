package com.heytap.sports.recommend.service;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.sports.recommend.bean.AnalyzeResult;
import com.heytap.sports.recommend.bean.HealthStatus;
import com.heytap.sports.recommend.service.FeatureAvailabilityRuntime;
import com.heytap.sports.recommend.service.RecommendService;
import com.heytap.sports.recommend.util.FeatureAvailabilityPolicy;
import com.oplus.aiunit.vision.euf;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.irg;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.ssf;
import com.oplus.aiunit.vision.xrf;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\n0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0013\u001a\n \u000e*\u0004\u0018\u00010\r0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/heytap/sports/recommend/service/RecommendService;", "", "<init>", "()V", "Lcom/heytap/sports/recommend/bean/HealthStatus;", "healthStatusData", "", "requestScope", "Lkotlin/Pair;", "Lcom/heytap/sports/recommend/bean/AnalyzeResult;", "", "e", "(Lcom/heytap/sports/recommend/bean/HealthStatus;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/oplus/aiunit/vision/xrf;", "kotlin.jvm.PlatformType", "b", "Lkotlin/Lazy;", "c", "()Lcom/oplus/aiunit/vision/xrf;", "mApi", "recommend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class RecommendService {

    @NotNull
    public static final RecommendService a = new RecommendService();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mApi = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.vtf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RecommendService.d();
        }
    });
    public static final int c = 8;

    public static final xrf d() {
        return (xrf) k3h.a(xrf.class);
    }

    public final xrf c() {
        return (xrf) mApi.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(@NotNull HealthStatus healthStatus, @NotNull String str, @NotNull Continuation<? super Pair<AnalyzeResult, Integer>> continuation) {
        RecommendService$requestRecommendSportFromCloud$1 recommendService$requestRecommendSportFromCloud$1;
        if (continuation instanceof RecommendService$requestRecommendSportFromCloud$1) {
            recommendService$requestRecommendSportFromCloud$1 = (RecommendService$requestRecommendSportFromCloud$1) continuation;
            int i = recommendService$requestRecommendSportFromCloud$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                recommendService$requestRecommendSportFromCloud$1.label = i - Integer.MIN_VALUE;
            } else {
                recommendService$requestRecommendSportFromCloud$1 = new RecommendService$requestRecommendSportFromCloud$1(this, continuation);
            }
        }
        RecommendService$requestRecommendSportFromCloud$1 recommendService$requestRecommendSportFromCloud$12 = recommendService$requestRecommendSportFromCloud$1;
        Object objB = recommendService$requestRecommendSportFromCloud$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = recommendService$requestRecommendSportFromCloud$12.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objB);
                irg irgVar = new irg();
                FeatureAvailabilityRuntime.Companion companion = FeatureAvailabilityRuntime.INSTANCE;
                Context contextA = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                FeatureAvailabilityRuntime featureAvailabilityRuntimeA = companion.a(contextA);
                String strE = FeatureAvailabilityPolicy.a.e(featureAvailabilityRuntimeA != null ? featureAvailabilityRuntimeA.j() : null);
                RecommendService$requestRecommendSportFromCloud$request$1 recommendService$requestRecommendSportFromCloud$request$1 = new RecommendService$requestRecommendSportFromCloud$request$1(featureAvailabilityRuntimeA, strE, irgVar, null);
                euf eufVar = euf.a;
                RegionCheckedRecommendationRequest regionCheckedRecommendationRequest = new RegionCheckedRecommendationRequest(recommendService$requestRecommendSportFromCloud$request$1, new RecommendService$requestRecommendSportFromCloud$request$2(eufVar), RecommendService$requestRecommendSportFromCloud$request$3.INSTANCE, new RecommendService$requestRecommendSportFromCloud$request$4(eufVar), new RecommendService$requestRecommendSportFromCloud$request$5(eufVar), new RecommendService$requestRecommendSportFromCloud$request$6(eufVar));
                int updateTimestamp = healthStatus.getUpdateTimestamp();
                RecommendService$requestRecommendSportFromCloud$2 recommendService$requestRecommendSportFromCloud$2 = new RecommendService$requestRecommendSportFromCloud$2(healthStatus, null);
                RecommendService$requestRecommendSportFromCloud$3 recommendService$requestRecommendSportFromCloud$3 = new RecommendService$requestRecommendSportFromCloud$3(healthStatus, null);
                recommendService$requestRecommendSportFromCloud$12.L$0 = SpillingKt.nullOutSpilledVariable(healthStatus);
                recommendService$requestRecommendSportFromCloud$12.L$1 = SpillingKt.nullOutSpilledVariable(str);
                recommendService$requestRecommendSportFromCloud$12.L$2 = SpillingKt.nullOutSpilledVariable(irgVar);
                recommendService$requestRecommendSportFromCloud$12.L$3 = SpillingKt.nullOutSpilledVariable(featureAvailabilityRuntimeA);
                recommendService$requestRecommendSportFromCloud$12.L$4 = SpillingKt.nullOutSpilledVariable(strE);
                recommendService$requestRecommendSportFromCloud$12.L$5 = SpillingKt.nullOutSpilledVariable(regionCheckedRecommendationRequest);
                recommendService$requestRecommendSportFromCloud$12.label = 1;
                objB = regionCheckedRecommendationRequest.b(str, updateTimestamp, recommendService$requestRecommendSportFromCloud$2, recommendService$requestRecommendSportFromCloud$3, recommendService$requestRecommendSportFromCloud$12);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objB);
            }
            return (Pair) objB;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            f2b.g("RecommendService", "analyze error: " + e2);
            return TuplesKt.to(null, Boxing.boxInt(ssf.a.a(e2)));
        }
    }
}
