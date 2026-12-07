package com.heytap.sports.realtimeui;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "velocity", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.sports.realtimeui.RealtimeControlPanelKt$realtimePanelVerticalSwipe$2", f = "RealtimeControlPanel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class RealtimeControlPanelKt$realtimePanelVerticalSwipe$2 extends SuspendLambda implements Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Float, Unit> $onDragStopped;
    /* synthetic */ float F$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RealtimeControlPanelKt$realtimePanelVerticalSwipe$2(Function1<? super Float, Unit> function1, Continuation<? super RealtimeControlPanelKt$realtimePanelVerticalSwipe$2> continuation) {
        super(3, continuation);
        this.$onDragStopped = function1;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Float f, Continuation<? super Unit> continuation) {
        return invoke(coroutineScope, f.floatValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        float f = this.F$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.$onDragStopped.invoke(Boxing.boxFloat(f));
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, float f, Continuation<? super Unit> continuation) {
        RealtimeControlPanelKt$realtimePanelVerticalSwipe$2 realtimeControlPanelKt$realtimePanelVerticalSwipe$2 = new RealtimeControlPanelKt$realtimePanelVerticalSwipe$2(this.$onDragStopped, continuation);
        realtimeControlPanelKt$realtimePanelVerticalSwipe$2.F$0 = f;
        return realtimeControlPanelKt$realtimePanelVerticalSwipe$2.invokeSuspend(Unit.INSTANCE);
    }
}
