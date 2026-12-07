package com.heytap.health.sunshine.ui.compose;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.sunshine.ui.compose.RoundProgressViewKt$RoundProgressBarCompose$1$1", f = "RoundProgressView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class RoundProgressViewKt$RoundProgressBarCompose$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $allSweepAngle;
    final /* synthetic */ MutableState<Long> $duration;
    final /* synthetic */ float $progress;
    final /* synthetic */ MutableState<Float> $sweepAngle;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundProgressViewKt$RoundProgressBarCompose$1$1(float f, MutableState<Float> mutableState, float f2, MutableState<Long> mutableState2, Continuation<? super RoundProgressViewKt$RoundProgressBarCompose$1$1> continuation) {
        super(2, continuation);
        this.$progress = f;
        this.$sweepAngle = mutableState;
        this.$allSweepAngle = f2;
        this.$duration = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RoundProgressViewKt$RoundProgressBarCompose$1$1(this.$progress, this.$sweepAngle, this.$allSweepAngle, this.$duration, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        float f = this.$progress;
        if (f > 3.0f) {
            f = (f % 1) + 2.0f;
        }
        this.$sweepAngle.setValue(Boxing.boxFloat(this.$allSweepAngle * f));
        this.$duration.setValue(Boxing.boxLong(RoundProgressViewKt.h(f)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RoundProgressViewKt$RoundProgressBarCompose$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
