package com.heytap.sports.realtimeui;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.TweenSpec;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.realtimeui.RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1", f = "RealtimeSportScreen.kt", i = {}, l = {1377, 1383}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RealtimePageSettleDirection $direction;
    final /* synthetic */ Function0<Unit> $onSwipeLeft;
    final /* synthetic */ Function0<Unit> $onSwipeRight;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $pageOffset;
    final /* synthetic */ float $targetOffset;
    int label;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RealtimePageSettleDirection.values().length];
            try {
                iArr[RealtimePageSettleDirection.PREVIOUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RealtimePageSettleDirection.CURRENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RealtimePageSettleDirection.NEXT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1(Animatable<Float, AnimationVector1D> animatable, float f, RealtimePageSettleDirection realtimePageSettleDirection, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1> continuation) {
        super(2, continuation);
        this.$pageOffset = animatable;
        this.$targetOffset = f;
        this.$direction = realtimePageSettleDirection;
        this.$onSwipeRight = function0;
        this.$onSwipeLeft = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1(this.$pageOffset, this.$targetOffset, this.$direction, this.$onSwipeRight, this.$onSwipeLeft, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        if (r12.snapTo(r13, r9) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1 realtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Animatable<Float, AnimationVector1D> animatable = this.$pageOffset;
            Float fBoxFloat = Boxing.boxFloat(this.$targetOffset);
            TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(180, 0, null, 6, null);
            this.label = 1;
            realtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1 = this;
            if (Animatable.animateTo$default(animatable, fBoxFloat, tweenSpecTween$default, null, null, realtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1, 12, null) != coroutine_suspended) {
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
        ResultKt.throwOnFailure(obj);
        realtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1 = this;
        int i2 = a.$EnumSwitchMapping$0[realtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1.$direction.ordinal()];
        if (i2 == 1) {
            realtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1.$onSwipeRight.invoke();
        } else if (i2 != 2) {
            if (i2 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            realtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1.$onSwipeLeft.invoke();
        }
        Animatable<Float, AnimationVector1D> animatable2 = realtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1.$pageOffset;
        Float fBoxFloat2 = Boxing.boxFloat(0.0f);
        realtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1.label = 2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
