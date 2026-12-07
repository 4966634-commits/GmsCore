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
@DebugMetadata(c = "com.heytap.sports.record.details.cards.widget.SportRecordHeaderComposeKt$FatModeDataCard$2$4$1$1", f = "SportRecordHeaderCompose.kt", i = {}, l = {678, 681, 682}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class SportRecordHeaderComposeKt$FatModeDataCard$2$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Integer> $card2Width;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $highlightAlpha;
    final /* synthetic */ boolean $shouldPlayFlameAnim;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportRecordHeaderComposeKt$FatModeDataCard$2$4$1$1(MutableState<Integer> mutableState, boolean z, Animatable<Float, AnimationVector1D> animatable, Continuation<? super SportRecordHeaderComposeKt$FatModeDataCard$2$4$1$1> continuation) {
        super(2, continuation);
        this.$card2Width = mutableState;
        this.$shouldPlayFlameAnim = z;
        this.$highlightAlpha = animatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SportRecordHeaderComposeKt$FatModeDataCard$2$4$1$1(this.$card2Width, this.$shouldPlayFlameAnim, this.$highlightAlpha, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r3, r4, r5, null, null, r11, 12, null) != r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
    
        if (r11.snapTo(r12, r11) == r0) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.$card2Width.getValue().intValue() <= 0 || !this.$shouldPlayFlameAnim) {
                Animatable<Float, AnimationVector1D> animatable = this.$highlightAlpha;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                this.label = 1;
            } else {
                Animatable<Float, AnimationVector1D> animatable2 = this.$highlightAlpha;
                Float fBoxFloat2 = Boxing.boxFloat(0.0f);
                this.label = 2;
                if (animatable2.snapTo(fBoxFloat2, this) != coroutine_suspended) {
                    Animatable<Float, AnimationVector1D> animatable3 = this.$highlightAlpha;
                    Float fBoxFloat3 = Boxing.boxFloat(1.0f);
                    TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(500, 0, null, 6, null);
                    this.label = 3;
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        if (i != 2) {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        Animatable<Float, AnimationVector1D> animatable32 = this.$highlightAlpha;
        Float fBoxFloat32 = Boxing.boxFloat(1.0f);
        TweenSpec tweenSpecTween$default2 = AnimationSpecKt.tween$default(500, 0, null, 6, null);
        this.label = 3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SportRecordHeaderComposeKt$FatModeDataCard$2$4$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
