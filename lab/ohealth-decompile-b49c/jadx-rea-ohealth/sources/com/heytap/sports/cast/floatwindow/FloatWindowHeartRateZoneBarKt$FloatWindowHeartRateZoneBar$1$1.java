package com.heytap.sports.cast.floatwindow;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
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
@DebugMetadata(c = "com.heytap.sports.cast.floatwindow.FloatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1", f = "FloatWindowHeartRateZoneBar.kt", i = {}, l = {51, 54}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class FloatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $activeIndex;
    final /* synthetic */ int $hr;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $progressAnim;
    final /* synthetic */ boolean $showTracker;
    final /* synthetic */ float $targetProgress;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1(boolean z, int i, int i2, Animatable<Float, AnimationVector1D> animatable, float f, Continuation<? super FloatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1> continuation) {
        super(2, continuation);
        this.$showTracker = z;
        this.$hr = i;
        this.$activeIndex = i2;
        this.$progressAnim = animatable;
        this.$targetProgress = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1(this.$showTracker, this.$hr, this.$activeIndex, this.$progressAnim, this.$targetProgress, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, null, null, r12, 12, null) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        if (r12.snapTo(r13, r12) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        if (!this.$showTracker || this.$hr <= 0 || this.$activeIndex < 0) {
            Animatable<Float, AnimationVector1D> animatable = this.$progressAnim;
            Float fBoxFloat = Boxing.boxFloat(this.$targetProgress);
            this.label = 1;
        } else {
            Animatable<Float, AnimationVector1D> animatable2 = this.$progressAnim;
            Float fBoxFloat2 = Boxing.boxFloat(this.$targetProgress);
            TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(300, 0, EasingKt.getFastOutSlowInEasing(), 2, null);
            this.label = 2;
        }
        return coroutine_suspended;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FloatWindowHeartRateZoneBarKt$FloatWindowHeartRateZoneBar$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
