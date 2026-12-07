package com.heytap.sports.cast.floatwindow;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.cast.floatwindow.FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1", f = "FloatWindowOpacitySlider.kt", i = {0}, l = {55}, m = "invokeSuspend", n = {"$this$pointerInput"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Function1<Float, Unit>> $latestOnChange$delegate;
    final /* synthetic */ State<Function0<Unit>> $latestOnFinished$delegate;
    final /* synthetic */ float $max;
    final /* synthetic */ float $min;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1(State<? extends Function1<? super Float, Unit>> state, float f, float f2, State<? extends Function0<Unit>> state2, Continuation<? super FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1> continuation) {
        super(2, continuation);
        this.$latestOnChange$delegate = state;
        this.$min = f;
        this.$max = f2;
        this.$latestOnFinished$delegate = state2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(State state, PointerInputScope pointerInputScope, float f, float f2, Offset offset) {
        FloatWindowOpacitySliderKt.d(state).invoke(Float.valueOf(invokeSuspend$valueAt(pointerInputScope, f, f2, Offset.m1818getXimpl(offset.getPackedValue()))));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(State state) {
        FloatWindowOpacitySliderKt.e(state).invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(State state) {
        FloatWindowOpacitySliderKt.e(state).invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3(State state, PointerInputScope pointerInputScope, float f, float f2, PointerInputChange pointerInputChange, float f3) {
        pointerInputChange.consume();
        FloatWindowOpacitySliderKt.d(state).invoke(Float.valueOf(invokeSuspend$valueAt(pointerInputScope, f, f2, Offset.m1818getXimpl(pointerInputChange.getPosition()))));
        return Unit.INSTANCE;
    }

    private static final float invokeSuspend$valueAt(PointerInputScope pointerInputScope, float f, float f2, float f3) {
        return f + (RangesKt.coerceIn(f3 / IntSize.m4540getWidthimpl(pointerInputScope.getBoundsSize()), 0.0f, 1.0f) * (f2 - f));
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1 floatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1 = new FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1(this.$latestOnChange$delegate, this.$min, this.$max, this.$latestOnFinished$delegate, continuation);
        floatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1.L$0 = obj;
        return floatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final State<Function1<Float, Unit>> state = this.$latestOnChange$delegate;
            final float f = this.$min;
            final float f2 = this.$max;
            Function1 function1 = new Function1() { // from class: com.heytap.sports.cast.floatwindow.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1.invokeSuspend$lambda$0(state, pointerInputScope, f, f2, (Offset) obj2);
                }
            };
            final State<Function0<Unit>> state2 = this.$latestOnFinished$delegate;
            Function0 function0 = new Function0() { // from class: com.heytap.sports.cast.floatwindow.q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1.invokeSuspend$lambda$1(state2);
                }
            };
            final State<Function0<Unit>> state3 = this.$latestOnFinished$delegate;
            Function0 function02 = new Function0() { // from class: com.heytap.sports.cast.floatwindow.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1.invokeSuspend$lambda$2(state3);
                }
            };
            final State<Function1<Float, Unit>> state4 = this.$latestOnChange$delegate;
            final float f3 = this.$min;
            final float f4 = this.$max;
            Function2 function2 = new Function2() { // from class: com.heytap.sports.cast.floatwindow.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FloatWindowOpacitySliderKt$FloatWindowOpacitySlider$1$1.invokeSuspend$lambda$3(state4, pointerInputScope, f3, f4, (PointerInputChange) obj2, ((Float) obj3).floatValue());
                }
            };
            this.L$0 = SpillingKt.nullOutSpilledVariable(pointerInputScope);
            this.label = 1;
            if (DragGestureDetectorKt.detectHorizontalDragGestures(pointerInputScope, function1, function0, function02, function2, this) == coroutine_suspended) {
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
