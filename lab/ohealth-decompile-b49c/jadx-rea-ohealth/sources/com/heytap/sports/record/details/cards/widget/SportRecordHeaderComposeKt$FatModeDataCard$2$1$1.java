package com.heytap.sports.record.details.cards.widget;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.TweenSpec;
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
@DebugMetadata(c = "com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt$FatModeDataCard$2$1$1", f = "SportRecordHeaderCompose.kt", i = {0, 1}, l = {496, 499}, m = "invokeSuspend", n = {"widthPx", "widthPx"}, s = {"I$0", "I$0"})
/* loaded from: classes7.dex */
public final class SportRecordHeaderComposeKt$FatModeDataCard$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $card2Width;
    final /* synthetic */ float $efficiencyTarget;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $flameJetProgress;
    int I$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordHeaderComposeKt$FatModeDataCard$2$1$1(MutableState<Integer> mutableState, Animatable<Float, AnimationVector1D> animatable, float f, Continuation<? super SportRecordHeaderComposeKt$FatModeDataCard$2$1$1> continuation) {
        super(2, continuation);
        this.$card2Width = mutableState;
        this.$flameJetProgress = animatable;
        this.$efficiencyTarget = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordHeaderComposeKt$FatModeDataCard$2$1$1(this.$card2Width, this.$flameJetProgress, this.$efficiencyTarget, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0072, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r1, r10, r4, null, null, r9, 12, null) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            iIntValue = this.$card2Width.getValue().intValue();
            if (iIntValue <= 0) {
                return Unit.INSTANCE;
            }
            Animatable<Float, AnimationVector1D> animatable = this.$flameJetProgress;
            Float fBoxFloat = Boxing.boxFloat(0.0f);
            this.I$0 = iIntValue;
            this.label = 1;
            if (animatable.snapTo(fBoxFloat, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        iIntValue = this.I$0;
        ResultKt.throwOnFailure(obj);
        float f = this.$efficiencyTarget;
        if (f <= 0.0f) {
            return Unit.INSTANCE;
        }
        int i2 = iIntValue;
        Animatable<Float, AnimationVector1D> animatable2 = this.$flameJetProgress;
        Float fBoxFloat2 = Boxing.boxFloat(f);
        TweenSpec tweenSpecTween = AnimationSpecKt.tween(1800, 500, SportRecordHeaderComposeKt.e);
        this.I$0 = i2;
        this.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordHeaderComposeKt$FatModeDataCard$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
