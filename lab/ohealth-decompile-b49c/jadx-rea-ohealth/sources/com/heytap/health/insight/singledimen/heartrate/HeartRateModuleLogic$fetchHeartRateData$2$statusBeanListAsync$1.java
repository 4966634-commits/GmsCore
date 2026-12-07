package com.heytap.health.insight.singledimen.heartrate;

import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.q49;
import com.oplus.aiunit.vision.qeh;
import java.util.List;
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

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a.\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0015\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u00020\u0004¢\u0006\u0002\b\u00050\u0001¢\u0006\u0002\b\u0005*\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/oplus/aiunit/vision/q49;", "kotlin.jvm.PlatformType", "", "Lkotlin/jvm/internal/EnhancedNullability;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.insight.singledimen.heartrate.HeartRateModuleLogic$fetchHeartRateData$2$statusBeanListAsync$1", f = "HeartRateModuleLogic.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class HeartRateModuleLogic$fetchHeartRateData$2$statusBeanListAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<q49>>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    final /* synthetic */ int $type;
    int label;
    final /* synthetic */ HeartRateModuleLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeartRateModuleLogic$fetchHeartRateData$2$statusBeanListAsync$1(HeartRateModuleLogic heartRateModuleLogic, long j, long j2, int i, Continuation<? super HeartRateModuleLogic$fetchHeartRateData$2$statusBeanListAsync$1> continuation) {
        super(2, continuation);
        this.this$0 = heartRateModuleLogic;
        this.$startTime = j;
        this.$endTime = j2;
        this.$type = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HeartRateModuleLogic$fetchHeartRateData$2$statusBeanListAsync$1(this.this$0, this.$startTime, this.$endTime, this.$type, continuation);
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
        ocd<List<q49>> ocdVarK = this.this$0.repository.k(this.$startTime, this.$endTime, this.$type);
        Intrinsics.checkNotNullExpressionValue(ocdVarK, "fetchHeartRateHistoryStatData(...)");
        this.label = 1;
        Object objC = qeh.c(ocdVarK, this);
        return objC == coroutine_suspended ? coroutine_suspended : objC;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<q49>> continuation) {
        return ((HeartRateModuleLogic$fetchHeartRateData$2$statusBeanListAsync$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
