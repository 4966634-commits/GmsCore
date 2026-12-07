package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.base.R$string;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.DailyActivityNotify;
import com.oplus.aiunit.vision.PrefStruct;
import com.oplus.aiunit.vision.apk;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.os;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.w0h;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/DailyActivityNofifyViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/oplus/aiunit/vision/os4;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setting", XmlReader.VALUE_ENABLE, "E0", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "F0", "()Lcom/oplus/aiunit/vision/os4;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DailyActivityNofifyViewModel extends SHSettingBaseViewModel<DailyActivityNotify> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DailyActivityNofifyViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E0(@NotNull SportHealthSetting sportHealthSetting, boolean z, @NotNull Continuation<? super Boolean> continuation) {
        DailyActivityNofifyViewModel$changeSetting$1 dailyActivityNofifyViewModel$changeSetting$1;
        if (continuation instanceof DailyActivityNofifyViewModel$changeSetting$1) {
            dailyActivityNofifyViewModel$changeSetting$1 = (DailyActivityNofifyViewModel$changeSetting$1) continuation;
            int i = dailyActivityNofifyViewModel$changeSetting$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                dailyActivityNofifyViewModel$changeSetting$1.label = i - Integer.MIN_VALUE;
            } else {
                dailyActivityNofifyViewModel$changeSetting$1 = new DailyActivityNofifyViewModel$changeSetting$1(this, continuation);
            }
        }
        Object objA = dailyActivityNofifyViewModel$changeSetting$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = dailyActivityNofifyViewModel$changeSetting$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            ip4 ip4Var = lo4.managerApi;
            if (!ip4Var.isCurrentConnected()) {
                iin.e(w0h.j(R$string.lib_base_device_disconnected_retry_later));
                return Boxing.boxBoolean(false);
            }
            if (h0().i5() && ip4Var.isStubModule()) {
                iin.e(w0h.j(com.heytap.health.devicemanager.api.R$string.devicemanager_toast_light_intelligence_new));
                return Boxing.boxBoolean(false);
            }
            f2b.o(getTAG(), "Change setting item=" + sportHealthSetting + " enable=" + z);
            MutableLiveData<Integer> mutableLiveDataS = p0().s(sportHealthSetting, z);
            dailyActivityNofifyViewModel$changeSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(sportHealthSetting);
            dailyActivityNofifyViewModel$changeSetting$1.L$1 = this;
            dailyActivityNofifyViewModel$changeSetting$1.Z$0 = z;
            dailyActivityNofifyViewModel$changeSetting$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataS, dailyActivityNofifyViewModel$changeSetting$1);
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
        z = dailyActivityNofifyViewModel$changeSetting$1.Z$0;
        this = (DailyActivityNofifyViewModel) dailyActivityNofifyViewModel$changeSetting$1.L$1;
        sportHealthSetting = (SportHealthSetting) dailyActivityNofifyViewModel$changeSetting$1.L$0;
        ResultKt.throwOnFailure(objA);
        dailyActivityNofifyViewModel$changeSetting$1.L$0 = SpillingKt.nullOutSpilledVariable(sportHealthSetting);
        dailyActivityNofifyViewModel$changeSetting$1.L$1 = null;
        dailyActivityNofifyViewModel$changeSetting$1.Z$0 = z;
        dailyActivityNofifyViewModel$changeSetting$1.label = 2;
        Object objA0 = this.A0((Integer) objA, dailyActivityNofifyViewModel$changeSetting$1);
        return objA0 == coroutine_suspended ? coroutine_suspended : objA0;
    }

    public final DailyActivityNotify F0() {
        PrefStruct prefStruct;
        os activityNotification = p0().v().getActivityNotification();
        boolean zBooleanValue = ((Boolean) ur5.d(n0().deviceMac).a(DailyActivityNofifyViewModel$dailyActivityNotify$isSmartWatch$1.INSTANCE)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) ur5.d(n0().deviceMac).a(DailyActivityNofifyViewModel$dailyActivityNotify$isBandType$1.INSTANCE)).booleanValue();
        PrefStruct prefStruct2 = new PrefStruct(w0h.j(com.heytap.health.settings.R$string.settings_goal_complete_notify_heisenberg), zBooleanValue ? w0h.j(com.heytap.health.settings.R$string.settings_goal_complete_notify_watch_desc) : w0h.j(com.heytap.health.settings.R$string.settings_goal_complete_notify_band_desc), null, activityNotification.getActivityCompleteNotifyEnable(), false, 20, null);
        if (apk.a(n0().deviceMac).b3()) {
            prefStruct = new PrefStruct(apk.a(n0().deviceMac).x3() ? w0h.j(com.heytap.health.settings.R$string.settings_activity_praise_heisenberg) : w0h.j(com.heytap.health.settings.R$string.settings_activity_praise), zBooleanValue2 ? w0h.j(com.heytap.health.settings.R$string.settings_activity_praise_band_desc) : w0h.j(com.heytap.health.settings.R$string.settings_activity_praise_desc), null, activityNotification.getActivityPraiseNotifyEnable(), false, 20, null);
        } else {
            prefStruct = null;
        }
        return new DailyActivityNotify(prefStruct2, prefStruct, new PrefStruct(w0h.j(com.heytap.health.settings.R$string.settings_health_daily_report), zBooleanValue2 ? w0h.j(com.heytap.health.settings.R$string.settings_health_daily_report_band_desc) : w0h.j(com.heytap.health.settings.R$string.settings_health_daily_report_desc), null, activityNotification.getHealthDailyReportEnable(), false, 20, null), new PrefStruct(w0h.j(com.heytap.health.settings.R$string.settings_health_week_report), zBooleanValue2 ? w0h.j(com.heytap.health.settings.R$string.settings_health_week_report_band_desc) : w0h.j(com.heytap.health.settings.R$string.settings_health_week_report_desc), null, activityNotification.getHealthWeekReportEnable(), false, 20, null));
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super DailyActivityNotify> continuation) {
        return F0();
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    public boolean m0() {
        return false;
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @NotNull
    public Set<SportHealthSetting> w0() {
        return SetsKt.linkedSetOf(SportHealthSetting.ACTIVITY_COMPLETE_NOTIFY_ENABLE, SportHealthSetting.ACTIVITY_PRAISE_NOTIFY_ENABLE, SportHealthSetting.HEALTH_DAILY_REPORT_ENABLE, SportHealthSetting.HEALTH_WEEK_REPORT_ENABLE);
    }
}
