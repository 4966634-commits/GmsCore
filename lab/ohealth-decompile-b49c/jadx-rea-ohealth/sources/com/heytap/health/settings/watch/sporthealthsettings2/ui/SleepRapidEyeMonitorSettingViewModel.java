package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SleepRapidEyeMonitorSettingViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", XmlReader.VALUE_ENABLE, "E0", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepRapidEyeMonitorSettingViewModel extends SHSettingBaseViewModel<Boolean> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepRapidEyeMonitorSettingViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E0(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        SleepRapidEyeMonitorSettingViewModel$changeState$1 sleepRapidEyeMonitorSettingViewModel$changeState$1;
        if (continuation instanceof SleepRapidEyeMonitorSettingViewModel$changeState$1) {
            sleepRapidEyeMonitorSettingViewModel$changeState$1 = (SleepRapidEyeMonitorSettingViewModel$changeState$1) continuation;
            int i = sleepRapidEyeMonitorSettingViewModel$changeState$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sleepRapidEyeMonitorSettingViewModel$changeState$1.label = i - Integer.MIN_VALUE;
            } else {
                sleepRapidEyeMonitorSettingViewModel$changeState$1 = new SleepRapidEyeMonitorSettingViewModel$changeState$1(this, continuation);
            }
        }
        Object objA = sleepRapidEyeMonitorSettingViewModel$changeState$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sleepRapidEyeMonitorSettingViewModel$changeState$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            MutableLiveData<Integer> mutableLiveDataS = p0().s(SportHealthSetting.SLEEP_REM_ENABLE, z);
            sleepRapidEyeMonitorSettingViewModel$changeState$1.L$0 = this;
            sleepRapidEyeMonitorSettingViewModel$changeState$1.Z$0 = z;
            sleepRapidEyeMonitorSettingViewModel$changeState$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataS, sleepRapidEyeMonitorSettingViewModel$changeState$1);
            if (objA != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        z = sleepRapidEyeMonitorSettingViewModel$changeState$1.Z$0;
        this = (SleepRapidEyeMonitorSettingViewModel) sleepRapidEyeMonitorSettingViewModel$changeState$1.L$0;
        ResultKt.throwOnFailure(objA);
        sleepRapidEyeMonitorSettingViewModel$changeState$1.L$0 = null;
        sleepRapidEyeMonitorSettingViewModel$changeState$1.Z$0 = z;
        sleepRapidEyeMonitorSettingViewModel$changeState$1.label = 2;
        Object objA0 = this.A0((Integer) objA, sleepRapidEyeMonitorSettingViewModel$changeState$1);
        return objA0 == coroutine_suspended ? coroutine_suspended : objA0;
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(p0().v().getSleepRem().getSwitchEnable());
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    public boolean m0() {
        return false;
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @NotNull
    public Set<SportHealthSetting> w0() {
        return SetsKt.linkedSetOf(SportHealthSetting.SLEEP_REM_ENABLE);
    }
}
