package com.heytap.sports.record.details.model;

import com.heytap.health.base.resource.ResourceBean;
import com.oplus.aiunit.vision.e0h;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.yb1;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/heytap/health/base/resource/ResourceBean;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.details.model.SportChartDataRepository$queryDescriptionResource$2", f = "SportChartDataRepository.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportChartDataRepository$queryDescriptionResource$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ResourceBean>, Object> {
    final /* synthetic */ HashMap<String, Object> $params;
    Object L$0;
    int label;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/sports/record/details/model/SportChartDataRepository$queryDescriptionResource$2$a", "Lcom/oplus/aiunit/vision/yb1;", "Lcom/heytap/health/base/resource/ResourceBean;", "result", "", "e", "(Lcom/heytap/health/base/resource/ResourceBean;)V", "", "", "errMsg", "b", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends yb1<ResourceBean> {
        public final /* synthetic */ Continuation<ResourceBean> i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Continuation<? super ResourceBean> continuation) {
            this.i = continuation;
        }

        @Override // com.oplus.aiunit.vision.yb1
        public void b(Throwable e, String errMsg) {
            f2b.g("SportChartDataRepository", "queryDescriptionResource onFailure " + errMsg);
            Continuation<ResourceBean> continuation = this.i;
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m4889constructorimpl(new ResourceBean()));
        }

        @Override // com.oplus.aiunit.vision.yb1
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void d(ResourceBean result) {
            Continuation<ResourceBean> continuation = this.i;
            Result.Companion companion = Result.INSTANCE;
            if (result == null) {
                result = new ResourceBean();
            }
            continuation.resumeWith(Result.m4889constructorimpl(result));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportChartDataRepository$queryDescriptionResource$2(HashMap<String, Object> map, Continuation<? super SportChartDataRepository$queryDescriptionResource$2> continuation) {
        super(2, continuation);
        this.$params = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportChartDataRepository$queryDescriptionResource$2(this.$params, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
        HashMap<String, Object> map = this.$params;
        this.L$0 = map;
        this.label = 1;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(this));
        ((e0h) k3h.b(e0h.class)).a(map).D0(mqh.d()).subscribe(new a(safeContinuation));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ResourceBean> continuation) {
        return ((SportChartDataRepository$queryDescriptionResource$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
