package com.heytap.sports.realtimeui;

import androidx.compose.runtime.MutableState;
import com.oplus.aiunit.vision.RealtimeCountdownUi;
import com.oplus.aiunit.vision.gof;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.realtimeui.RealtimeSportScreenKt$rememberRealtimeCountdownValue$1$1", f = "RealtimeSportScreen.kt", i = {0, 0}, l = {188}, m = "invokeSuspend", n = {"$this$LaunchedEffect", "currentCountdown"}, s = {"L$0", "L$1"})
/* loaded from: classes7.dex */
public final class RealtimeSportScreenKt$rememberRealtimeCountdownValue$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ RealtimeCountdownUi $countdown;
    final /* synthetic */ gof $countdownTracker;
    final /* synthetic */ MutableState<String> $countdownValue$delegate;
    final /* synthetic */ Function1<Long, Unit> $onCountdownConsumed;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RealtimeSportScreenKt$rememberRealtimeCountdownValue$1$1(RealtimeCountdownUi realtimeCountdownUi, gof gofVar, Function1<? super Long, Unit> function1, MutableState<String> mutableState, Continuation<? super RealtimeSportScreenKt$rememberRealtimeCountdownValue$1$1> continuation) {
        super(2, continuation);
        this.$countdown = realtimeCountdownUi;
        this.$countdownTracker = gofVar;
        this.$onCountdownConsumed = function1;
        this.$countdownValue$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RealtimeSportScreenKt$rememberRealtimeCountdownValue$1$1 realtimeSportScreenKt$rememberRealtimeCountdownValue$1$1 = new RealtimeSportScreenKt$rememberRealtimeCountdownValue$1$1(this.$countdown, this.$countdownTracker, this.$onCountdownConsumed, this.$countdownValue$delegate, continuation);
        realtimeSportScreenKt$rememberRealtimeCountdownValue$1$1.L$0 = obj;
        return realtimeSportScreenKt$rememberRealtimeCountdownValue$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RealtimeCountdownUi realtimeCountdownUi;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RealtimeCountdownUi realtimeCountdownUi2 = this.$countdown;
            if (realtimeCountdownUi2 == null) {
                RealtimeSportScreenKt.Y1(this.$countdownValue$delegate, "");
                return Unit.INSTANCE;
            }
            RealtimeSportScreenKt.Y1(this.$countdownValue$delegate, realtimeCountdownUi2.getValue());
            if (!realtimeCountdownUi2.getAnimate()) {
                return Unit.INSTANCE;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = realtimeCountdownUi2;
            this.label = 1;
            if (DelayKt.delay(3034L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            realtimeCountdownUi = realtimeCountdownUi2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            realtimeCountdownUi = (RealtimeCountdownUi) this.L$1;
            ResultKt.throwOnFailure(obj);
        }
        RealtimeSportScreenKt.Y1(this.$countdownValue$delegate, "");
        Long lA = this.$countdownTracker.a(realtimeCountdownUi);
        if (lA != null) {
            this.$onCountdownConsumed.invoke(lA);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RealtimeSportScreenKt$rememberRealtimeCountdownValue$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
