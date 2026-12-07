package com.heytap.sports.record.load.cards;

import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.HapticFeedbackType;
import com.oplus.aiunit.vision.f2b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.load.cards.ExerciseLoadChartCard$MyChart$7$1", f = "ExerciseLoadChartCard.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ExerciseLoadChartCard$MyChart$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ HapticFeedback $haptic;
    int label;
    final /* synthetic */ ExerciseLoadChartCard this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExerciseLoadChartCard$MyChart$7$1(ExerciseLoadChartCard exerciseLoadChartCard, HapticFeedback hapticFeedback, Continuation<? super ExerciseLoadChartCard$MyChart$7$1> continuation) {
        super(2, continuation);
        this.this$0 = exerciseLoadChartCard;
        this.$haptic = hapticFeedback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ExerciseLoadChartCard$MyChart$7$1(this.this$0, this.$haptic, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        f2b.o("ExerciseLoadChartCard", this.this$0.getPage() + " LaunchedEffect HapticFeedback:" + this.this$0.clickMarker.getValue() + "}");
        if (!Intrinsics.areEqual(this.this$0.clickMarker.getValue(), ExerciseLoadChartCard.D) && ((Boolean) this.this$0.isUserInteraction.getValue()).booleanValue()) {
            f2b.o("ExerciseLoadChartCard", this.this$0.getPage() + " marker is not null:performHapticFeedback");
            this.$haptic.mo2724performHapticFeedbackCdsT49E(HapticFeedbackType.INSTANCE.m2732getLongPress5zf0vsI());
        }
        this.this$0.isUserInteraction.setValue(Boxing.boxBoolean(false));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ExerciseLoadChartCard$MyChart$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
