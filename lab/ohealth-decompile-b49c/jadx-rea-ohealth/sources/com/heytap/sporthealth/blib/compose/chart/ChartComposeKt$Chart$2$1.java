package com.heytap.sporthealth.blib.compose.chart;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.runtime.MutableState;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sporthealth.blib.compose.chart.ChartComposeKt$Chart$2$1", f = "ChartCompose.kt", i = {0, 0}, l = {TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE}, m = "invokeSuspend", n = {"targetVisibleStart", "animationStart"}, s = {"J$0", "J$1"})
/* loaded from: classes10.dex */
public final class ChartComposeKt$Chart$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Long> $currentVisibleStart$delegate;
    final /* synthetic */ Pair<Long, Long> $minMax;
    final /* synthetic */ long $scrollMax;
    final /* synthetic */ MutableState<Pair<Long, Long>> $snapAnimationRequest$delegate;
    final /* synthetic */ long $visibleStart;
    long J$0;
    long J$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartComposeKt$Chart$2$1(long j, Pair<Long, Long> pair, long j2, MutableState<Pair<Long, Long>> mutableState, MutableState<Long> mutableState2, Continuation<? super ChartComposeKt$Chart$2$1> continuation) {
        super(2, continuation);
        this.$visibleStart = j;
        this.$minMax = pair;
        this.$scrollMax = j2;
        this.$snapAnimationRequest$delegate = mutableState;
        this.$currentVisibleStart$delegate = mutableState2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(long j, long j2, MutableState mutableState, float f, float f2) {
        ChartComposeKt.l(mutableState, j + ((long) ((j2 - j) * f)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChartComposeKt$Chart$2$1(this.$visibleStart, this.$minMax, this.$scrollMax, this.$snapAnimationRequest$delegate, this.$currentVisibleStart$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final long jCoerceIn = RangesKt.coerceIn(this.$visibleStart, this.$minMax.getFirst().longValue(), this.$scrollMax);
            if (ChartComposeKt.m(this.$snapAnimationRequest$delegate) != null || ChartComposeKt.k(this.$currentVisibleStart$delegate) == jCoerceIn) {
                return Unit.INSTANCE;
            }
            final long jK = ChartComposeKt.k(this.$currentVisibleStart$delegate);
            TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(180, 0, null, 6, null);
            final MutableState<Long> mutableState = this.$currentVisibleStart$delegate;
            Function2 function2 = new Function2() { // from class: com.heytap.sporthealth.blib.compose.chart.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChartComposeKt$Chart$2$1.invokeSuspend$lambda$0(jK, jCoerceIn, mutableState, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                }
            };
            this.J$0 = jCoerceIn;
            this.J$1 = jK;
            this.label = 1;
            if (SuspendAnimationKt.animate$default(0.0f, 1.0f, 0.0f, tweenSpecTween$default, function2, this, 4, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j = jCoerceIn;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.J$0;
            ResultKt.throwOnFailure(obj);
        }
        ChartComposeKt.l(this.$currentVisibleStart$delegate, j);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChartComposeKt$Chart$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
