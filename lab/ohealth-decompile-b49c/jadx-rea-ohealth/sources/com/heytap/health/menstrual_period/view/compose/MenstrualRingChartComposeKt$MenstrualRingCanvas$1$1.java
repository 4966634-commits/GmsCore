package com.heytap.health.menstrual_period.view.compose;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.unit.IntSize;
import com.heytap.health.menstrual_period.view.compose.MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.Cycle;
import com.oplus.aiunit.vision.Period;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.z45;
import java.time.LocalDate;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.menstrual_period.view.compose.MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1", f = "MenstrualRingChartCompose.kt", i = {0, 0, 0}, l = {328}, m = "invokeSuspend", n = {"$this$pointerInput", "currentCycle", "currentOnDateSelected"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Cycle $cycle;
    final /* synthetic */ MutableState<Float> $dragAngle$delegate;
    final /* synthetic */ MutableState<Boolean> $isDragging$delegate;
    final /* synthetic */ Function1<LocalDate, Unit> $onDateSelected;
    final /* synthetic */ float $ringPadding;
    final /* synthetic */ float $ringWidth;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/AwaitPointerEventScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.heytap.health.menstrual_period.view.compose.MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1$1", f = "MenstrualRingChartCompose.kt", i = {0, 1, 1, 1, 1, 1, 2, 2, 2}, l = {333, 354, 387}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "$this$awaitPointerEventScope", "down", "initialDate", "initialAngleValue", "lastSelectedDate", "$this$awaitPointerEventScope", "down", "initialDate"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2"})
    /* renamed from: com.heytap.health.menstrual_period.view.compose.MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<AwaitPointerEventScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PointerInputScope $$this$pointerInput;
        final /* synthetic */ Cycle $currentCycle;
        final /* synthetic */ Function1<LocalDate, Unit> $currentOnDateSelected;
        final /* synthetic */ MutableState<Float> $dragAngle$delegate;
        final /* synthetic */ MutableState<Boolean> $isDragging$delegate;
        final /* synthetic */ float $ringPadding;
        final /* synthetic */ float $ringWidth;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super LocalDate, Unit> function1, PointerInputScope pointerInputScope, float f, float f2, Cycle cycle, MutableState<Float> mutableState, MutableState<Boolean> mutableState2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$currentOnDateSelected = function1;
            this.$$this$pointerInput = pointerInputScope;
            this.$ringWidth = f;
            this.$ringPadding = f2;
            this.$currentCycle = cycle;
            this.$dragAngle$delegate = mutableState;
            this.$isDragging$delegate = mutableState2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v1, types: [T, java.lang.Object, java.time.LocalDate] */
        public static final Unit invokeSuspend$lambda$0(Ref.ObjectRef objectRef, Function1 function1, PointerInputScope pointerInputScope, float f, float f2, MutableState mutableState, Cycle cycle, PointerInputChange pointerInputChange) {
            pointerInputChange.consume();
            Float fInvokeSuspend$calculateAngleFromOffset = MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1.invokeSuspend$calculateAngleFromOffset(pointerInputScope, f, f2, pointerInputChange.getPosition());
            if (fInvokeSuspend$calculateAngleFromOffset != null) {
                MenstrualRingChartComposeKt.o(mutableState, fInvokeSuspend$calculateAngleFromOffset.floatValue());
            }
            long position = pointerInputChange.getPosition();
            f2b.c("MenstrualRingChart", "drag: position=(" + Offset.m1818getXimpl(position) + Consistents.SPLIT_DOS + Offset.m1819getYimpl(position) + ")");
            ?? InvokeSuspend$calculateDateFromOffset = MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1.invokeSuspend$calculateDateFromOffset(pointerInputScope, f, f2, cycle, position);
            if (InvokeSuspend$calculateDateFromOffset != 0 && !Intrinsics.areEqual((Object) InvokeSuspend$calculateDateFromOffset, objectRef.element)) {
                f2b.c("MenstrualRingChart", "drag: newDate=" + ((Object) InvokeSuspend$calculateDateFromOffset) + ", lastSelectedDate=" + objectRef.element + ", updating");
                objectRef.element = InvokeSuspend$calculateDateFromOffset;
                if (function1 != null) {
                    function1.invoke(InvokeSuspend$calculateDateFromOffset);
                }
            } else if (InvokeSuspend$calculateDateFromOffset == 0) {
                f2b.c("MenstrualRingChart", "drag: newDate is null, not in ring range");
            } else {
                f2b.c("MenstrualRingChart", "drag: newDate=" + ((Object) InvokeSuspend$calculateDateFromOffset) + " same as lastSelectedDate=" + objectRef.element + ", skipping");
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$currentOnDateSelected, this.$$this$pointerInput, this.$ringWidth, this.$ringPadding, this.$currentCycle, this.$dragAngle$delegate, this.$isDragging$delegate, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(AwaitPointerEventScope awaitPointerEventScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(awaitPointerEventScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x01b9, code lost:
        
            if (androidx.compose.ui.input.pointer.AwaitPointerEventScope.awaitPointerEvent$default(r0, null, r22, 1, null) == r6) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x01bc, code lost:
        
            r1 = true;
            r2 = null;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0071 A[PHI: r1 r9
  0x0071: PHI (r1v7 java.lang.Object) = (r1v19 java.lang.Object), (r1v21 java.lang.Object) binds: [B:14:0x006d, B:11:0x0046] A[DONT_GENERATE, DONT_INLINE]
  0x0071: PHI (r9v1 boolean) = (r9v4 boolean), (r9v6 boolean) binds: [B:14:0x006d, B:11:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0194  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x019b  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x019e  */
        /* JADX WARN: Type inference failed for: r2v10, types: [T, java.lang.Object, java.time.LocalDate] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x01b9 -> B:35:0x01bc). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            Function1<LocalDate, Unit> function1;
            Object objAwaitFirstDown$default;
            ?? InvokeSuspend$calculateDateFromOffset;
            AwaitPointerEventScope awaitPointerEventScope = (AwaitPointerEventScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            boolean z = true;
            z = true;
            Object obj2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                f2b.c("MenstrualRingChart", "awaitPointerEventScope: started");
                f2b.c("MenstrualRingChart", "awaitPointerEventScope: waiting for first down");
                this.L$0 = awaitPointerEventScope;
                this.L$1 = obj2;
                this.L$2 = obj2;
                this.L$3 = obj2;
                this.L$4 = obj2;
                this.label = z ? 1 : 0;
                objAwaitFirstDown$default = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, this, 2, null);
                if (objAwaitFirstDown$default != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objAwaitFirstDown$default = obj;
                PointerInputChange pointerInputChange = (PointerInputChange) objAwaitFirstDown$default;
                f2b.c("MenstrualRingChart", "awaitPointerEventScope: first down received at (" + Offset.m1818getXimpl(pointerInputChange.getPosition()) + Consistents.SPLIT_DOS + Offset.m1819getYimpl(pointerInputChange.getPosition()) + ")");
                InvokeSuspend$calculateDateFromOffset = MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1.invokeSuspend$calculateDateFromOffset(this.$$this$pointerInput, this.$ringWidth, this.$ringPadding, this.$currentCycle, pointerInputChange.getPosition());
                if (InvokeSuspend$calculateDateFromOffset == 0) {
                }
                return coroutine_suspended;
            }
            if (i == 2) {
                objectRef = (Ref.ObjectRef) this.L$4;
                ResultKt.throwOnFailure(obj);
                MenstrualRingChartComposeKt.m(this.$isDragging$delegate, false);
                f2b.c("MenstrualRingChart", "awaitPointerEventScope: drag ended, final date=" + objectRef.element);
                function1 = this.$currentOnDateSelected;
                if (function1 == null) {
                }
                z = z;
                obj2 = obj;
                f2b.c("MenstrualRingChart", "awaitPointerEventScope: waiting for first down");
                this.L$0 = awaitPointerEventScope;
                this.L$1 = obj2;
                this.L$2 = obj2;
                this.L$3 = obj2;
                this.L$4 = obj2;
                this.label = z ? 1 : 0;
                objAwaitFirstDown$default = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, this, 2, null);
                if (objAwaitFirstDown$default != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z2 = true;
            Object obj3 = null;
            z = z2;
            obj2 = obj3;
            f2b.c("MenstrualRingChart", "awaitPointerEventScope: waiting for first down");
            this.L$0 = awaitPointerEventScope;
            this.L$1 = obj2;
            this.L$2 = obj2;
            this.L$3 = obj2;
            this.L$4 = obj2;
            this.label = z ? 1 : 0;
            objAwaitFirstDown$default = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, this, 2, null);
            if (objAwaitFirstDown$default != coroutine_suspended) {
                PointerInputChange pointerInputChange2 = (PointerInputChange) objAwaitFirstDown$default;
                f2b.c("MenstrualRingChart", "awaitPointerEventScope: first down received at (" + Offset.m1818getXimpl(pointerInputChange2.getPosition()) + Consistents.SPLIT_DOS + Offset.m1819getYimpl(pointerInputChange2.getPosition()) + ")");
                InvokeSuspend$calculateDateFromOffset = MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1.invokeSuspend$calculateDateFromOffset(this.$$this$pointerInput, this.$ringWidth, this.$ringPadding, this.$currentCycle, pointerInputChange2.getPosition());
                if (InvokeSuspend$calculateDateFromOffset == 0) {
                    f2b.c("MenstrualRingChart", "awaitPointerEventScope: initialDate=" + ((Object) InvokeSuspend$calculateDateFromOffset) + ", consuming down event");
                    pointerInputChange2.consume();
                    Float fInvokeSuspend$calculateAngleFromOffset = MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1.invokeSuspend$calculateAngleFromOffset(this.$$this$pointerInput, this.$ringWidth, this.$ringPadding, pointerInputChange2.getPosition());
                    if (fInvokeSuspend$calculateAngleFromOffset != null) {
                        MenstrualRingChartComposeKt.o(this.$dragAngle$delegate, fInvokeSuspend$calculateAngleFromOffset.floatValue());
                        MenstrualRingChartComposeKt.m(this.$isDragging$delegate, z);
                    }
                    f2b.c("MenstrualRingChart", "awaitPointerEventScope: invoking onDateSelected with initialDate=" + ((Object) InvokeSuspend$calculateDateFromOffset));
                    Function1<LocalDate, Unit> function12 = this.$currentOnDateSelected;
                    if (function12 != 0) {
                        function12.invoke(InvokeSuspend$calculateDateFromOffset);
                    }
                    final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = InvokeSuspend$calculateDateFromOffset;
                    f2b.c("MenstrualRingChart", "awaitPointerEventScope: starting drag with id=" + PointerId.m3181toStringimpl(pointerInputChange2.getId()));
                    long id = pointerInputChange2.getId();
                    final Function1<LocalDate, Unit> function13 = this.$currentOnDateSelected;
                    final PointerInputScope pointerInputScope = this.$$this$pointerInput;
                    final float f = this.$ringWidth;
                    final float f2 = this.$ringPadding;
                    final MutableState<Float> mutableState = this.$dragAngle$delegate;
                    final Cycle cycle = this.$currentCycle;
                    Function1 function14 = new Function1() { // from class: com.heytap.health.menstrual_period.view.compose.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            return MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1.AnonymousClass1.invokeSuspend$lambda$0(objectRef2, function13, pointerInputScope, f, f2, mutableState, cycle, (PointerInputChange) obj4);
                        }
                    };
                    this.L$0 = awaitPointerEventScope;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(pointerInputChange2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(InvokeSuspend$calculateDateFromOffset);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(fInvokeSuspend$calculateAngleFromOffset);
                    this.L$4 = objectRef2;
                    this.label = 2;
                    if (DragGestureDetectorKt.m340dragjO51t88(awaitPointerEventScope, id, function14, this) != coroutine_suspended) {
                        objectRef = objectRef2;
                        MenstrualRingChartComposeKt.m(this.$isDragging$delegate, false);
                        f2b.c("MenstrualRingChart", "awaitPointerEventScope: drag ended, final date=" + objectRef.element);
                        function1 = this.$currentOnDateSelected;
                        if (function1 == null) {
                            function1.invoke(objectRef.element);
                            Unit unit = Unit.INSTANCE;
                            z2 = true;
                            obj3 = null;
                        } else {
                            z2 = true;
                            obj3 = null;
                        }
                        z = z2;
                        obj2 = obj3;
                        f2b.c("MenstrualRingChart", "awaitPointerEventScope: waiting for first down");
                        this.L$0 = awaitPointerEventScope;
                        this.L$1 = obj2;
                        this.L$2 = obj2;
                        this.L$3 = obj2;
                        this.L$4 = obj2;
                        this.label = z ? 1 : 0;
                        objAwaitFirstDown$default = TapGestureDetectorKt.awaitFirstDown$default(awaitPointerEventScope, false, null, this, 2, null);
                        if (objAwaitFirstDown$default != coroutine_suspended) {
                        }
                    }
                } else {
                    f2b.c("MenstrualRingChart", "awaitPointerEventScope: initialDate is null, not in ring range, waiting for next event");
                    this.L$0 = awaitPointerEventScope;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(pointerInputChange2);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(InvokeSuspend$calculateDateFromOffset);
                    this.label = 3;
                    z2 = true;
                    obj3 = null;
                }
            }
            return coroutine_suspended;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1(Cycle cycle, Function1<? super LocalDate, Unit> function1, float f, float f2, MutableState<Float> mutableState, MutableState<Boolean> mutableState2, Continuation<? super MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1> continuation) {
        super(2, continuation);
        this.$cycle = cycle;
        this.$onDateSelected = function1;
        this.$ringWidth = f;
        this.$ringPadding = f2;
        this.$dragAngle$delegate = mutableState;
        this.$isDragging$delegate = mutableState2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Float invokeSuspend$calculateAngleFromOffset(PointerInputScope pointerInputScope, float f, float f2, long j) {
        float fM4540getWidthimpl = IntSize.m4540getWidthimpl(pointerInputScope.getBoundsSize());
        float fM4539getHeightimpl = IntSize.m4539getHeightimpl(pointerInputScope.getBoundsSize());
        float f3 = fM4540getWidthimpl / 2.0f;
        float f4 = fM4539getHeightimpl / 2.0f;
        float fMin = Math.min(fM4540getWidthimpl, fM4539getHeightimpl) / 2.0f;
        float f5 = f / 2.0f;
        float f6 = (fMin - f5) - f2;
        float fM1818getXimpl = Offset.m1818getXimpl(j) - f3;
        float fM1819getYimpl = Offset.m1819getYimpl(j) - f4;
        double d = fM1818getXimpl;
        double d2 = 2;
        double d3 = fM1819getYimpl;
        float fSqrt = (float) Math.sqrt(((float) Math.pow(d, d2)) + ((float) Math.pow(d3, d2)));
        float f7 = f * 2;
        float f8 = (f6 - f5) - f7;
        float f9 = f6 + f5 + f7;
        if (f8 > fSqrt || fSqrt > f9) {
            return null;
        }
        return Float.valueOf((float) Math.toDegrees(Math.atan2(d3, d)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LocalDate invokeSuspend$calculateDateFromOffset(PointerInputScope pointerInputScope, float f, float f2, Cycle cycle, long j) {
        float fM4540getWidthimpl = IntSize.m4540getWidthimpl(pointerInputScope.getBoundsSize());
        float fM4539getHeightimpl = IntSize.m4539getHeightimpl(pointerInputScope.getBoundsSize());
        float f3 = fM4540getWidthimpl / 2.0f;
        float f4 = fM4539getHeightimpl / 2.0f;
        float fMin = Math.min(fM4540getWidthimpl, fM4539getHeightimpl) / 2.0f;
        float f5 = f / 2.0f;
        float f6 = (fMin - f5) - f2;
        Period period = (Period) CollectionsKt.firstOrNull((List) cycle.e());
        if (period == null) {
            f2b.c("MenstrualRingChart", "calculateDateFromOffset: period is null");
            return null;
        }
        LocalDate localDateT = z45.t(period.getStartDate());
        int iD = z45.d(localDateT, z45.t(cycle.getEndDate()));
        float f7 = 360.0f / iD;
        double dM1818getXimpl = Offset.m1818getXimpl(j) - f3;
        double d = 2;
        double dM1819getYimpl = Offset.m1819getYimpl(j) - f4;
        float fSqrt = (float) Math.sqrt(((float) Math.pow(dM1818getXimpl, d)) + ((float) Math.pow(dM1819getYimpl, d)));
        float f8 = 2 * f;
        float f9 = (f6 - f5) - f8;
        float f10 = f6 + f5 + f8;
        if (f9 > fSqrt || fSqrt > f10) {
            f2b.c("MenstrualRingChart", "calculateDateFromOffset: distance not in ring range");
        } else {
            float degrees = ((float) Math.toDegrees(Math.atan2(dM1819getYimpl, dM1818getXimpl))) + 90.0f;
            if (degrees < 0.0f) {
                degrees += 360.0f;
            }
            int i = (int) ((degrees % 360.0f) / f7);
            if (i >= 0 && i < iD) {
                LocalDate localDatePlusDays = localDateT.plusDays(i);
                f2b.c("MenstrualRingChart", "calculateDateFromOffset: calculated date=" + localDatePlusDays);
                return localDatePlusDays;
            }
            f2b.c("MenstrualRingChart", "calculateDateFromOffset: dayIndex out of range: " + i + " (0.." + iD + ")");
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1 menstrualRingChartComposeKt$MenstrualRingCanvas$1$1 = new MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1(this.$cycle, this.$onDateSelected, this.$ringWidth, this.$ringPadding, this.$dragAngle$delegate, this.$isDragging$delegate, continuation);
        menstrualRingChartComposeKt$MenstrualRingCanvas$1$1.L$0 = obj;
        return menstrualRingChartComposeKt$MenstrualRingCanvas$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((MenstrualRingChartComposeKt$MenstrualRingCanvas$1$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Cycle cycle = this.$cycle;
            Function1<LocalDate, Unit> function1 = this.$onDateSelected;
            f2b.c("MenstrualRingChart", "pointerInput: initialized, cycle=" + cycle + ", onDateSelected=" + (function1 != null));
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(function1, pointerInputScope, this.$ringWidth, this.$ringPadding, cycle, this.$dragAngle$delegate, this.$isDragging$delegate, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(pointerInputScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(cycle);
            this.L$2 = SpillingKt.nullOutSpilledVariable(function1);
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
