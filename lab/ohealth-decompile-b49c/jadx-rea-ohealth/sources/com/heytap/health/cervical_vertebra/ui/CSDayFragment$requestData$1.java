package com.heytap.health.cervical_vertebra.ui;

import com.heytap.health.cervical_vertebra.bean.CSData;
import com.heytap.health.cervical_vertebra.repository.CSRepository;
import com.oplus.aiunit.vision.ej2;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.x45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.cervical_vertebra.ui.CSDayFragment$requestData$1", f = "CSDayFragment.kt", i = {0}, l = {260}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nCSDayFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CSDayFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSDayFragment$requestData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,637:1\n774#2:638\n865#2,2:639\n1869#2,2:641\n1869#2,2:644\n216#3:643\n217#3:646\n*S KotlinDebug\n*F\n+ 1 CSDayFragment.kt\ncom/heytap/health/cervical_vertebra/ui/CSDayFragment$requestData$1\n*L\n277#1:638\n277#1:639,2\n277#1:641,2\n288#1:644,2\n286#1:643\n286#1:646\n*E\n"})
/* loaded from: classes8.dex */
public final class CSDayFragment$requestData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ CSDayFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSDayFragment$requestData$1(long j, long j2, CSDayFragment cSDayFragment, Continuation<? super CSDayFragment$requestData$1> continuation) {
        super(2, continuation);
        this.$startTime = j;
        this.$endTime = j2;
        this.this$0 = cSDayFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CSDayFragment$requestData$1 cSDayFragment$requestData$1 = new CSDayFragment$requestData$1(this.$startTime, this.$endTime, this.this$0, continuation);
        cSDayFragment$requestData$1.L$0 = obj;
        return cSDayFragment$requestData$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            f2b.c("CSDayFragment", "requestData firstTime " + x45.c(this.$startTime) + " finalTime " + x45.c(this.$endTime));
            CSRepository repository = this.this$0.getRepository();
            long j = this.$startTime;
            long j2 = this.$endTime;
            this.L$0 = coroutineScope;
            this.label = 1;
            objA = repository.a(3, j, j2, this);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objA = obj;
        }
        List list = (List) objA;
        f2b.c("CSDayFragment", "requestDatastat dataList : " + list);
        if (this.this$0.firstLoad) {
            this.this$0.mDataMap.clear();
        }
        LocalDate localDatePlusDays = LocalDate.now().plusDays(1L);
        Intrinsics.checkNotNullExpressionValue(localDatePlusDays, "plusDays(...)");
        long jB = x45.b(localDatePlusDays);
        long j3 = this.$startTime;
        long progressionLastElement = ProgressionUtilKt.getProgressionLastElement(j3, this.$endTime, 86400000L);
        if (j3 <= progressionLastElement) {
            while (true) {
                long jA = x45.a(j3);
                if (jA < jB) {
                    this.this$0.mDataMap.put(Boxing.boxLong(jA), new ArrayList());
                }
                if (j3 == progressionLastElement) {
                    break;
                }
                j3 += 86400000;
            }
        }
        ArrayList<CSData> arrayList = new ArrayList();
        for (Object obj2 : list) {
            CSData cSData = (CSData) obj2;
            if (cSData.getDate() < jB && !cSData.isNullData()) {
                arrayList.add(obj2);
            }
        }
        CSDayFragment cSDayFragment = this.this$0;
        for (CSData cSData2 : arrayList) {
            long jA2 = x45.a(cSData2.getDate());
            List arrayList2 = (List) cSDayFragment.mDataMap.get(Boxing.boxLong(jA2));
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                cSDayFragment.mDataMap.put(Boxing.boxLong(jA2), arrayList2);
            }
            arrayList2.add(cSData2);
        }
        Map map = this.this$0.mDataMap;
        long j4 = this.$startTime;
        CSDayFragment cSDayFragment2 = this.this$0;
        for (Map.Entry entry : map.entrySet()) {
            long jLongValue = ((Number) entry.getKey()).longValue();
            List<CSData> list2 = (List) entry.getValue();
            CSData cSData3 = new CSData(j4, 0, 0, 0, 0, 0, 0, 0, 254, null);
            for (CSData cSData4 : list2) {
                cSData3.setGoodSeconds(cSData3.getGoodSeconds() + cSData4.getGoodSeconds());
                cSData3.setMildSeconds(cSData3.getMildSeconds() + cSData4.getMildSeconds());
                cSData3.setHeavySeconds(cSData3.getHeavySeconds() + cSData4.getHeavySeconds());
                cSData3.setLowHeadSeconds(cSData3.getLowHeadSeconds() + cSData4.getLowHeadSeconds());
                cSData3.setWearSeconds(cSData3.getWearSeconds() + cSData4.getWearSeconds());
            }
            cSDayFragment2.mDataStatMap.put(Boxing.boxLong(jLongValue), ej2.q(jLongValue, jLongValue, CollectionsKt.listOf(cSData3)));
        }
        this.this$0.l3();
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CSDayFragment$requestData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
