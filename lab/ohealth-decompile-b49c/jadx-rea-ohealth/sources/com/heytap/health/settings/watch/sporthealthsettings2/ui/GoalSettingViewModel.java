package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.wrc;
import com.oplus.aiunit.vision.xt7;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000f\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0011\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/GoalSettingViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "stepGoal", "", "H0", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "activityGoal", "F0", "goal", "G0", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public class GoalSettingViewModel extends SHSettingBaseViewModel<DeviceSettings> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoalSettingViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    public static /* synthetic */ Object E0(GoalSettingViewModel goalSettingViewModel, SavedStateHandle savedStateHandle, Continuation<? super DeviceSettings> continuation) {
        return goalSettingViewModel.p0().v();
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if (B0(r7, r2, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F0(int i, @NotNull Continuation<? super Unit> continuation) {
        GoalSettingViewModel$saveActivityGoal$1 goalSettingViewModel$saveActivityGoal$1;
        if (continuation instanceof GoalSettingViewModel$saveActivityGoal$1) {
            goalSettingViewModel$saveActivityGoal$1 = (GoalSettingViewModel$saveActivityGoal$1) continuation;
            int i2 = goalSettingViewModel$saveActivityGoal$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                goalSettingViewModel$saveActivityGoal$1.label = i2 - Integer.MIN_VALUE;
            } else {
                goalSettingViewModel$saveActivityGoal$1 = new GoalSettingViewModel$saveActivityGoal$1(this, continuation);
            }
        }
        Object objA = goalSettingViewModel$saveActivityGoal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = goalSettingViewModel$saveActivityGoal$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!wrc.e()) {
                xt7.l(R$string.settings_device_network_disconnect);
                return Unit.INSTANCE;
            }
            MutableLiveData<Integer> mutableLiveDataP = p0().p(SportHealthSetting.ACTIVITY_GOAL_VALUE, i);
            goalSettingViewModel$saveActivityGoal$1.I$0 = i;
            goalSettingViewModel$saveActivityGoal$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataP, goalSettingViewModel$saveActivityGoal$1);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return Unit.INSTANCE;
        }
        i = goalSettingViewModel$saveActivityGoal$1.I$0;
        ResultKt.throwOnFailure(objA);
        Integer num = (Integer) objA;
        GoalSettingViewModel$saveActivityGoal$2 goalSettingViewModel$saveActivityGoal$2 = new GoalSettingViewModel$saveActivityGoal$2(this, null);
        goalSettingViewModel$saveActivityGoal$1.L$0 = SpillingKt.nullOutSpilledVariable(num);
        goalSettingViewModel$saveActivityGoal$1.I$0 = i;
        goalSettingViewModel$saveActivityGoal$1.label = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if (B0(r7, r2, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G0(int i, @NotNull Continuation<? super Unit> continuation) {
        GoalSettingViewModel$saveMeditationBreathGoal$1 goalSettingViewModel$saveMeditationBreathGoal$1;
        if (continuation instanceof GoalSettingViewModel$saveMeditationBreathGoal$1) {
            goalSettingViewModel$saveMeditationBreathGoal$1 = (GoalSettingViewModel$saveMeditationBreathGoal$1) continuation;
            int i2 = goalSettingViewModel$saveMeditationBreathGoal$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                goalSettingViewModel$saveMeditationBreathGoal$1.label = i2 - Integer.MIN_VALUE;
            } else {
                goalSettingViewModel$saveMeditationBreathGoal$1 = new GoalSettingViewModel$saveMeditationBreathGoal$1(this, continuation);
            }
        }
        Object objA = goalSettingViewModel$saveMeditationBreathGoal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = goalSettingViewModel$saveMeditationBreathGoal$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!wrc.e()) {
                xt7.l(R$string.settings_device_network_disconnect);
                return Unit.INSTANCE;
            }
            MutableLiveData<Integer> mutableLiveDataP = p0().p(SportHealthSetting.MEDITATION_BREATH_VALUE, i);
            goalSettingViewModel$saveMeditationBreathGoal$1.I$0 = i;
            goalSettingViewModel$saveMeditationBreathGoal$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataP, goalSettingViewModel$saveMeditationBreathGoal$1);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return Unit.INSTANCE;
        }
        i = goalSettingViewModel$saveMeditationBreathGoal$1.I$0;
        ResultKt.throwOnFailure(objA);
        Integer num = (Integer) objA;
        GoalSettingViewModel$saveMeditationBreathGoal$2 goalSettingViewModel$saveMeditationBreathGoal$2 = new GoalSettingViewModel$saveMeditationBreathGoal$2(this, null);
        goalSettingViewModel$saveMeditationBreathGoal$1.L$0 = SpillingKt.nullOutSpilledVariable(num);
        goalSettingViewModel$saveMeditationBreathGoal$1.I$0 = i;
        goalSettingViewModel$saveMeditationBreathGoal$1.label = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if (B0(r7, r2, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object H0(int i, @NotNull Continuation<? super Unit> continuation) {
        GoalSettingViewModel$saveStepGoal$1 goalSettingViewModel$saveStepGoal$1;
        if (continuation instanceof GoalSettingViewModel$saveStepGoal$1) {
            goalSettingViewModel$saveStepGoal$1 = (GoalSettingViewModel$saveStepGoal$1) continuation;
            int i2 = goalSettingViewModel$saveStepGoal$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                goalSettingViewModel$saveStepGoal$1.label = i2 - Integer.MIN_VALUE;
            } else {
                goalSettingViewModel$saveStepGoal$1 = new GoalSettingViewModel$saveStepGoal$1(this, continuation);
            }
        }
        Object objA = goalSettingViewModel$saveStepGoal$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = goalSettingViewModel$saveStepGoal$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!wrc.e()) {
                xt7.l(R$string.settings_device_network_disconnect);
                return Unit.INSTANCE;
            }
            MutableLiveData<Integer> mutableLiveDataP = p0().p(SportHealthSetting.STEP_GOAL_VALUE, i);
            goalSettingViewModel$saveStepGoal$1.I$0 = i;
            goalSettingViewModel$saveStepGoal$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataP, goalSettingViewModel$saveStepGoal$1);
            if (objA != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return Unit.INSTANCE;
        }
        i = goalSettingViewModel$saveStepGoal$1.I$0;
        ResultKt.throwOnFailure(objA);
        Integer num = (Integer) objA;
        GoalSettingViewModel$saveStepGoal$2 goalSettingViewModel$saveStepGoal$2 = new GoalSettingViewModel$saveStepGoal$2(this, null);
        goalSettingViewModel$saveStepGoal$1.L$0 = SpillingKt.nullOutSpilledVariable(num);
        goalSettingViewModel$saveStepGoal$1.I$0 = i;
        goalSettingViewModel$saveStepGoal$1.label = 2;
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super DeviceSettings> continuation) {
        return E0(this, savedStateHandle, continuation);
    }
}
