package com.heytap.health.homev4.cards.insight;

import androidx.lifecycle.MutableLiveData;
import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.homev4.cards.insight.InsightIntroductionViewModel$fetchSleepLawData$1", f = "InsightIntroductionViewModel.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nInsightIntroductionViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InsightIntroductionViewModel.kt\ncom/heytap/health/homev4/cards/insight/InsightIntroductionViewModel$fetchSleepLawData$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1563#2:81\n1634#2,3:82\n1#3:85\n*S KotlinDebug\n*F\n+ 1 InsightIntroductionViewModel.kt\ncom/heytap/health/homev4/cards/insight/InsightIntroductionViewModel$fetchSleepLawData$1\n*L\n40#1:81\n40#1:82,3\n*E\n"})
/* loaded from: classes10.dex */
public final class InsightIntroductionViewModel$fetchSleepLawData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $checkSleepStartTime;
    final /* synthetic */ long $endTime;
    int label;
    final /* synthetic */ InsightIntroductionViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsightIntroductionViewModel$fetchSleepLawData$1(InsightIntroductionViewModel insightIntroductionViewModel, long j, long j2, Continuation<? super InsightIntroductionViewModel$fetchSleepLawData$1> continuation) {
        super(2, continuation);
        this.this$0 = insightIntroductionViewModel;
        this.$checkSleepStartTime = j;
        this.$endTime = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocalDate invokeSuspend$lambda$3$lambda$1(SleepMainData sleepMainData) {
        return z45.t(h55.a(sleepMainData.getDate()));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InsightIntroductionViewModel$fetchSleepLawData$1(this.this$0, this.$checkSleepStartTime, this.$endTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InsightIntroductionViewModel$fetchSleepLawData$1 insightIntroductionViewModel$fetchSleepLawData$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InsightIntroductionRepository insightIntroductionRepositoryW = this.this$0.w();
            long j = this.$checkSleepStartTime;
            long j2 = this.$endTime;
            this.label = 1;
            insightIntroductionViewModel$fetchSleepLawData$1 = this;
            obj = insightIntroductionRepositoryW.a(j, j2, insightIntroductionViewModel$fetchSleepLawData$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            insightIntroductionViewModel$fetchSleepLawData$1 = this;
        }
        InsightIntroductionViewModel insightIntroductionViewModel = insightIntroductionViewModel$fetchSleepLawData$1.this$0;
        List list = (List) obj;
        String tag = insightIntroductionViewModel.getTAG();
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Boxing.boxInt(((SleepMainData) it.next()).getDate()));
        }
        f2b.o(tag, "fetchSleepMainList " + arrayList);
        MutableLiveData<Integer> mutableLiveDataX = insightIntroductionViewModel.x();
        Integer numBoxInt = Boxing.boxInt(insightIntroductionViewModel.r(list, new Function1() { // from class: com.heytap.health.homev4.cards.insight.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return InsightIntroductionViewModel$fetchSleepLawData$1.invokeSuspend$lambda$3$lambda$1((SleepMainData) obj2);
            }
        }));
        int iIntValue = numBoxInt.intValue();
        f2b.o(insightIntroductionViewModel.getTAG(), "fetchSleepLawData final value:" + iIntValue);
        mutableLiveDataX.postValue(numBoxInt);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InsightIntroductionViewModel$fetchSleepLawData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
