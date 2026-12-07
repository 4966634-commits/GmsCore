package com.heytap.health.settings.watch.sporthealthsettings2.spo2monitor;

import android.app.Activity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingViewModel;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.evj;
import com.oplus.aiunit.vision.kki;
import com.oplus.aiunit.vision.w0h;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2DailyMonitorViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/oplus/aiunit/vision/evj;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/app/Activity;", "activity", XmlReader.VALUE_ENABLE, "G0", "(Landroid/app/Activity;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "value", "F0", "(ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class Spo2DailyMonitorViewModel extends SHSettingBaseViewModel<evj> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2DailyMonitorViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F0(boolean z, int i, @NotNull Continuation<? super Boolean> continuation) {
        Spo2DailyMonitorViewModel$setSpo2LowWarning$1 spo2DailyMonitorViewModel$setSpo2LowWarning$1;
        if (continuation instanceof Spo2DailyMonitorViewModel$setSpo2LowWarning$1) {
            spo2DailyMonitorViewModel$setSpo2LowWarning$1 = (Spo2DailyMonitorViewModel$setSpo2LowWarning$1) continuation;
            int i2 = spo2DailyMonitorViewModel$setSpo2LowWarning$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                spo2DailyMonitorViewModel$setSpo2LowWarning$1.label = i2 - Integer.MIN_VALUE;
            } else {
                spo2DailyMonitorViewModel$setSpo2LowWarning$1 = new Spo2DailyMonitorViewModel$setSpo2LowWarning$1(this, continuation);
            }
        }
        Object objA = spo2DailyMonitorViewModel$setSpo2LowWarning$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = spo2DailyMonitorViewModel$setSpo2LowWarning$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            SHSettingViewModel sHSettingViewModelP0 = p0();
            SportHealthSetting sportHealthSetting = SportHealthSetting.LOW_SPO2_WARNING_ENABLE;
            MutableLiveData<Integer> mutableLiveDataR = sHSettingViewModelP0.r(sportHealthSetting, MapsKt.mapOf(TuplesKt.to(sportHealthSetting, bbo.h(z)), TuplesKt.to(SportHealthSetting.SPO2_WARNING_VALUE, bbo.s(i))));
            spo2DailyMonitorViewModel$setSpo2LowWarning$1.Z$0 = z;
            spo2DailyMonitorViewModel$setSpo2LowWarning$1.I$0 = i;
            spo2DailyMonitorViewModel$setSpo2LowWarning$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataR, spo2DailyMonitorViewModel$setSpo2LowWarning$1);
            if (objA != coroutine_suspended) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        i = spo2DailyMonitorViewModel$setSpo2LowWarning$1.I$0;
        z = spo2DailyMonitorViewModel$setSpo2LowWarning$1.Z$0;
        ResultKt.throwOnFailure(objA);
        Integer num = (Integer) objA;
        Spo2DailyMonitorViewModel$setSpo2LowWarning$2 spo2DailyMonitorViewModel$setSpo2LowWarning$2 = new Spo2DailyMonitorViewModel$setSpo2LowWarning$2(this, null);
        spo2DailyMonitorViewModel$setSpo2LowWarning$1.L$0 = SpillingKt.nullOutSpilledVariable(num);
        spo2DailyMonitorViewModel$setSpo2LowWarning$1.Z$0 = z;
        spo2DailyMonitorViewModel$setSpo2LowWarning$1.I$0 = i;
        spo2DailyMonitorViewModel$setSpo2LowWarning$1.label = 2;
        Object objB0 = B0(num, spo2DailyMonitorViewModel$setSpo2LowWarning$2, spo2DailyMonitorViewModel$setSpo2LowWarning$1);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G0(@NotNull Activity activity, boolean z, @NotNull Continuation<? super Boolean> continuation) {
        Spo2DailyMonitorViewModel$setSpo2Monitor$1 spo2DailyMonitorViewModel$setSpo2Monitor$1;
        Activity activity2;
        boolean z2;
        if (continuation instanceof Spo2DailyMonitorViewModel$setSpo2Monitor$1) {
            spo2DailyMonitorViewModel$setSpo2Monitor$1 = (Spo2DailyMonitorViewModel$setSpo2Monitor$1) continuation;
            int i = spo2DailyMonitorViewModel$setSpo2Monitor$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                spo2DailyMonitorViewModel$setSpo2Monitor$1.label = i - Integer.MIN_VALUE;
            } else {
                spo2DailyMonitorViewModel$setSpo2Monitor$1 = new Spo2DailyMonitorViewModel$setSpo2Monitor$1(this, continuation);
            }
        }
        Spo2DailyMonitorViewModel$setSpo2Monitor$1 spo2DailyMonitorViewModel$setSpo2Monitor$12 = spo2DailyMonitorViewModel$setSpo2Monitor$1;
        Object objX = spo2DailyMonitorViewModel$setSpo2Monitor$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = spo2DailyMonitorViewModel$setSpo2Monitor$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objX);
            if (z) {
                int i3 = R$string.band_spo2_auto_monitor;
                String strJ = w0h.j(R$string.band_spo2_auto_monitor_desc);
                int i4 = R$string.settings_cancel;
                int i5 = R$string.band_setting_spo2_dialog_sure;
                spo2DailyMonitorViewModel$setSpo2Monitor$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                spo2DailyMonitorViewModel$setSpo2Monitor$12.Z$0 = z;
                spo2DailyMonitorViewModel$setSpo2Monitor$12.label = 1;
                objX = kki.x(activity, i3, strJ, i4, i5, spo2DailyMonitorViewModel$setSpo2Monitor$12);
                if (objX != coroutine_suspended) {
                    activity = activity;
                }
            }
            SHSettingViewModel sHSettingViewModelP0 = p0();
            SportHealthSetting sportHealthSetting = SportHealthSetting.SPO2_ALL_DAY_MONITOR_ENABLE;
            MutableLiveData<Integer> mutableLiveDataR = sHSettingViewModelP0.r(sportHealthSetting, MapsKt.mapOf(TuplesKt.to(sportHealthSetting, bbo.h(z))));
            spo2DailyMonitorViewModel$setSpo2Monitor$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
            spo2DailyMonitorViewModel$setSpo2Monitor$12.Z$0 = z;
            spo2DailyMonitorViewModel$setSpo2Monitor$12.label = 2;
            objX = ExpandKt.a(mutableLiveDataR, spo2DailyMonitorViewModel$setSpo2Monitor$12);
            if (objX != coroutine_suspended) {
                boolean z3 = z;
                activity2 = activity;
                z2 = z3;
                Integer num = (Integer) objX;
                Spo2DailyMonitorViewModel$setSpo2Monitor$2 spo2DailyMonitorViewModel$setSpo2Monitor$2 = new Spo2DailyMonitorViewModel$setSpo2Monitor$2(this, null);
                spo2DailyMonitorViewModel$setSpo2Monitor$12.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
                spo2DailyMonitorViewModel$setSpo2Monitor$12.L$1 = SpillingKt.nullOutSpilledVariable(num);
                spo2DailyMonitorViewModel$setSpo2Monitor$12.Z$0 = z2;
                spo2DailyMonitorViewModel$setSpo2Monitor$12.label = 3;
                Object objB0 = B0(num, spo2DailyMonitorViewModel$setSpo2Monitor$2, spo2DailyMonitorViewModel$setSpo2Monitor$12);
                if (objB0 != coroutine_suspended) {
                }
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objX);
                return objX;
            }
            z2 = spo2DailyMonitorViewModel$setSpo2Monitor$12.Z$0;
            activity2 = (Activity) spo2DailyMonitorViewModel$setSpo2Monitor$12.L$0;
            ResultKt.throwOnFailure(objX);
            Integer num2 = (Integer) objX;
            Spo2DailyMonitorViewModel$setSpo2Monitor$2 spo2DailyMonitorViewModel$setSpo2Monitor$22 = new Spo2DailyMonitorViewModel$setSpo2Monitor$2(this, null);
            spo2DailyMonitorViewModel$setSpo2Monitor$12.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
            spo2DailyMonitorViewModel$setSpo2Monitor$12.L$1 = SpillingKt.nullOutSpilledVariable(num2);
            spo2DailyMonitorViewModel$setSpo2Monitor$12.Z$0 = z2;
            spo2DailyMonitorViewModel$setSpo2Monitor$12.label = 3;
            Object objB02 = B0(num2, spo2DailyMonitorViewModel$setSpo2Monitor$22, spo2DailyMonitorViewModel$setSpo2Monitor$12);
            return objB02 != coroutine_suspended ? coroutine_suspended : objB02;
        }
        z = spo2DailyMonitorViewModel$setSpo2Monitor$12.Z$0;
        activity = (Activity) spo2DailyMonitorViewModel$setSpo2Monitor$12.L$0;
        ResultKt.throwOnFailure(objX);
        if (!((Boolean) objX).booleanValue()) {
            return Boxing.boxBoolean(false);
        }
        SHSettingViewModel sHSettingViewModelP02 = p0();
        SportHealthSetting sportHealthSetting2 = SportHealthSetting.SPO2_ALL_DAY_MONITOR_ENABLE;
        MutableLiveData<Integer> mutableLiveDataR2 = sHSettingViewModelP02.r(sportHealthSetting2, MapsKt.mapOf(TuplesKt.to(sportHealthSetting2, bbo.h(z))));
        spo2DailyMonitorViewModel$setSpo2Monitor$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
        spo2DailyMonitorViewModel$setSpo2Monitor$12.Z$0 = z;
        spo2DailyMonitorViewModel$setSpo2Monitor$12.label = 2;
        objX = ExpandKt.a(mutableLiveDataR2, spo2DailyMonitorViewModel$setSpo2Monitor$12);
        if (objX != coroutine_suspended) {
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super evj> continuation) {
        return p0().v().getSpo2AllDayMonitor();
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    public boolean m0() {
        return false;
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @NotNull
    public Set<SportHealthSetting> w0() {
        return SetsKt.linkedSetOf(SportHealthSetting.SPO2_ALL_DAY_MONITOR_ENABLE, SportHealthSetting.LOW_SPO2_WARNING_ENABLE, SportHealthSetting.SPO2_WARNING_VALUE);
    }
}
