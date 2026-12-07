package com.heytap.health.homev4.cards.timeline;

import com.oplus.aiunit.vision.TimelineData;
import com.oplus.aiunit.vision.gin;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.homev4.cards.timeline.TimelineCardVM$getAllNodesAndTags$2", f = "TimelineCardVM.kt", i = {0, 0, 0}, l = {103}, m = "invokeSuspend", n = {"$this$supervisorScope", "jobs", "startTime"}, s = {"L$0", "L$1", "J$0"})
@SourceDebugExtension({"SMAP\nTimelineCardVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineCardVM.kt\ncom/heytap/health/homev4/cards/timeline/TimelineCardVM$getAllNodesAndTags$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,121:1\n1563#2:122\n1634#2,3:123\n*S KotlinDebug\n*F\n+ 1 TimelineCardVM.kt\ncom/heytap/health/homev4/cards/timeline/TimelineCardVM$getAllNodesAndTags$2\n*L\n88#1:122\n88#1:123,3\n*E\n"})
/* loaded from: classes10.dex */
public final class TimelineCardVM$getAllNodesAndTags$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<TimelineData> $timelineDataList;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ TimelineCardVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimelineCardVM$getAllNodesAndTags$2(TimelineCardVM timelineCardVM, List<TimelineData> list, Continuation<? super TimelineCardVM$getAllNodesAndTags$2> continuation) {
        super(2, continuation);
        this.this$0 = timelineCardVM;
        this.$timelineDataList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TimelineCardVM$getAllNodesAndTags$2 timelineCardVM$getAllNodesAndTags$2 = new TimelineCardVM$getAllNodesAndTags$2(this.this$0, this.$timelineDataList, continuation);
        timelineCardVM$getAllNodesAndTags$2.L$0 = obj;
        return timelineCardVM$getAllNodesAndTags$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Exception exc;
        long j;
        List<TimelineData> list;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List list2 = this.this$0.logicList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new TimelineCardVM$getAllNodesAndTags$2$jobs$1$1((c) it.next(), null), 3, null));
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                List<TimelineData> list3 = this.$timelineDataList;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
                this.L$2 = list3;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
                if (objAwaitAll == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = list3;
                j = jCurrentTimeMillis;
                obj = objAwaitAll;
            } catch (Exception e) {
                exc = e;
                j = jCurrentTimeMillis;
                gin.a.b("fetchData", "supervisorScope exception=" + exc);
                gin.a.c("getAllNodesAndTags", "cost time=" + (System.currentTimeMillis() - j) + "ms");
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$0;
            list = (List) this.L$2;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e2) {
                exc = e2;
                gin.a.b("fetchData", "supervisorScope exception=" + exc);
                gin.a.c("getAllNodesAndTags", "cost time=" + (System.currentTimeMillis() - j) + "ms");
                return Unit.INSTANCE;
            }
        }
        list.addAll((Collection) obj);
        gin.a.c("getAllNodesAndTags", "cost time=" + (System.currentTimeMillis() - j) + "ms");
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TimelineCardVM$getAllNodesAndTags$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
