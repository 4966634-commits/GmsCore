package com.heytap.sports.realtimeui;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.oplus.aiunit.vision.vof;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Landroidx/compose/ui/input/pointer/PointerInputScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.realtimeui.RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1", f = "RealtimeSportScreen.kt", i = {0, 0, 0}, l = {1348}, m = "invokeSuspend", n = {"$this$pointerInput", "dragX", "dragY"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes7.dex */
public final class RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CoroutineScope $coroutineScope;
    final /* synthetic */ Function0<Unit> $onSwipeLeft;
    final /* synthetic */ Function0<Unit> $onSwipeRight;
    final /* synthetic */ int $pageCount;
    final /* synthetic */ int $pageKey;
    final /* synthetic */ Animatable<Float, AnimationVector1D> $pageOffset;
    final /* synthetic */ float $pageWidthPx;
    final /* synthetic */ MutableState<Job> $settleJob;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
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
    public RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1(MutableState<Job> mutableState, int i, int i2, float f, CoroutineScope coroutineScope, Animatable<Float, AnimationVector1D> animatable, Function0<Unit> function0, Function0<Unit> function02, Continuation<? super RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1> continuation) {
        super(2, continuation);
        this.$settleJob = mutableState;
        this.$pageKey = i;
        this.$pageCount = i2;
        this.$pageWidthPx = f;
        this.$coroutineScope = coroutineScope;
        this.$pageOffset = animatable;
        this.$onSwipeRight = function0;
        this.$onSwipeLeft = function02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, MutableState mutableState, Offset offset) {
        floatRef.element = 0.0f;
        floatRef2.element = 0.0f;
        Job job = (Job) mutableState.getValue();
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, int i, int i2, float f, MutableState mutableState, CoroutineScope coroutineScope, Animatable animatable, Function0 function0, Function0 function02) {
        float f2;
        float f3 = f;
        RealtimePageSettleDirection realtimePageSettleDirectionM = vof.m(floatRef.element, floatRef2.element, i, i2, f3);
        int i3 = a.$EnumSwitchMapping$0[realtimePageSettleDirectionM.ordinal()];
        if (i3 == 1) {
            f2 = f3;
        } else if (i3 == 2) {
            f2 = 0.0f;
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            f3 = -f3;
            f2 = f3;
        }
        Job job = (Job) mutableState.getValue();
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        mutableState.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$2$1(animatable, f2, realtimePageSettleDirectionM, function0, function02, null), 3, null));
        floatRef.element = 0.0f;
        floatRef2.element = 0.0f;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(MutableState mutableState, CoroutineScope coroutineScope, Ref.FloatRef floatRef, Ref.FloatRef floatRef2, Animatable animatable) {
        Job job = (Job) mutableState.getValue();
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        mutableState.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$3$1(animatable, null), 3, null));
        floatRef.element = 0.0f;
        floatRef2.element = 0.0f;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3(Ref.FloatRef floatRef, Ref.FloatRef floatRef2, int i, int i2, float f, MutableState mutableState, CoroutineScope coroutineScope, Animatable animatable, PointerInputChange pointerInputChange, Offset offset) {
        floatRef.element += Offset.m1818getXimpl(offset.getPackedValue());
        floatRef2.element += Offset.m1819getYimpl(offset.getPackedValue());
        if (Math.abs(floatRef.element) > Math.abs(floatRef2.element)) {
            float fL = vof.l(floatRef.element, i, i2, f);
            Job job = (Job) mutableState.getValue();
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            mutableState.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$4$1(animatable, fL, null), 3, null));
            pointerInputChange.consume();
        } else {
            Job job2 = (Job) mutableState.getValue();
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            mutableState.setValue(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1$4$2(animatable, null), 3, null));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1 realtimeSportScreenKt$realtimeHorizontalPageSwipe$1 = new RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1(this.$settleJob, this.$pageKey, this.$pageCount, this.$pageWidthPx, this.$coroutineScope, this.$pageOffset, this.$onSwipeRight, this.$onSwipeLeft, continuation);
        realtimeSportScreenKt$realtimeHorizontalPageSwipe$1.L$0 = obj;
        return realtimeSportScreenKt$realtimeHorizontalPageSwipe$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final Ref.FloatRef floatRef = new Ref.FloatRef();
            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
            final MutableState<Job> mutableState = this.$settleJob;
            Function1 function1 = new Function1() { // from class: com.heytap.sports.realtimeui.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1.invokeSuspend$lambda$0(floatRef, floatRef2, mutableState, (Offset) obj2);
                }
            };
            final int i2 = this.$pageKey;
            final int i3 = this.$pageCount;
            final float f = this.$pageWidthPx;
            final MutableState<Job> mutableState2 = this.$settleJob;
            final CoroutineScope coroutineScope = this.$coroutineScope;
            final Animatable<Float, AnimationVector1D> animatable = this.$pageOffset;
            final Function0<Unit> function0 = this.$onSwipeRight;
            final Function0<Unit> function02 = this.$onSwipeLeft;
            Function0 function03 = new Function0() { // from class: com.heytap.sports.realtimeui.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1.invokeSuspend$lambda$1(floatRef, floatRef2, i2, i3, f, mutableState2, coroutineScope, animatable, function0, function02);
                }
            };
            final MutableState<Job> mutableState3 = this.$settleJob;
            final CoroutineScope coroutineScope2 = this.$coroutineScope;
            final Animatable<Float, AnimationVector1D> animatable2 = this.$pageOffset;
            Function0 function04 = new Function0() { // from class: com.heytap.sports.realtimeui.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1.invokeSuspend$lambda$2(mutableState3, coroutineScope2, floatRef, floatRef2, animatable2);
                }
            };
            final int i4 = this.$pageKey;
            final int i5 = this.$pageCount;
            final float f2 = this.$pageWidthPx;
            final MutableState<Job> mutableState4 = this.$settleJob;
            final CoroutineScope coroutineScope3 = this.$coroutineScope;
            final Animatable<Float, AnimationVector1D> animatable3 = this.$pageOffset;
            Function2 function2 = new Function2() { // from class: com.heytap.sports.realtimeui.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return RealtimeSportScreenKt$realtimeHorizontalPageSwipe$1.invokeSuspend$lambda$3(floatRef, floatRef2, i4, i5, f2, mutableState4, coroutineScope3, animatable3, (PointerInputChange) obj2, (Offset) obj3);
                }
            };
            this.L$0 = SpillingKt.nullOutSpilledVariable(pointerInputScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(floatRef);
            this.L$2 = SpillingKt.nullOutSpilledVariable(floatRef2);
            this.label = 1;
            if (DragGestureDetectorKt.detectDragGestures(pointerInputScope, function1, function03, function04, function2, this) == coroutine_suspended) {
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
