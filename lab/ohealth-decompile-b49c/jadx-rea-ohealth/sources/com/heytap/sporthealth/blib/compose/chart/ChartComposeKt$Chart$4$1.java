package com.heytap.sporthealth.blib.compose.chart;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sporthealth.blib.compose.chart.ChartComposeKt$Chart$4$1", f = "ChartCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ChartComposeKt$Chart$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Function1<Integer, Unit>> $currentOnMarkerChange$delegate;
    final /* synthetic */ MutableState<Long> $currentVisibleStart$delegate;
    final /* synthetic */ MutableState<Integer> $markerIndex;
    final /* synthetic */ long $markerPointRadiusTime;
    final /* synthetic */ List<Long> $markerTimestamps;
    final /* synthetic */ long $visibleDuration;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ChartComposeKt$Chart$4$1(MutableState<Integer> mutableState, List<Long> list, long j, long j2, MutableState<Long> mutableState2, State<? extends Function1<? super Integer, Unit>> state, Continuation<? super ChartComposeKt$Chart$4$1> continuation) {
        super(2, continuation);
        this.$markerIndex = mutableState;
        this.$markerTimestamps = list;
        this.$visibleDuration = j;
        this.$markerPointRadiusTime = j2;
        this.$currentVisibleStart$delegate = mutableState2;
        this.$currentOnMarkerChange$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChartComposeKt$Chart$4$1(this.$markerIndex, this.$markerTimestamps, this.$visibleDuration, this.$markerPointRadiusTime, this.$currentVisibleStart$delegate, this.$currentOnMarkerChange$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutableState<Integer> mutableState = this.$markerIndex;
        if (mutableState != null && (iIntValue = mutableState.getValue().intValue()) >= 0) {
            Long l = (Long) CollectionsKt.getOrNull(this.$markerTimestamps, iIntValue);
            long jK = ChartComposeKt.k(this.$currentVisibleStart$delegate) + this.$visibleDuration;
            if (l == null || l.longValue() + this.$markerPointRadiusTime < ChartComposeKt.k(this.$currentVisibleStart$delegate) || l.longValue() - this.$markerPointRadiusTime > jK) {
                this.$markerIndex.setValue(Boxing.boxInt(-1));
                Function1 function1Q = ChartComposeKt.q(this.$currentOnMarkerChange$delegate);
                if (function1Q != null) {
                    function1Q.invoke(Boxing.boxInt(-1));
                }
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChartComposeKt$Chart$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
