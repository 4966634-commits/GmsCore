package com.heytap.health.homev4.cards.timeline;

import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.gin;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/ugn;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/ugn;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineCardVM$getAllNodesAndTags$2$jobs$1$1", f = "TimelineCardVM.kt", i = {0}, l = {92}, m = "invokeSuspend", n = {"startTime"}, s = {"J$0"})
/* loaded from: classes10.dex */
public final class TimelineCardVM$getAllNodesAndTags$2$jobs$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TimelineData>, Object> {
    final /* synthetic */ c $logic;
    long J$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineCardVM$getAllNodesAndTags$2$jobs$1$1(c cVar, Continuation<? super TimelineCardVM$getAllNodesAndTags$2$jobs$1$1> continuation) {
        super(2, continuation);
        this.$logic = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimelineCardVM$getAllNodesAndTags$2$jobs$1$1(this.$logic, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        TimelineData timelineData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                c cVar = this.$logic;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                obj = cVar.a(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jCurrentTimeMillis;
            } catch (Exception e) {
                e = e;
                j = jCurrentTimeMillis;
                gin.a.b("fetchData", this.$logic.getClass().getSimpleName() + " exception=" + e);
                timelineData = new TimelineData(CollectionsKt.emptyList(), CollectionsKt.emptyList());
                gin.a.c("fetchData", this.$logic.getClass().getSimpleName() + " fetchData time cost=" + (System.currentTimeMillis() - j) + "ms");
                return timelineData;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e2) {
                e = e2;
                gin.a.b("fetchData", this.$logic.getClass().getSimpleName() + " exception=" + e);
                timelineData = new TimelineData(CollectionsKt.emptyList(), CollectionsKt.emptyList());
                gin.a.c("fetchData", this.$logic.getClass().getSimpleName() + " fetchData time cost=" + (System.currentTimeMillis() - j) + "ms");
                return timelineData;
            }
        }
        timelineData = (TimelineData) obj;
        gin.a.c("fetchData", this.$logic.getClass().getSimpleName() + " fetchData time cost=" + (System.currentTimeMillis() - j) + "ms");
        return timelineData;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TimelineData> continuation) {
        return ((TimelineCardVM$getAllNodesAndTags$2$jobs$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
