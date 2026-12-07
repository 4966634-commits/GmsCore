package com.heytap.sporthealth.blib.compose.modifier;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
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
@DebugMetadata(c = "com.heytap.sporthealth.blib.compose.modifier.OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreScroll$1", f = "OverScrollModifier.kt", i = {}, l = {109}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreScroll$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreScroll$1(OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1 overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1, Continuation<? super OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreScroll$1> continuation) {
        super(2, continuation);
        this.this$0 = overScrollModifierKt$overScrollVertical$2$nestedConnection$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreScroll$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Animatable<Float, AnimationVector1D> animatableC = this.this$0.c();
            this.label = 1;
            if (animatableC.stop(this) == coroutine_suspended) {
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
        return ((OverScrollModifierKt$overScrollVertical$2$nestedConnection$1$1$onPreScroll$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
