package com.heytap.sports.cast.phone;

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
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.cast.phone.PhoneFloatWindowContentKt$PhoneFloatDataCard$1$1", f = "PhoneFloatWindowContent.kt", i = {0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_DOUBLE_CLICK_VOICE_BROADCAST_VALUE}, m = "invokeSuspend", n = {"$this$pointerInput"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class PhoneFloatWindowContentKt$PhoneFloatDataCard$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<Float, Float, Unit> $onDrag;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PhoneFloatWindowContentKt$PhoneFloatDataCard$1$1(Function2<? super Float, ? super Float, Unit> function2, Continuation<? super PhoneFloatWindowContentKt$PhoneFloatDataCard$1$1> continuation) {
        super(2, continuation);
        this.$onDrag = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Function2 function2, PointerInputChange pointerInputChange, Offset offset) {
        pointerInputChange.consume();
        function2.invoke(Float.valueOf(Offset.m1818getXimpl(offset.getPackedValue())), Float.valueOf(Offset.m1819getYimpl(offset.getPackedValue())));
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhoneFloatWindowContentKt$PhoneFloatDataCard$1$1 phoneFloatWindowContentKt$PhoneFloatDataCard$1$1 = new PhoneFloatWindowContentKt$PhoneFloatDataCard$1$1(this.$onDrag, continuation);
        phoneFloatWindowContentKt$PhoneFloatDataCard$1$1.L$0 = obj;
        return phoneFloatWindowContentKt$PhoneFloatDataCard$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((PhoneFloatWindowContentKt$PhoneFloatDataCard$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Function2<Float, Float, Unit> function2 = this.$onDrag;
            Function2 function22 = new Function2() { // from class: com.heytap.sports.cast.phone.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return PhoneFloatWindowContentKt$PhoneFloatDataCard$1$1.invokeSuspend$lambda$0(function2, (PointerInputChange) obj2, (Offset) obj3);
                }
            };
            this.L$0 = SpillingKt.nullOutSpilledVariable(pointerInputScope);
            this.label = 1;
            if (DragGestureDetectorKt.detectDragGestures$default(pointerInputScope, null, null, null, function22, this, 7, null) == coroutine_suspended) {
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
