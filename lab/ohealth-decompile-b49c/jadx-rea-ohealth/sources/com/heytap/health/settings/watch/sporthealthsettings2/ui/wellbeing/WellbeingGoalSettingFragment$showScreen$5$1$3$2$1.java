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
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.heytap.health.settings.watch.sporthealthsettings2.ui.wellbeing.WellbeingGoalSettingFragment$showScreen$5$1$3$2$1", f = "WellbeingGoalSettingUI.kt", i = {}, l = {FitnessProto$FitnessCmdId.CMD_MCU_SETTINGS_COMMON_DATA2_VALUE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class WellbeingGoalSettingFragment$showScreen$5$1$3$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Object $it;
    int label;
    final /* synthetic */ WellbeingGoalSettingFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WellbeingGoalSettingFragment$showScreen$5$1$3$2$1(WellbeingGoalSettingFragment wellbeingGoalSettingFragment, Object obj, Continuation<? super WellbeingGoalSettingFragment$showScreen$5$1$3$2$1> continuation) {
        super(2, continuation);
        this.this$0 = wellbeingGoalSettingFragment;
        this.$it = obj;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WellbeingGoalSettingFragment$showScreen$5$1$3$2$1(this.this$0, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            WellbeingGoalSettingViewModel wellbeingGoalSettingViewModelQ0 = this.this$0.q0();
            int i2 = Integer.parseInt(this.$it.toString());
            this.label = 1;
            if (wellbeingGoalSettingViewModelQ0.G0(i2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WellbeingGoalSettingFragment$showScreen$5$1$3$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
