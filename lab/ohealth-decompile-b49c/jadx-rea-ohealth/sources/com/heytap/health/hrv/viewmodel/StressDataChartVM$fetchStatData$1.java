package com.heytap.health.hrv.viewmodel;

import com.alibaba.fastjson.asm.Opcodes;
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
@DebugMetadata(c = "com.heytap.health.hrv.viewmodel.StressDataChartVM$fetchStatData$1", f = "StressDataChartVM.kt", i = {}, l = {Opcodes.FCMPL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class StressDataChartVM$fetchStatData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ long $startTime;
    int label;
    final /* synthetic */ StressDataChartVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StressDataChartVM$fetchStatData$1(StressDataChartVM stressDataChartVM, long j, long j2, Continuation<? super StressDataChartVM$fetchStatData$1> continuation) {
        super(2, continuation);
        this.this$0 = stressDataChartVM;
        this.$startTime = j;
        this.$endTime = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StressDataChartVM$fetchStatData$1(this.this$0, this.$startTime, this.$endTime, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StressDataChartVM$fetchStatData$1 stressDataChartVM$fetchStatData$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StressDetailRepository stressDetailRepository = this.this$0.mRepository;
            String str = this.this$0.ssoid;
            long j = this.$startTime;
            long j2 = this.$endTime;
            this.label = 1;
            stressDataChartVM$fetchStatData$1 = this;
            obj = StressDetailRepository.e(stressDetailRepository, str, j, j2, 0, stressDataChartVM$fetchStatData$1, 8, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            stressDataChartVM$fetchStatData$1 = this;
        }
        StressDataChartVM stressDataChartVM = stressDataChartVM$fetchStatData$1.this$0;
        List list = (List) obj;
        if (!list.isEmpty()) {
            stressDataChartVM._todayStat.postValue(list.get(0));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StressDataChartVM$fetchStatData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
