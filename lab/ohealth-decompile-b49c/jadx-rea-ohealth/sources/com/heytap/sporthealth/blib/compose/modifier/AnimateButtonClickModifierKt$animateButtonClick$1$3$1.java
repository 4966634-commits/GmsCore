package com.heytap.sporthealth.blib.compose.modifier;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt$animateButtonClick$1$3$1", f = "AnimateButtonClickModifier.kt", i = {0}, l = {57}, m = "invokeSuspend", n = {"$this$pointerInput"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class AnimateButtonClickModifierKt$animateButtonClick$1$3$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<AnimationButtonState> $buttonState$delegate;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt$animateButtonClick$1$3$1$1", f = "AnimateButtonClickModifier.kt", i = {0, 1}, l = {59, 62}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope"}, s = {"L$0", "L$0"})
    /* renamed from: com.heytap.sporthealth.blib.compose.modifier.AnimateButtonClickModifierKt$animateButtonClick$1$3$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MutableState<AnimationButtonState> $buttonState$delegate;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MutableState<AnimationButtonState> mutableState, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$buttonState$delegate = mutableState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$buttonState$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableState<AnimationButtonState> mutableState;
            AnimationButtonState animationButtonState;
            AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableState<AnimationButtonState> mutableState2 = this.$buttonState$delegate;
                if (AnimateButtonClickModifierKt.h(mutableState2) == AnimationButtonState.Pressed) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(awaitPointerEventScope);
                    this.L$1 = mutableState2;
                    this.label = 1;
                    if (TapGestureDetectorKt.waitForUpOrCancellation$default(awaitPointerEventScope, null, this, 1, null) != coroutine_suspended) {
                        mutableState = mutableState2;
                        animationButtonState = AnimationButtonState.Idle;
                    }
                } else {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(awaitPointerEventScope);
                    this.L$1 = mutableState2;
                    this.label = 2;
                    if (TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, this, 3, null) != coroutine_suspended) {
                        mutableState = mutableState2;
                        animationButtonState = AnimationButtonState.Pressed;
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                mutableState = (MutableState) this.L$1;
                ResultKt.throwOnFailure(obj);
                animationButtonState = AnimationButtonState.Idle;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableState = (MutableState) this.L$1;
                ResultKt.throwOnFailure(obj);
                animationButtonState = AnimationButtonState.Pressed;
            }
            AnimateButtonClickModifierKt.i(mutableState, animationButtonState);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimateButtonClickModifierKt$animateButtonClick$1$3$1(MutableState<AnimationButtonState> mutableState, Continuation<? super AnimateButtonClickModifierKt$animateButtonClick$1$3$1> continuation) {
        super(2, continuation);
        this.$buttonState$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AnimateButtonClickModifierKt$animateButtonClick$1$3$1 animateButtonClickModifierKt$animateButtonClick$1$3$1 = new AnimateButtonClickModifierKt$animateButtonClick$1$3$1(this.$buttonState$delegate, continuation);
        animateButtonClickModifierKt$animateButtonClick$1$3$1.L$0 = obj;
        return animateButtonClickModifierKt$animateButtonClick$1$3$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((AnimateButtonClickModifierKt$animateButtonClick$1$3$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$buttonState$delegate, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(pointerInputScope);
            this.label = 1;
            if (pointerInputScope.awaitPointerEventScope(anonymousClass1, this) == coroutine_suspended) {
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
}
