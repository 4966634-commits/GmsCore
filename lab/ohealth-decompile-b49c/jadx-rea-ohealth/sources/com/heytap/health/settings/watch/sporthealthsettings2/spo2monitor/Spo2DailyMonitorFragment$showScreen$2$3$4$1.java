package com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor;

import com.coui.appcompat.preference.COUIListPreference;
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
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor.Spo2DailyMonitorFragment$showScreen$2$3$4$1", f = "Spo2DailyMonitorUI.kt", i = {0}, l = {78}, m = "invokeSuspend", n = {"picked"}, s = {"I$0"})
/* loaded from: classes11.dex */
public final class Spo2DailyMonitorFragment$showScreen$2$3$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $it;
    final /* synthetic */ COUIListPreference $this_singleSelect;
    int I$0;
    int label;
    final /* synthetic */ Spo2DailyMonitorFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2DailyMonitorFragment$showScreen$2$3$4$1(COUIListPreference cOUIListPreference, Object obj, Spo2DailyMonitorFragment spo2DailyMonitorFragment, Continuation<? super Spo2DailyMonitorFragment$showScreen$2$3$4$1> continuation) {
        super(2, continuation);
        this.$this_singleSelect = cOUIListPreference;
        this.$it = obj;
        this.this$0 = spo2DailyMonitorFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Spo2DailyMonitorFragment$showScreen$2$3$4$1(this.$this_singleSelect, this.$it, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$this_singleSelect.setEnabled(false);
            int i2 = Integer.parseInt(this.$it.toString());
            Spo2DailyMonitorViewModel spo2DailyMonitorViewModelQ0 = this.this$0.q0();
            this.I$0 = i2;
            this.label = 1;
            obj = spo2DailyMonitorViewModelQ0.F0(true, i2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            this.$this_singleSelect.setValue(String.valueOf(this.this$0.q0().X().getLowSpo2WarningValue()));
        }
        this.$this_singleSelect.setEnabled(true);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((Spo2DailyMonitorFragment$showScreen$2$3$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
