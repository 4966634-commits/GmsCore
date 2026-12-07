package com.heytap.sports.record.details.cards;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@DebugMetadata(c = "com.heytap.sports.record.details.cards.ExerciseIntensityCardKt$DrawProgressBar$1$1", f = "ExerciseIntensityCard.kt", i = {0}, l = {673}, m = "invokeSuspend", n = {"$this$pointerInput"}, s = {"L$0"})
/* loaded from: classes7.dex */
public final class ExerciseIntensityCardKt$DrawProgressBar$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Boolean, Unit> $onPressed;
    final /* synthetic */ SnapshotStateList<Float> $scaleXList;
    final /* synthetic */ Function2<List<Float>, Float, Unit> $touchCheck;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.sports.record.details.cards.ExerciseIntensityCardKt$DrawProgressBar$1$1$1", f = "ExerciseIntensityCard.kt", i = {0, 1, 1, 1, 1, 1}, l = {674, 683}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "firstDown", NotificationCompat.CATEGORY_EVENT, "change", "x"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "F$0"})
    /* renamed from: com.heytap.sports.record.details.cards.ExerciseIntensityCardKt$DrawProgressBar$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $onPressed;
        final /* synthetic */ SnapshotStateList<Float> $scaleXList;
        final /* synthetic */ Function2<List<Float>, Float, Unit> $touchCheck;
        float F$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Boolean, Unit> function1, Function2<? super List<Float>, ? super Float, Unit> function2, SnapshotStateList<Float> snapshotStateList, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onPressed = function1;
            this.$touchCheck = function2;
            this.$scaleXList = snapshotStateList;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onPressed, this.$touchCheck, this.$scaleXList, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
        
            if (r12 == r0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x008e, code lost:
        
            if (r12 != r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0090, code lost:
        
            return r0;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008e -> B:22:0x0091). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            float f;
            PointerInputChange pointerInputChange;
            PointerEvent pointerEvent;
            PointerInputChange pointerInputChange2;
            AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = awaitPointerEventScope;
                this.label = 1;
                anonymousClass1 = this;
                obj = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, anonymousClass1, 3, null);
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
                anonymousClass1 = this;
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f = this.F$0;
                pointerInputChange = (PointerInputChange) this.L$1;
                ResultKt.throwOnFailure(obj);
                anonymousClass1 = this;
                pointerEvent = (PointerEvent) obj;
                pointerInputChange2 = (PointerInputChange) CollectionsKt.firstOrNull((List) pointerEvent.getChanges());
                if (pointerInputChange2 != null) {
                    anonymousClass1.$touchCheck.invoke(anonymousClass1.$scaleXList, Boxing.boxFloat(Offset.m1818getXimpl(pointerInputChange2.getPosition())));
                }
                if (pointerInputChange2 != null && PointerEventKt.changedToUp(pointerInputChange2)) {
                    Function1<Boolean, Unit> function1 = anonymousClass1.$onPressed;
                    if (function1 != null) {
                        function1.invoke(Boxing.boxBoolean(false));
                    }
                    return Unit.INSTANCE;
                }
                anonymousClass1.L$0 = awaitPointerEventScope;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(pointerInputChange);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(pointerEvent);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(pointerInputChange2);
                anonymousClass1.F$0 = f;
                anonymousClass1.label = 2;
                obj = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope, null, anonymousClass1, 1, null);
            }
            PointerInputChange pointerInputChange3 = (PointerInputChange) obj;
            if (pointerInputChange3.getPressed()) {
                Function1<Boolean, Unit> function12 = anonymousClass1.$onPressed;
                if (function12 != null) {
                    function12.invoke(Boxing.boxBoolean(true));
                }
                float fM1818getXimpl = Offset.m1818getXimpl(pointerInputChange3.getPosition());
                anonymousClass1.$touchCheck.invoke(anonymousClass1.$scaleXList, Boxing.boxFloat(fM1818getXimpl));
                f = fM1818getXimpl;
                pointerInputChange = pointerInputChange3;
                pointerEvent = null;
                pointerInputChange2 = null;
                anonymousClass1.L$0 = awaitPointerEventScope;
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(pointerInputChange);
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(pointerEvent);
                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(pointerInputChange2);
                anonymousClass1.F$0 = f;
                anonymousClass1.label = 2;
                obj = AwaitPointerEventScope.awaitPointerEvent$default(awaitPointerEventScope, null, anonymousClass1, 1, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExerciseIntensityCardKt$DrawProgressBar$1$1(Function1<? super Boolean, Unit> function1, Function2<? super List<Float>, ? super Float, Unit> function2, SnapshotStateList<Float> snapshotStateList, Continuation<? super ExerciseIntensityCardKt$DrawProgressBar$1$1> continuation) {
        super(2, continuation);
        this.$onPressed = function1;
        this.$touchCheck = function2;
        this.$scaleXList = snapshotStateList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ExerciseIntensityCardKt$DrawProgressBar$1$1 exerciseIntensityCardKt$DrawProgressBar$1$1 = new ExerciseIntensityCardKt$DrawProgressBar$1$1(this.$onPressed, this.$touchCheck, this.$scaleXList, continuation);
        exerciseIntensityCardKt$DrawProgressBar$1$1.L$0 = obj;
        return exerciseIntensityCardKt$DrawProgressBar$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((ExerciseIntensityCardKt$DrawProgressBar$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onPressed, this.$touchCheck, this.$scaleXList, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(pointerInputScope);
            this.label = 1;
            if (ForEachGestureKt.awaitEachGesture(pointerInputScope, anonymousClass1, this) == coroutine_suspended) {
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
