package com.heytap.health.step.detail.ui.stephistory2.fragment;

import com.oplus.aiunit.vision.f2b;
import java.time.LocalDate;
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
@DebugMetadata(c = "com.heytap.health.step.detail.ui.stephistory2.fragment.StepDetailDayFrag$onClickDate$1", f = "StepDetailDayFrag.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class StepDetailDayFrag$onClickDate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LocalDate $date;
    int label;
    final /* synthetic */ StepDetailDayFrag this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepDetailDayFrag$onClickDate$1(StepDetailDayFrag stepDetailDayFrag, LocalDate localDate, Continuation<? super StepDetailDayFrag$onClickDate$1> continuation) {
        super(2, continuation);
        this.this$0 = stepDetailDayFrag;
        this.$date = localDate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StepDetailDayFrag$onClickDate$1(this.this$0, this.$date, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.Q4(this.$date);
        this.this$0.getDetailViewModel().c0(this.$date);
        this.this$0.getDetailViewModel().a0(this.$date);
        f2b.o("StepDetailDayFrag", "onClickDate date:" + this.$date + "，viewpager curItem:" + this.this$0.P3());
        this.this$0.getDetailViewModel().U0(this.$date);
        f2b.o("StepDetailDayFrag", "refreshItem curItem:" + this.this$0.P3() + ",now date:" + this.$date);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StepDetailDayFrag$onClickDate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
