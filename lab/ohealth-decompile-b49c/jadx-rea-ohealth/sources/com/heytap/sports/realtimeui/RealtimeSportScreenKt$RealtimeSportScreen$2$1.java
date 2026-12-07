package com.heytap.sports.realtimeui;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.realtimeui.RealtimeSportScreenKt$RealtimeSportScreen$2$1", f = "RealtimeSportScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class RealtimeSportScreenKt$RealtimeSportScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<RealtimePanelState> $panelState$delegate;
    final /* synthetic */ RealtimePanelState $resolvedPanelState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeSportScreenKt$RealtimeSportScreen$2$1(RealtimePanelState realtimePanelState, MutableState<RealtimePanelState> mutableState, Continuation<? super RealtimeSportScreenKt$RealtimeSportScreen$2$1> continuation) {
        super(2, continuation);
        this.$resolvedPanelState = realtimePanelState;
        this.$panelState$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RealtimeSportScreenKt$RealtimeSportScreen$2$1(this.$resolvedPanelState, this.$panelState$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        RealtimePanelState realtimePanelStateT1 = RealtimeSportScreenKt.t1(this.$panelState$delegate);
        RealtimePanelState realtimePanelState = this.$resolvedPanelState;
        if (realtimePanelStateT1 != realtimePanelState) {
            RealtimeSportScreenKt.u1(this.$panelState$delegate, realtimePanelState);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RealtimeSportScreenKt$RealtimeSportScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
