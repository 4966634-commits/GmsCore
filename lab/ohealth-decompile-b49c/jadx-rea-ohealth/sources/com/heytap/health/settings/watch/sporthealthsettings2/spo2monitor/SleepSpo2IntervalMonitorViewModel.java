package com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.device.entity.DeviceParam;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingViewModel;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.hxj;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\b¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/SleepSpo2IntervalMonitorViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/heytap/health/device/entity/DeviceParam;", "F0", "()Lcom/heytap/health/device/entity/DeviceParam;", XmlReader.VALUE_ENABLE, "G0", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E0", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SleepSpo2IntervalMonitorViewModel extends SHSettingBaseViewModel<Boolean> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SleepSpo2IntervalMonitorViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    public final boolean E0() {
        hxj spo2 = p0().v().getSpo2();
        return spo2.getOximetryEnable() && spo2.getOximetryType() == 1;
    }

    @NotNull
    public final DeviceParam F0() {
        return n0();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G0(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        SleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1 sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1;
        if (continuation instanceof SleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1) {
            sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1 = (SleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1) continuation;
            int i = sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1.label = i - Integer.MIN_VALUE;
            } else {
                sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1 = new SleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1(this, continuation);
            }
        }
        Object objA = sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            SHSettingViewModel sHSettingViewModelP0 = p0();
            SportHealthSetting sportHealthSetting = SportHealthSetting.OXIMETRY;
            MutableLiveData<Integer> mutableLiveDataR = sHSettingViewModelP0.r(sportHealthSetting, MapsKt.mapOf(TuplesKt.to(sportHealthSetting, bbo.h(z)), TuplesKt.to(SportHealthSetting.OXIMETRY_TYPE, bbo.s(1))));
            sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1.L$0 = this;
            sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1.Z$0 = z;
            sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataR, sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1);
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
        z = sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1.Z$0;
        this = (SleepSpo2IntervalMonitorViewModel) sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1.L$0;
        ResultKt.throwOnFailure(objA);
        sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1.L$0 = null;
        sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1.Z$0 = z;
        sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1.label = 2;
        Object objA0 = this.A0((Integer) objA, sleepSpo2IntervalMonitorViewModel$setSpo2Monitor$1);
        return objA0 == coroutine_suspended ? coroutine_suspended : objA0;
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super Boolean> continuation) {
        return Boxing.boxBoolean(E0());
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    public boolean m0() {
        return false;
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @NotNull
    public Set<SportHealthSetting> w0() {
        return SetsKt.linkedSetOf(SportHealthSetting.OXIMETRY, SportHealthSetting.OXIMETRY_TYPE);
    }
}
