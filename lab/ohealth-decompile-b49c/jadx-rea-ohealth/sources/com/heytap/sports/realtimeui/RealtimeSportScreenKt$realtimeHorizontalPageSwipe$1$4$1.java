package com.heytap.sports.realtimeui;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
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
@DebugMetadata(c = "com.heytap.sports.realtimeui.RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$4$1", f = "RealtimeSportScreen.kt", i = {}, l = {1399}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Animatable<Float, AnimationVector1D> $pageOffset;
    final /* synthetic */ float $targetOffset;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$4$1(Animatable<Float, AnimationVector1D> animatable, float f, Continuation<? super RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$4$1> continuation) {
        super(2, continuation);
        this.$pageOffset = animatable;
        this.$targetOffset = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$4$1(this.$pageOffset, this.$targetOffset, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Animatable<Float, AnimationVector1D> animatable = this.$pageOffset;
            Float fBoxFloat = Boxing.boxFloat(this.$targetOffset);
            this.label = 1;
            if (animatable.snapTo(fBoxFloat, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
