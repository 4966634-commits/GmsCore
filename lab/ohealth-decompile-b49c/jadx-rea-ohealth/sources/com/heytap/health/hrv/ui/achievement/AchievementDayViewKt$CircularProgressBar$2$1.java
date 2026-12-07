package com.heytap.health.hrv.ui.achievement;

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
@DebugMetadata(c = "com.heytap.health.hrv.ui.achievement.AchievementDayViewKt$CircularProgressBar$2$1", f = "AchievementDayView.kt", i = {}, l = {368, 369, 372}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AchievementDayViewKt$CircularProgressBar$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Animatable<Float, AnimationVector1D> $animatable;
    final /* synthetic */ MutableState<Boolean> $entrancePlayed$delegate;
    final /* synthetic */ MutableState<Boolean> $pageResumed$delegate;
    final /* synthetic */ float $targetSweep;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AchievementDayViewKt$CircularProgressBar$2$1(Animatable<Float, AnimationVector1D> animatable, float f, MutableState<Boolean> mutableState, MutableState<Boolean> mutableState2, Continuation<? super AchievementDayViewKt$CircularProgressBar$2$1> continuation) {
        super(2, continuation);
        this.$animatable = animatable;
        this.$targetSweep = f;
        this.$pageResumed$delegate = mutableState;
        this.$entrancePlayed$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AchievementDayViewKt$CircularProgressBar$2$1(this.$animatable, this.$targetSweep, this.$pageResumed$delegate, this.$entrancePlayed$delegate, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r0, r3, r2, null, null, r10, 12, null) != r8) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a7, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r0, r4, r2, null, null, r10, 12, null) == r8) goto L29;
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
            if (!AchievementDayViewKt.a0(this.$pageResumed$delegate)) {
                return Unit.INSTANCE;
            }
            if (!AchievementDayViewKt.Y(this.$entrancePlayed$delegate)) {
                Animatable<Float, AnimationVector1D> animatable = this.$animatable;
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                this.label = 1;
                if (animatable.snapTo(fBoxFloat, this) != coroutine_suspended) {
                    Animatable<Float, AnimationVector1D> animatable2 = this.$animatable;
                    Float fBoxFloat2 = Boxing.boxFloat(this.$targetSweep);
                    TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(2000, 0, null, 6, null);
                    this.label = 2;
                }
            } else if (Math.abs(this.$animatable.getValue().floatValue() - this.$targetSweep) > 0.5f) {
                Animatable<Float, AnimationVector1D> animatable3 = this.$animatable;
                Float fBoxFloat3 = Boxing.boxFloat(this.$targetSweep);
                TweenSpec tweenSpecTween$default2 = AnimationSpecKt.tween$default(300, 0, null, 6, null);
                this.label = 3;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            Animatable<Float, AnimationVector1D> animatable22 = this.$animatable;
            Float fBoxFloat22 = Boxing.boxFloat(this.$targetSweep);
            TweenSpec tweenSpecTween$default3 = AnimationSpecKt.tween$default(2000, 0, null, 6, null);
            this.label = 2;
        } else if (i == 2) {
            ResultKt.throwOnFailure(obj);
            AchievementDayViewKt.Z(this.$entrancePlayed$delegate, true);
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AchievementDayViewKt$CircularProgressBar$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
