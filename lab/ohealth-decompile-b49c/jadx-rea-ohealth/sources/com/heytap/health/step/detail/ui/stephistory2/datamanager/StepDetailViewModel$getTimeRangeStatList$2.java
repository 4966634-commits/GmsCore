package com.heytap.health.step.detail.ui.stephistory2.datamanager;

import com.oplus.aiunit.vision.StepStat;
import java.time.LocalDate;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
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

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "Lcom/oplus/aiunit/vision/zdl;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.datamanager.StepDetailViewModel$getTimeRangeStatList$2", f = "StepDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepDetailViewModel$getTimeRangeStatList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends StepStat>>, Object> {
    final /* synthetic */ LocalDate $endDate;
    final /* synthetic */ LocalDate $startDate;
    int label;
    final /* synthetic */ StepDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailViewModel$getTimeRangeStatList$2(StepDetailViewModel stepDetailViewModel, LocalDate localDate, LocalDate localDate2, Continuation<? super StepDetailViewModel$getTimeRangeStatList$2> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailViewModel;
        this.$startDate = localDate;
        this.$endDate = localDate2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailViewModel$getTimeRangeStatList$2(this.this$0, this.$startDate, this.$endDate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends StepStat>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<StepStat>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ConcurrentHashMap<LocalDate, StepStat> value = this.this$0.u0().getValue();
        if (value != null) {
            StepDetailViewModel stepDetailViewModel = this.this$0;
            List<StepStat> listI = stepDetailViewModel.s0().i(value, this.$startDate, this.$endDate);
            if (listI != null) {
                return listI;
            }
        }
        return CollectionsKt.emptyList();
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<StepStat>> continuation) {
        return ((StepDetailViewModel$getTimeRangeStatList$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
