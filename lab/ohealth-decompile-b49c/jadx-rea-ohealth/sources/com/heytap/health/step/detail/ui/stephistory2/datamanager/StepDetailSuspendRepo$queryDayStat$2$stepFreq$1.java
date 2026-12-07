package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import com.heytap.databaseengine.model.StepFrequency;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lcom/heytap/databaseengine/model/StepFrequency;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailSuspendRepo$queryDayStat$2$stepFreq$1", f = "StepDetailSuspendRepo.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepDetailSuspendRepo$queryDayStat$2$stepFreq$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends StepFrequency>>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ StepDetailSuspendRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailSuspendRepo$queryDayStat$2$stepFreq$1(StepDetailSuspendRepo stepDetailSuspendRepo, LocalDate localDate, LocalDate localDate2, Continuation<? super StepDetailSuspendRepo$queryDayStat$2$stepFreq$1> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailSuspendRepo;
        this.$startDate = localDate;
        this.$endDate = localDate2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailSuspendRepo$queryDayStat$2$stepFreq$1(this.this$0, this.$startDate, this.$endDate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends StepFrequency>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<StepFrequency>>) continuation);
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
        StepDetailSuspendRepo stepDetailSuspendRepo = this.this$0;
        LocalDate localDate = this.$startDate;
        LocalDate localDate2 = this.$endDate;
        this.label = 1;
        Object objN = stepDetailSuspendRepo.n(localDate, localDate2, this);
        return objN == coroutine_suspended ? coroutine_suspended : objN;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<StepFrequency>> continuation) {
        return ((StepDetailSuspendRepo$queryDayStat$2$stepFreq$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
