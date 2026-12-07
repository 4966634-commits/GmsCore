package com.heytap.health.hrv.viewmodel;

import com.heytap.health.hrv.model.StressDetailRepository;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.StressStatChartVM$fetchAllData$2", f = "StressStatChartVM.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class StressStatChartVM$fetchAllData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    int label;
    final /* synthetic */ StressStatChartVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressStatChartVM$fetchAllData$2(StressStatChartVM stressStatChartVM, long j, long j2, Continuation<? super StressStatChartVM$fetchAllData$2> continuation) {
        super(2, continuation);
        this.this$0 = stressStatChartVM;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StressStatChartVM$fetchAllData$2(this.this$0, this.$startTime, this.$endTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StressStatChartVM$fetchAllData$2 stressStatChartVM$fetchAllData$2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StressDetailRepository stressDetailRepository = this.this$0.mRepo;
            String str = this.this$0.ssoid;
            long j = this.$startTime;
            long j2 = this.$endTime;
            this.label = 1;
            stressStatChartVM$fetchAllData$2 = this;
            obj = stressDetailRepository.d(str, j, j2, 6, stressStatChartVM$fetchAllData$2);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            stressStatChartVM$fetchAllData$2 = this;
        }
        stressStatChartVM$fetchAllData$2.this$0._monthStatList.postValue((List) obj);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StressStatChartVM$fetchAllData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
