package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import com.oplus.aiunit.vision.SleepSettingDataForUI;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.WatchSleepModeSettingFragment$showNormal$2$3$4", f = "SleepAndRemindSettingUI.kt", i = {}, l = {178}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class WatchSleepModeSettingFragment$showNormal$2$3$4 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
    final /* synthetic */ SleepSettingDataForUI $data;
    final /* synthetic */ boolean $isSupportBedtimeMode;
    int label;
    final /* synthetic */ WatchSleepModeSettingFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchSleepModeSettingFragment$showNormal$2$3$4(WatchSleepModeSettingFragment watchSleepModeSettingFragment, boolean z, SleepSettingDataForUI sleepSettingDataForUI, Continuation<? super WatchSleepModeSettingFragment$showNormal$2$3$4> continuation) {
        super(2, continuation);
        this.this$0 = watchSleepModeSettingFragment;
        this.$isSupportBedtimeMode = z;
        this.$data = sleepSettingDataForUI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchSleepModeSettingFragment$showNormal$2$3$4(this.this$0, this.$isSupportBedtimeMode, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if ((!this.this$0.H2() && !this.$isSupportBedtimeMode) || !this.this$0.G2()) {
                zBooleanValue = false;
                return Boxing.boxBoolean(zBooleanValue);
            }
            SleepAndRemindSettingViewModel sleepAndRemindSettingViewModelQ0 = this.this$0.q0();
            boolean z = !this.$data.getAccRestEnable();
            this.label = 1;
            obj = sleepAndRemindSettingViewModelQ0.y0(z, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        zBooleanValue = ((Boolean) obj).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
        return ((WatchSleepModeSettingFragment$showNormal$2$3$4) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
