package com.heytap.sports.cast.floatwindow;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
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

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.cast.floatwindow.FloatWindowContentKt$FloatWindowContentBody$4$1$1", f = "FloatWindowContent.kt", i = {0}, l = {FitnessProto$FitnessCmdId.CMD_SLEEP_RR_INTERVAL_DATA_DETAIL_VALUE}, m = "invokeSuspend", n = {"$this$pointerInput"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class FloatWindowContentKt$FloatWindowContentBody$4$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<Float, Float, Unit> $onDrag;
    final /* synthetic */ Function0<Unit> $onDragEnd;
    final /* synthetic */ Function0<Unit> $onDragStart;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FloatWindowContentKt$FloatWindowContentBody$4$1$1(Function0<Unit> function0, Function0<Unit> function02, Function2<? super Float, ? super Float, Unit> function2, Continuation<? super FloatWindowContentKt$FloatWindowContentBody$4$1$1> continuation) {
        super(2, continuation);
        this.$onDragStart = function0;
        this.$onDragEnd = function02;
        this.$onDrag = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Function0 function0, Offset offset) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3(Function2 function2, PointerInputChange pointerInputChange, Offset offset) {
        pointerInputChange.consume();
        function2.invoke(Float.valueOf(Offset.m1818getXimpl(offset.getPackedValue())), Float.valueOf(Offset.m1819getYimpl(offset.getPackedValue())));
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FloatWindowContentKt$FloatWindowContentBody$4$1$1 floatWindowContentKt$FloatWindowContentBody$4$1$1 = new FloatWindowContentKt$FloatWindowContentBody$4$1$1(this.$onDragStart, this.$onDragEnd, this.$onDrag, continuation);
        floatWindowContentKt$FloatWindowContentBody$4$1$1.L$0 = obj;
        return floatWindowContentKt$FloatWindowContentBody$4$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((FloatWindowContentKt$FloatWindowContentBody$4$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Function0<Unit> function0 = this.$onDragStart;
            Function1 function1 = new Function1() { // from class: com.heytap.sports.cast.floatwindow.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return FloatWindowContentKt$FloatWindowContentBody$4$1$1.invokeSuspend$lambda$0(function0, (Offset) obj2);
                }
            };
            final Function0<Unit> function02 = this.$onDragEnd;
            Function0 function03 = new Function0() { // from class: com.heytap.sports.cast.floatwindow.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FloatWindowContentKt$FloatWindowContentBody$4$1$1.invokeSuspend$lambda$1(function02);
                }
            };
            final Function0<Unit> function04 = this.$onDragEnd;
            Function0 function05 = new Function0() { // from class: com.heytap.sports.cast.floatwindow.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FloatWindowContentKt$FloatWindowContentBody$4$1$1.invokeSuspend$lambda$2(function04);
                }
            };
            final Function2<Float, Float, Unit> function2 = this.$onDrag;
            Function2 function22 = new Function2() { // from class: com.heytap.sports.cast.floatwindow.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FloatWindowContentKt$FloatWindowContentBody$4$1$1.invokeSuspend$lambda$3(function2, (PointerInputChange) obj2, (Offset) obj3);
                }
            };
            this.L$0 = SpillingKt.nullOutSpilledVariable(pointerInputScope);
            this.label = 1;
            if (DragGestureDetectorKt.detectDragGestures(pointerInputScope, function1, function03, function05, function22, this) == coroutine_suspended) {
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
