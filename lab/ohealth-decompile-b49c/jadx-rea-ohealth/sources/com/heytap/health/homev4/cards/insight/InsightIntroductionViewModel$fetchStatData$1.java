package com.heytap.health.homev4.cards.insight;

import com.heytap.databaseengine.model.sleepdaystat.SleepMainData;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.homev4.cards.insight.InsightIntroductionViewModel$fetchStatData$1", f = "InsightIntroductionViewModel.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InsightIntroductionViewModel$fetchStatData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ InsightIntroductionViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsightIntroductionViewModel$fetchStatData$1(InsightIntroductionViewModel insightIntroductionViewModel, LocalDate localDate, LocalDate localDate2, Continuation<? super InsightIntroductionViewModel$fetchStatData$1> continuation) {
        super(2, continuation);
        this.this$0 = insightIntroductionViewModel;
        this.$startDate = localDate;
        this.$endDate = localDate2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocalDate invokeSuspend$lambda$0(SleepMainData sleepMainData) {
        return z45.t(h55.a(sleepMainData.getDate()));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InsightIntroductionViewModel$fetchStatData$1(this.this$0, this.$startDate, this.$endDate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InsightIntroductionViewModel$fetchStatData$1 insightIntroductionViewModel$fetchStatData$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            InsightIntroductionRepository insightIntroductionRepositoryW = this.this$0.w();
            long jX = z45.x(this.$startDate);
            long jQ = z45.q(this.$endDate);
            this.label = 1;
            insightIntroductionViewModel$fetchStatData$1 = this;
            obj = insightIntroductionRepositoryW.a(jX, jQ, insightIntroductionViewModel$fetchStatData$1);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            insightIntroductionViewModel$fetchStatData$1 = this;
        }
        insightIntroductionViewModel$fetchStatData$1.this$0.y().postValue(Boxing.boxInt(insightIntroductionViewModel$fetchStatData$1.this$0.r((List) obj, new Function1() { // from class: com.heytap.health.homev4.cards.insight.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return InsightIntroductionViewModel$fetchStatData$1.invokeSuspend$lambda$0((SleepMainData) obj2);
            }
        })));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InsightIntroductionViewModel$fetchStatData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
