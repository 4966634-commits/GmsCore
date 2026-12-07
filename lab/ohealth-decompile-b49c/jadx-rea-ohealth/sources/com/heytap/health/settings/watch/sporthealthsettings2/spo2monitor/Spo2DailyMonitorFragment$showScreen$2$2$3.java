package com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor;

import com.oplus.aiunit.vision.evj;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.Spo2DailyMonitorFragment$showScreen$2$2$3", f = "Spo2DailyMonitorUI.kt", i = {0}, l = {58}, m = "invokeSuspend", n = {"it"}, s = {"Z$0"})
/* loaded from: classes11.dex */
public final class Spo2DailyMonitorFragment$showScreen$2$2$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
    final /* synthetic */ evj $data;
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ Spo2DailyMonitorFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2DailyMonitorFragment$showScreen$2$2$3(Spo2DailyMonitorFragment spo2DailyMonitorFragment, evj evjVar, Continuation<? super Spo2DailyMonitorFragment$showScreen$2$2$3> continuation) {
        super(2, continuation);
        this.this$0 = spo2DailyMonitorFragment;
        this.$data = evjVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Spo2DailyMonitorFragment$showScreen$2$2$3 spo2DailyMonitorFragment$showScreen$2$2$3 = new Spo2DailyMonitorFragment$showScreen$2$2$3(this.this$0, this.$data, continuation);
        spo2DailyMonitorFragment$showScreen$2$2$3.Z$0 = ((Boolean) obj).booleanValue();
        return spo2DailyMonitorFragment$showScreen$2$2$3;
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
        Spo2DailyMonitorViewModel spo2DailyMonitorViewModelQ0 = this.this$0.q0();
        int lowSpo2WarningValue = this.$data.getLowSpo2WarningValue();
        this.Z$0 = z;
        this.label = 1;
        Object objF0 = spo2DailyMonitorViewModelQ0.F0(z, lowSpo2WarningValue, this);
        return objF0 == coroutine_suspended ? coroutine_suspended : objF0;
    }

    public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
        return ((Spo2DailyMonitorFragment$showScreen$2$2$3) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
