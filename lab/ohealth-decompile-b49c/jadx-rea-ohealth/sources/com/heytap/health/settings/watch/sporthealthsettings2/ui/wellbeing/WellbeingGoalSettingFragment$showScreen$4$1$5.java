package com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing;

import com.heytap.health.protocol.fitness.FitnessProto$FitnessCmdId;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingFragment$showScreen$4$1$5", f = "WellbeingGoalSettingUI.kt", i = {0}, l = {FitnessProto$FitnessCmdId.CMD_MCU_READ_SPORT_HEALTH_SETTING_VALUE}, m = "invokeSuspend", n = {"it"}, s = {"Z$0"})
/* loaded from: classes11.dex */
public final class WellbeingGoalSettingFragment$showScreen$4$1$5 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    /* synthetic */ boolean Z$0;
    int label;
    final /* synthetic */ WellbeingGoalSettingFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WellbeingGoalSettingFragment$showScreen$4$1$5(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, Continuation<? super WellbeingGoalSettingFragment$showScreen$4$1$5> continuation) {
        super(2, continuation);
        this.this$0 = wellbeingGoalSettingFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WellbeingGoalSettingFragment$showScreen$4$1$5 wellbeingGoalSettingFragment$showScreen$4$1$5 = new WellbeingGoalSettingFragment$showScreen$4$1$5(this.this$0, continuation);
        wellbeingGoalSettingFragment$showScreen$4$1$5.Z$0 = ((Boolean) obj).booleanValue();
        return wellbeingGoalSettingFragment$showScreen$4$1$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z = this.Z$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (z) {
                WellbeingGoalSettingViewModel wellbeingGoalSettingViewModelQ0 = this.this$0.q0();
                this.Z$0 = z;
                this.label = 1;
                obj = wellbeingGoalSettingViewModelQ0.P0(2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        ((Boolean) obj).getClass();
        return Unit.INSTANCE;
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((WellbeingGoalSettingFragment$showScreen$4$1$5) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
