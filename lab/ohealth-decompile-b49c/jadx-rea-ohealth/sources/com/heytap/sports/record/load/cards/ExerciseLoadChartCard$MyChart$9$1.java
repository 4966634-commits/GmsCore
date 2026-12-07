package com.heytap.sports.record.load.cards;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.heytap.sports.record.load.cards.ExerciseLoadChartCard$MyChart$9$1;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.y6a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.record.load.cards.ExerciseLoadChartCard$MyChart$9$1", f = "ExerciseLoadChartCard.kt", i = {0}, l = {313}, m = "invokeSuspend", n = {"$this$pointerInput"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class ExerciseLoadChartCard$MyChart$9$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Float, Unit> $dealTouch;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ExerciseLoadChartCard this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.load.cards.ExerciseLoadChartCard$MyChart$9$1$1", f = "ExerciseLoadChartCard.kt", i = {0, 1, 1}, l = {TypedValues.AttributesType.TYPE_PATH_ROTATE, y6a.PRIORITY_HIGH_20}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope", "down"}, s = {"L$0", "L$0", "L$1"})
    /* renamed from: com.heytap.sports.record.load.cards.ExerciseLoadChartCard$MyChart$9$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Float, Unit> $dealTouch;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ ExerciseLoadChartCard this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(ExerciseLoadChartCard exerciseLoadChartCard, Function1<? super Float, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = exerciseLoadChartCard;
            this.$dealTouch = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(ExerciseLoadChartCard exerciseLoadChartCard, Function1 function1, PointerInputChange pointerInputChange) {
            f2b.o("ExerciseLoadChartCard", exerciseLoadChartCard.getPage() + " awaitPointerEventScope onDrag:" + Offset.m1826toStringimpl(pointerInputChange.getPosition()));
            function1.invoke(Float.valueOf(Offset.m1818getXimpl(pointerInputChange.getPosition())));
            pointerInputChange.consume();
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$dealTouch, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x008c, code lost:
        
            if (androidx.compose.foundation.gestures.DragGestureDetectorKt.m340dragjO51t88(r1, r2, r6, r4) != r0) goto L17;
         */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[PHI: r4 r11
  0x0041: PHI (r4v0 com.heytap.sports.record.load.cards.ExerciseLoadChartCard$MyChart$9$1$1) = 
  (r4v1 com.heytap.sports.record.load.cards.ExerciseLoadChartCard$MyChart$9$1$1)
  (r4v3 com.heytap.sports.record.load.cards.ExerciseLoadChartCard$MyChart$9$1$1)
 binds: [B:12:0x003e, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x0041: PHI (r11v1 java.lang.Object) = (r11v4 java.lang.Object), (r11v0 java.lang.Object) binds: [B:12:0x003e, B:9:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x008c -> B:17:0x008f). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = awaitPointerEventScope;
                this.L$1 = null;
                this.label = 1;
                anonymousClass1 = this;
                obj = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, anonymousClass1, 2, null);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                anonymousClass1 = this;
                f2b.o("ExerciseLoadChartCard", anonymousClass1.this$0.getPage() + " awaitPointerEventScope while end");
                this = anonymousClass1;
                this.L$0 = awaitPointerEventScope;
                this.L$1 = null;
                this.label = 1;
                anonymousClass1 = this;
                obj = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, anonymousClass1, 2, null);
                if (obj != coroutine_suspended) {
                    PointerInputChange pointerInputChange = (PointerInputChange) obj;
                    f2b.o("ExerciseLoadChartCard", anonymousClass1.this$0.getPage() + " awaitPointerEventScope onDragStart:" + pointerInputChange);
                    anonymousClass1.$dealTouch.invoke(Boxing.boxFloat(Offset.m1818getXimpl(pointerInputChange.getPosition())));
                    long id = pointerInputChange.getId();
                    final ExerciseLoadChartCard exerciseLoadChartCard = anonymousClass1.this$0;
                    final Function1<Float, Unit> function1 = anonymousClass1.$dealTouch;
                    Function1 function12 = new Function1() { // from class: com.heytap.sports.record.load.cards.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ExerciseLoadChartCard$MyChart$9$1.AnonymousClass1.invokeSuspend$lambda$0(exerciseLoadChartCard, function1, (PointerInputChange) obj2);
                        }
                    };
                    anonymousClass1.L$0 = awaitPointerEventScope;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(pointerInputChange);
                    anonymousClass1.label = 2;
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
            anonymousClass1 = this;
            PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
            f2b.o("ExerciseLoadChartCard", anonymousClass1.this$0.getPage() + " awaitPointerEventScope onDragStart:" + pointerInputChange2);
            anonymousClass1.$dealTouch.invoke(Boxing.boxFloat(Offset.m1818getXimpl(pointerInputChange2.getPosition())));
            long id2 = pointerInputChange2.getId();
            final ExerciseLoadChartCard exerciseLoadChartCard2 = anonymousClass1.this$0;
            final Function1 function13 = anonymousClass1.$dealTouch;
            Function1 function122 = new Function1() { // from class: com.heytap.sports.record.load.cards.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ExerciseLoadChartCard$MyChart$9$1.AnonymousClass1.invokeSuspend$lambda$0(exerciseLoadChartCard2, function13, (PointerInputChange) obj2);
                }
            };
            anonymousClass1.L$0 = awaitPointerEventScope;
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(pointerInputChange2);
            anonymousClass1.label = 2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExerciseLoadChartCard$MyChart$9$1(ExerciseLoadChartCard exerciseLoadChartCard, Function1<? super Float, Unit> function1, Continuation<? super ExerciseLoadChartCard$MyChart$9$1> continuation) {
        super(2, continuation);
        this.this$0 = exerciseLoadChartCard;
        this.$dealTouch = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ExerciseLoadChartCard$MyChart$9$1 exerciseLoadChartCard$MyChart$9$1 = new ExerciseLoadChartCard$MyChart$9$1(this.this$0, this.$dealTouch, continuation);
        exerciseLoadChartCard$MyChart$9$1.L$0 = obj;
        return exerciseLoadChartCard$MyChart$9$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((ExerciseLoadChartCard$MyChart$9$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$dealTouch, null);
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
