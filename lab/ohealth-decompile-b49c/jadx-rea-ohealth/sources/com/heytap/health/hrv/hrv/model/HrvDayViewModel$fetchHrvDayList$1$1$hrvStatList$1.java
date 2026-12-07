package com.heytap.health.hrv.hrv.model;

import com.heytap.databaseengine.model.physicalMental.PhysicalMentalStat;
import com.heytap.health.hrv.hrv.util.HrvDataType;
import com.oplus.aiunit.vision.ocd;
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

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/heytap/databaseengine/model/physicalMental/PhysicalMentalStat;", "<anonymous>", "(Lkotlinx/coroutines/CoroutineScope;)Lcom/oplus/aiunit/vision/ocd;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.heytap.health.hrv.hrv.model.HrvDayViewModel$fetchHrvDayList$1$1$hrvStatList$1", f = "HrvDayViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class HrvDayViewModel$fetchHrvDayList$1$1$hrvStatList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ocd<List<PhysicalMentalStat>>>, Object> {
    final /* synthetic */ HrvDataType $hrvDataType;
    final /* synthetic */ long $maxTime;
    final /* synthetic */ long $minTime;
    int label;
    final /* synthetic */ HrvDayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HrvDayViewModel$fetchHrvDayList$1$1$hrvStatList$1(HrvDayViewModel hrvDayViewModel, long j, long j2, HrvDataType hrvDataType, Continuation<? super HrvDayViewModel$fetchHrvDayList$1$1$hrvStatList$1> continuation) {
        super(2, continuation);
        this.this$0 = hrvDayViewModel;
        this.$minTime = j;
        this.$maxTime = j2;
        this.$hrvDataType = hrvDataType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HrvDayViewModel$fetchHrvDayList$1$1$hrvStatList$1(this.this$0, this.$minTime, this.$maxTime, this.$hrvDataType, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.repository.c(this.$minTime, this.$maxTime, 4, this.$hrvDataType);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ocd<List<PhysicalMentalStat>>> continuation) {
        return ((HrvDayViewModel$fetchHrvDayList$1$1$hrvStatList$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
