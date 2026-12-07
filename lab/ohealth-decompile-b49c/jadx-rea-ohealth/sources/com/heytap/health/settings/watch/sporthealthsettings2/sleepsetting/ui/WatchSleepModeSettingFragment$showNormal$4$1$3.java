package com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui;

import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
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
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.sleepsetting.ui.WatchSleepModeSettingFragment$showNormal$4$1$3", f = "SleepAndRemindSettingUI.kt", i = {0}, l = {ScreenMirrorSportProto.OPPO_SPORT_TYPE.STRENGTH_TRAINING_PRO_VALUE}, m = "invokeSuspend", n = {"it"}, s = {"Z$0"})
/* loaded from: classes11.dex */
public final class WatchSleepModeSettingFragment$showNormal$4$1$3 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ WatchSleepModeSettingFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchSleepModeSettingFragment$showNormal$4$1$3(WatchSleepModeSettingFragment watchSleepModeSettingFragment, Continuation<? super WatchSleepModeSettingFragment$showNormal$4$1$3> continuation) {
        super(2, continuation);
        this.this$0 = watchSleepModeSettingFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WatchSleepModeSettingFragment$showNormal$4$1$3 watchSleepModeSettingFragment$showNormal$4$1$3 = new WatchSleepModeSettingFragment$showNormal$4$1$3(this.this$0, continuation);
        watchSleepModeSettingFragment$showNormal$4$1$3.Z$0 = ((Boolean) obj).booleanValue();
        return watchSleepModeSettingFragment$showNormal$4$1$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        boolean z = this.Z$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            zBooleanValue = false;
            if (this.this$0.H2() && this.this$0.K2(false)) {
                SleepAndRemindSettingViewModel sleepAndRemindSettingViewModelQ0 = this.this$0.q0();
                this.Z$0 = z;
                this.label = 1;
                obj = sleepAndRemindSettingViewModelQ0.O0(z, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Boxing.boxBoolean(zBooleanValue);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        zBooleanValue = ((Boolean) obj).booleanValue();
        return Boxing.boxBoolean(zBooleanValue);
    }

    public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
        return ((WatchSleepModeSettingFragment$showNormal$4$1$3) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
