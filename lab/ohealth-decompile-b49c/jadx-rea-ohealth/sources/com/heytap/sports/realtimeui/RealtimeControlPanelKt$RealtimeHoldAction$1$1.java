package com.heytap.sports.realtimeui;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.runtime.MutableState;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.realtimeui.RealtimeControlPanelKt$RealtimeHoldAction$1$1", f = "RealtimeControlPanel.kt", i = {}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.OPEN_WATER_SWIMMING_VALUE, 813, 814, 818, 821}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class RealtimeControlPanelKt$RealtimeHoldAction$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ Function0<Unit> $onConfirmed;
    final /* synthetic */ MutableState<Boolean> $pressed$delegate;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $progress;
    final /* synthetic */ Float $progressOverride;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeControlPanelKt$RealtimeHoldAction$1$1(Float f, Animatable<Float, AnimationVector1D> animatable, boolean z, Function0<Unit> function0, MutableState<Boolean> mutableState, Continuation<? super RealtimeControlPanelKt$RealtimeHoldAction$1$1> continuation) {
        super(2, continuation);
        this.$progressOverride = f;
        this.$progress = animatable;
        this.$enabled = z;
        this.$onConfirmed = function0;
        this.$pressed$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RealtimeControlPanelKt$RealtimeHoldAction$1$1(this.$progressOverride, this.$progress, this.$enabled, this.$onConfirmed, this.$pressed$delegate, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (r1.snapTo(r0, r13) == r8) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b4, code lost:
    
        if (r0.snapTo(r1, r13) == r8) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d5, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r0, r2, r1, null, null, r13, 12, null) == r8) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Animatable<Float, AnimationVector1D> animatable;
        Float fBoxFloat;
        TweenSpec tweenSpecTween$default;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Float f = this.$progressOverride;
            if (f != null) {
                Animatable<Float, AnimationVector1D> animatable2 = this.$progress;
                Float fBoxFloat2 = Boxing.boxFloat(RangesKt.coerceIn(f.floatValue(), 0.0f, 1.0f));
                this.label = 1;
            } else if (RealtimeControlPanelKt.x0(this.$pressed$delegate) && this.$enabled) {
                Animatable<Float, AnimationVector1D> animatable3 = this.$progress;
                Float fBoxFloat3 = Boxing.boxFloat(0.0f);
                this.label = 2;
                if (animatable3.snapTo(fBoxFloat3, this) != coroutine_suspended) {
                    animatable = this.$progress;
                    fBoxFloat = Boxing.boxFloat(1.0f);
                    tweenSpecTween$default = AnimationSpecKt.tween$default(900, 0, null, 6, null);
                    this.label = 3;
                    if (Animatable.animateTo$default(animatable, fBoxFloat, tweenSpecTween$default, null, null, this, 12, null) != coroutine_suspended) {
                    }
                }
            } else {
                Animatable<Float, AnimationVector1D> animatable4 = this.$progress;
                Float fBoxFloat4 = Boxing.boxFloat(0.0f);
                TweenSpec tweenSpecTween$default2 = AnimationSpecKt.tween$default(180, 0, null, 6, null);
                this.label = 5;
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        if (i == 2) {
            ResultKt.throwOnFailure(obj);
            animatable = this.$progress;
            fBoxFloat = Boxing.boxFloat(1.0f);
            tweenSpecTween$default = AnimationSpecKt.tween$default(900, 0, null, 6, null);
            this.label = 3;
            if (Animatable.animateTo$default(animatable, fBoxFloat, tweenSpecTween$default, null, null, this, 12, null) != coroutine_suspended) {
                if (RealtimeControlPanelKt.x0(this.$pressed$delegate)) {
                }
                Unit unit = Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (i == 3) {
            ResultKt.throwOnFailure(obj);
            if (RealtimeControlPanelKt.x0(this.$pressed$delegate)) {
                RealtimeControlPanelKt.y0(this.$pressed$delegate, false);
                this.$onConfirmed.invoke();
                Animatable<Float, AnimationVector1D> animatable5 = this.$progress;
                Float fBoxFloat5 = Boxing.boxFloat(0.0f);
                this.label = 4;
            }
            Unit unit2 = Unit.INSTANCE;
        } else if (i == 4) {
            ResultKt.throwOnFailure(obj);
            Unit unit22 = Unit.INSTANCE;
        } else {
            if (i != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RealtimeControlPanelKt$RealtimeHoldAction$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
