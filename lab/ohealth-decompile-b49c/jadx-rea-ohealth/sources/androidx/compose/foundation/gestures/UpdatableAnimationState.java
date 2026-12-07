package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.MotionDurationScale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005JJ\u0010\u0013\u001a\u00020\u00142!\u0010\u0015\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00140\u00162\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u001bH\u0086@\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Landroidx/compose/foundation/gestures/UpdatableAnimationState;", "", "animationSpec", "Landroidx/compose/animation/core/AnimationSpec;", "", "(Landroidx/compose/animation/core/AnimationSpec;)V", "isRunning", "", "lastFrameTime", "", "lastVelocity", "Landroidx/compose/animation/core/AnimationVector1D;", "value", "getValue", "()F", "setValue", "(F)V", "vectorizedSpec", "Landroidx/compose/animation/core/VectorizedAnimationSpec;", "animateToZero", "", "beforeFrame", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "valueDelta", "afterFrame", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nUpdatableAnimationState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UpdatableAnimationState.kt\nandroidx/compose/foundation/gestures/UpdatableAnimationState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,170:1\n1#2:171\n*E\n"})
/* loaded from: classes.dex */
public final class UpdatableAnimationState {

    @Deprecated
    public static final float VisibilityThreshold = 0.01f;
    private boolean isRunning;
    private long lastFrameTime = Long.MIN_VALUE;

    @NotNull
    private AnimationVector1D lastVelocity = ZeroVector;
    private float value;

    @NotNull
    private final VectorizedAnimationSpec<AnimationVector1D> vectorizedSpec;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final AnimationVector1D ZeroVector = new AnimationVector1D(0.0f);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\n\u0010\t\u001a\u00020\n*\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/gestures/UpdatableAnimationState$Companion;", "", "()V", "VisibilityThreshold", "", "ZeroVector", "Landroidx/compose/animation/core/AnimationVector1D;", "getZeroVector", "()Landroidx/compose/animation/core/AnimationVector1D;", "isZeroish", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AnimationVector1D getZeroVector() {
            return UpdatableAnimationState.ZeroVector;
        }

        public final boolean isZeroish(float f) {
            return Math.abs(f) < 0.01f;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.foundation.gestures.UpdatableAnimationState", f = "UpdatableAnimationState.kt", i = {0, 0, 0, 0, 1, 1}, l = {101, 147}, m = "animateToZero", n = {"this", "beforeFrame", "afterFrame", "durationScale", "this", "afterFrame"}, s = {"L$0", "L$1", "L$2", "F$0", "L$0", "L$1"})
    /* renamed from: androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        float F$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdatableAnimationState.this.animateToZero(null, null, this);
        }
    }

    public UpdatableAnimationState(@NotNull AnimationSpec<Float> animationSpec) {
        this.vectorizedSpec = animationSpec.vectorize(VectorConvertersKt.getVectorConverter(FloatCompanionObject.INSTANCE));
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cb, code lost:
    
        if (androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r14, r0) == r1) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d A[Catch: all -> 0x00a9, PHI: r11 r12 r13 r14
  0x007d: PHI (r11v6 'this' androidx.compose.foundation.gestures.UpdatableAnimationState) = 
  (r11v0 'this' androidx.compose.foundation.gestures.UpdatableAnimationState A[IMMUTABLE_TYPE, THIS])
  (r11v7 'this' androidx.compose.foundation.gestures.UpdatableAnimationState)
 binds: [B:30:0x007b, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r12v6 kotlin.jvm.functions.Function1) = (r12v24 kotlin.jvm.functions.Function1), (r12v25 kotlin.jvm.functions.Function1) binds: [B:30:0x007b, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r13v6 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r13v0 kotlin.jvm.functions.Function0<kotlin.Unit>), (r13v7 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:30:0x007b, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r14v13 float) = (r14v7 float), (r14v14 float) binds: [B:30:0x007b, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x00a9, blocks: (B:36:0x009d, B:31:0x007d, B:33:0x0087), top: B:55:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087 A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:36:0x009d, B:31:0x007d, B:33:0x0087), top: B:55:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4 A[PHI: r11 r12 r13
  0x00a4: PHI (r11v4 'this' androidx.compose.foundation.gestures.UpdatableAnimationState) = 
  (r11v6 'this' androidx.compose.foundation.gestures.UpdatableAnimationState)
  (r11v7 'this' androidx.compose.foundation.gestures.UpdatableAnimationState)
 binds: [B:32:0x0085, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r12v4 kotlin.jvm.functions.Function1) = (r12v26 kotlin.jvm.functions.Function1), (r12v27 kotlin.jvm.functions.Function1) binds: [B:32:0x0085, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r13v2 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r13v6 kotlin.jvm.functions.Function0<kotlin.Unit>), (r13v7 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:32:0x0085, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x009a -> B:55:0x009d). Please report as a decompilation issue!!! */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object animateToZero(@NotNull Function1<? super Float, Unit> function1, @NotNull Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        final float scaleFactor;
        Function1 function12;
        Function0<Unit> function02;
        final Function1 function13;
        UpdatableAnimationState updatableAnimationState;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.isRunning) {
                    throw new IllegalStateException("animateToZero called while previous animation is running");
                }
                MotionDurationScale motionDurationScale = (MotionDurationScale) anonymousClass1.getContext().get(MotionDurationScale.INSTANCE);
                scaleFactor = motionDurationScale != null ? motionDurationScale.getScaleFactor() : 1.0f;
                this.isRunning = true;
                function13 = function1;
                function12 = function13;
                if (Companion.isZeroish(this.value)) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                function02 = (Function0) anonymousClass1.L$1;
                UpdatableAnimationState updatableAnimationState2 = (UpdatableAnimationState) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                function1 = updatableAnimationState2;
                function02.invoke();
                updatableAnimationState = function1;
                updatableAnimationState.lastFrameTime = Long.MIN_VALUE;
                updatableAnimationState.lastVelocity = ZeroVector;
                updatableAnimationState.isRunning = false;
                return Unit.INSTANCE;
            }
            float f = anonymousClass1.F$0;
            Function0<Unit> function03 = (Function0) anonymousClass1.L$2;
            Function1 function14 = (Function1) anonymousClass1.L$1;
            UpdatableAnimationState updatableAnimationState3 = (UpdatableAnimationState) anonymousClass1.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                function0 = function03;
                Function1 function15 = function14;
                scaleFactor = f;
                this = updatableAnimationState3;
                try {
                    function0.invoke();
                    function13 = function15;
                    function12 = function15;
                    if (scaleFactor == 0.0f) {
                        function12 = function13;
                        if (Companion.isZeroish(this.value)) {
                            Function1<Long, Unit> function16 = new Function1<Long, Unit>() { // from class: androidx.compose.foundation.gestures.UpdatableAnimationState.animateToZero.4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                                    invoke(l.longValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(long j) {
                                    if (UpdatableAnimationState.this.lastFrameTime == Long.MIN_VALUE) {
                                        UpdatableAnimationState.this.lastFrameTime = j;
                                    }
                                    AnimationVector1D animationVector1D = new AnimationVector1D(UpdatableAnimationState.this.getValue());
                                    long durationNanos = scaleFactor == 0.0f ? UpdatableAnimationState.this.vectorizedSpec.getDurationNanos(new AnimationVector1D(UpdatableAnimationState.this.getValue()), UpdatableAnimationState.Companion.getZeroVector(), UpdatableAnimationState.this.lastVelocity) : MathKt.roundToLong((j - UpdatableAnimationState.this.lastFrameTime) / scaleFactor);
                                    float value = ((AnimationVector1D) UpdatableAnimationState.this.vectorizedSpec.getValueFromNanos(durationNanos, animationVector1D, UpdatableAnimationState.Companion.getZeroVector(), UpdatableAnimationState.this.lastVelocity)).getValue();
                                    UpdatableAnimationState updatableAnimationState4 = UpdatableAnimationState.this;
                                    updatableAnimationState4.lastVelocity = (AnimationVector1D) updatableAnimationState4.vectorizedSpec.getVelocityFromNanos(durationNanos, animationVector1D, UpdatableAnimationState.Companion.getZeroVector(), UpdatableAnimationState.this.lastVelocity);
                                    UpdatableAnimationState.this.lastFrameTime = j;
                                    float value2 = UpdatableAnimationState.this.getValue() - value;
                                    UpdatableAnimationState.this.setValue(value);
                                    function13.invoke(Float.valueOf(value2));
                                }
                            };
                            anonymousClass1.L$0 = this;
                            anonymousClass1.L$1 = function13;
                            anonymousClass1.L$2 = function0;
                            anonymousClass1.F$0 = scaleFactor;
                            anonymousClass1.label = 1;
                            function15 = function13;
                            if (MonotonicFrameClockKt.withFrameNanos(function16, anonymousClass1) == coroutine_suspended) {
                            }
                            function0.invoke();
                            function13 = function15;
                            function12 = function15;
                            if (scaleFactor == 0.0f) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    final Function1 function17 = function12;
                    UpdatableAnimationState updatableAnimationState4 = this;
                    function02 = function0;
                    if (Math.abs(updatableAnimationState4.value) == 0.0f) {
                        updatableAnimationState = updatableAnimationState4;
                    } else {
                        Function1<Long, Unit> function18 = new Function1<Long, Unit>() { // from class: androidx.compose.foundation.gestures.UpdatableAnimationState.animateToZero.5
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                                invoke(l.longValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(long j) {
                                float value = UpdatableAnimationState.this.getValue();
                                UpdatableAnimationState.this.setValue(0.0f);
                                function17.invoke(Float.valueOf(value));
                            }
                        };
                        anonymousClass1.L$0 = updatableAnimationState4;
                        anonymousClass1.L$1 = function02;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.label = 2;
                        function1 = updatableAnimationState4;
                    }
                    updatableAnimationState.lastFrameTime = Long.MIN_VALUE;
                    updatableAnimationState.lastVelocity = ZeroVector;
                    updatableAnimationState.isRunning = false;
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    function1 = this;
                    th = th;
                    function1.lastFrameTime = Long.MIN_VALUE;
                    function1.lastVelocity = ZeroVector;
                    function1.isRunning = false;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                function1 = updatableAnimationState3;
                function1.lastFrameTime = Long.MIN_VALUE;
                function1.lastVelocity = ZeroVector;
                function1.isRunning = false;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final float getValue() {
        return this.value;
    }

    public final void setValue(float f) {
        this.value = f;
    }
}
