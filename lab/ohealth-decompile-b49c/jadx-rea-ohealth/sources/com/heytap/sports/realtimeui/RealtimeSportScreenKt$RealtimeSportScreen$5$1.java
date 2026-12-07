package com.heytap.sports.realtimeui;

import androidx.compose.runtime.MutableState;
import com.oplus.aiunit.vision.RealtimeSportUiState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.realtimeui.RealtimeSportScreenKt$RealtimeSportScreen$5$1", f = "RealtimeSportScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRealtimeSportScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealtimeSportScreen.kt\ncom/heytap/sports/realtimeui/RealtimeSportScreenKt$RealtimeSportScreen$5$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1624:1\n1#2:1625\n*E\n"})
/* loaded from: classes7.dex */
public final class RealtimeSportScreenKt$RealtimeSportScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<String> $lastDisconnectionText$delegate;
    final /* synthetic */ RealtimeSportUiState $uiState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeSportScreenKt$RealtimeSportScreen$5$1(RealtimeSportUiState realtimeSportUiState, MutableState<String> mutableState, Continuation<? super RealtimeSportScreenKt$RealtimeSportScreen$5$1> continuation) {
        super(2, continuation);
        this.$uiState = realtimeSportUiState;
        this.$lastDisconnectionText$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RealtimeSportScreenKt$RealtimeSportScreen$5$1(this.$uiState, this.$lastDisconnectionText$delegate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        String disconnectionText = this.$uiState.getDisconnectionText();
        if (disconnectionText != null) {
            RealtimeSportScreenKt.n1(this.$lastDisconnectionText$delegate, disconnectionText);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RealtimeSportScreenKt$RealtimeSportScreen$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
