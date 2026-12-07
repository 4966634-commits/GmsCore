package com.heytap.sporthealth.blib.compose.chart;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sporthealth.blib.compose.chart.ChartComposeKt$Chart$3$1", f = "ChartCompose.kt", i = {0, 0, 0}, l = {438}, m = "invokeSuspend", n = {"request", "snapStart", "snapEnd"}, s = {"L$0", "J$0", "J$1"})
/* loaded from: classes10.dex */
public final class ChartComposeKt$Chart$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Function2<Long, ChartScrollDirection, Long>> $currentOnScrollEnd$delegate;
    final /* synthetic */ State<Function1<Long, Unit>> $currentOnVisibleStartChange$delegate;
    final /* synthetic */ MutableState<Long> $currentVisibleStart$delegate;
    final /* synthetic */ MutableState<Pair<Long, Long>> $snapAnimationRequest$delegate;
    long J$0;
    long J$1;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChartComposeKt$Chart$3$1(MutableState<Pair<Long, Long>> mutableState, MutableState<Long> mutableState2, State<? extends Function1<? super Long, Unit>> state, State<? extends Function2<? super Long, ? super ChartScrollDirection, Long>> state2, Continuation<? super ChartComposeKt$Chart$3$1> continuation) {
        super(2, continuation);
        this.$snapAnimationRequest$delegate = mutableState;
        this.$currentVisibleStart$delegate = mutableState2;
        this.$currentOnVisibleStartChange$delegate = state;
        this.$currentOnScrollEnd$delegate = state2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(long j, long j2, MutableState mutableState, State state, float f, float f2) {
        long j3 = j + ((long) ((j2 - j) * f));
        ChartComposeKt.l(mutableState, j3);
        Function1 function1R = ChartComposeKt.r(state);
        if (function1R != null) {
            function1R.invoke(Long.valueOf(j3));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChartComposeKt$Chart$3$1(this.$snapAnimationRequest$delegate, this.$currentVisibleStart$delegate, this.$currentOnVisibleStartChange$delegate, this.$currentOnScrollEnd$delegate, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0091  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        final long jLongValue;
        long j;
        Function1 function1R;
        Function2 function2S;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Pair pairM = ChartComposeKt.m(this.$snapAnimationRequest$delegate);
            if (pairM == null) {
                return Unit.INSTANCE;
            }
            final long jLongValue2 = ((Number) pairM.getFirst()).longValue();
            jLongValue = ((Number) pairM.getSecond()).longValue();
            if (jLongValue2 != jLongValue) {
                TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(180, 0, null, 6, null);
                final MutableState<Long> mutableState = this.$currentVisibleStart$delegate;
                final State<Function1<Long, Unit>> state = this.$currentOnVisibleStartChange$delegate;
                Function2 function2 = new Function2() { // from class: com.heytap.sporthealth.blib.compose.chart.b
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ChartComposeKt$Chart$3$1.invokeSuspend$lambda$0(jLongValue2, jLongValue, mutableState, state, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(pairM);
                this.J$0 = jLongValue2;
                this.J$1 = jLongValue;
                this.label = 1;
                if (SuspendAnimationKt.animate$default(0.0f, 1.0f, 0.0f, tweenSpecTween$default, function2, this, 4, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                j = jLongValue;
            }
            ChartComposeKt.l(this.$currentVisibleStart$delegate, jLongValue);
            function1R = ChartComposeKt.r(this.$currentOnVisibleStartChange$delegate);
            if (function1R != null) {
                function1R.invoke(Boxing.boxLong(jLongValue));
            }
            function2S = ChartComposeKt.s(this.$currentOnScrollEnd$delegate);
            if (function2S != null) {
            }
            ChartComposeKt.n(this.$snapAnimationRequest$delegate, null);
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j = this.J$1;
        ResultKt.throwOnFailure(obj);
        jLongValue = j;
        ChartComposeKt.l(this.$currentVisibleStart$delegate, jLongValue);
        function1R = ChartComposeKt.r(this.$currentOnVisibleStartChange$delegate);
        if (function1R != null) {
        }
        function2S = ChartComposeKt.s(this.$currentOnScrollEnd$delegate);
        if (function2S != null) {
        }
        ChartComposeKt.n(this.$snapAnimationRequest$delegate, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChartComposeKt$Chart$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
