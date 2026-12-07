package com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.SleepSpo2IntervalMonitorFragment$showScreen$1$1$2", f = "SleepSpo2IntervalMonitorUI.kt", i = {0}, l = {39}, m = "invokeSuspend", n = {"it"}, s = {"Z$0"})
/* loaded from: classes11.dex */
public final class SleepSpo2IntervalMonitorFragment$showScreen$1$1$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ SleepSpo2IntervalMonitorFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepSpo2IntervalMonitorFragment$showScreen$1$1$2(SleepSpo2IntervalMonitorFragment sleepSpo2IntervalMonitorFragment, Continuation<? super SleepSpo2IntervalMonitorFragment$showScreen$1$1$2> continuation) {
        super(2, continuation);
        this.this$0 = sleepSpo2IntervalMonitorFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SleepSpo2IntervalMonitorFragment$showScreen$1$1$2 sleepSpo2IntervalMonitorFragment$showScreen$1$1$2 = new SleepSpo2IntervalMonitorFragment$showScreen$1$1$2(this.this$0, continuation);
        sleepSpo2IntervalMonitorFragment$showScreen$1$1$2.Z$0 = ((Boolean) obj).booleanValue();
        return sleepSpo2IntervalMonitorFragment$showScreen$1$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        SleepSpo2IntervalMonitorViewModel sleepSpo2IntervalMonitorViewModelQ0 = this.this$0.q0();
        this.Z$0 = z;
        this.label = 1;
        Object objG0 = sleepSpo2IntervalMonitorViewModelQ0.G0(z, this);
        return objG0 == coroutine_suspended ? coroutine_suspended : objG0;
    }

    public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
        return ((SleepSpo2IntervalMonitorFragment$showScreen$1$1$2) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
