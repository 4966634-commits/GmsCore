package com.heytap.health.settings.watch.sporthealthsettings2.snoringriskassessment;

import android.app.Activity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingViewModel;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.SnoringRisk;
import com.oplus.aiunit.vision.apk;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.kki;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.wrc;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0017\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0018\u0010\u0016J\u000f\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/snoringriskassessment/SnoringRiskViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/oplus/aiunit/vision/erj;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/app/Activity;", "activity", XmlReader.VALUE_ENABLE, "P0", "(Landroid/app/Activity;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "L0", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "J0", "N0", "R0", "()Lcom/oplus/aiunit/vision/erj;", "I0", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SnoringRiskViewModel extends SHSettingBaseViewModel<SnoringRisk> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnoringRiskViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    public static final /* synthetic */ Object K0(SnoringRiskViewModel snoringRiskViewModel, Continuation continuation) {
        return snoringRiskViewModel.R0();
    }

    public static final /* synthetic */ Object M0(SnoringRiskViewModel snoringRiskViewModel, Continuation continuation) {
        return snoringRiskViewModel.R0();
    }

    public static final /* synthetic */ Object O0(SnoringRiskViewModel snoringRiskViewModel, Continuation continuation) {
        return snoringRiskViewModel.R0();
    }

    public static final /* synthetic */ Object Q0(SnoringRiskViewModel snoringRiskViewModel, Continuation continuation) {
        return snoringRiskViewModel.R0();
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super SnoringRisk> continuation) {
        return R0();
    }

    public final boolean I0() {
        if (nl0.f() || wrc.e()) {
            return true;
        }
        iin.e(w0h.j(R$string.settings_device_network_disconnect));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object J0(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        SnoringRiskViewModel$setAutoFileCleanUp$1 snoringRiskViewModel$setAutoFileCleanUp$1;
        SnoringRiskViewModel snoringRiskViewModel;
        if (continuation instanceof SnoringRiskViewModel$setAutoFileCleanUp$1) {
            snoringRiskViewModel$setAutoFileCleanUp$1 = (SnoringRiskViewModel$setAutoFileCleanUp$1) continuation;
            int i = snoringRiskViewModel$setAutoFileCleanUp$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                snoringRiskViewModel$setAutoFileCleanUp$1.label = i - Integer.MIN_VALUE;
            } else {
                snoringRiskViewModel$setAutoFileCleanUp$1 = new SnoringRiskViewModel$setAutoFileCleanUp$1(this, continuation);
            }
        }
        Object objA = snoringRiskViewModel$setAutoFileCleanUp$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = snoringRiskViewModel$setAutoFileCleanUp$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!I0()) {
                return Boxing.boxBoolean(false);
            }
            MutableLiveData<Integer> mutableLiveDataS = p0().s(SportHealthSetting.AUTO_CLEAN_UP_AUDIO_FILE_ENABLE, z);
            snoringRiskViewModel$setAutoFileCleanUp$1.L$0 = this;
            snoringRiskViewModel$setAutoFileCleanUp$1.Z$0 = z;
            snoringRiskViewModel$setAutoFileCleanUp$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataS, snoringRiskViewModel$setAutoFileCleanUp$1);
            if (objA != coroutine_suspended) {
                snoringRiskViewModel = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        z = snoringRiskViewModel$setAutoFileCleanUp$1.Z$0;
        snoringRiskViewModel = (SnoringRiskViewModel) snoringRiskViewModel$setAutoFileCleanUp$1.L$0;
        ResultKt.throwOnFailure(objA);
        SnoringRiskViewModel$setAutoFileCleanUp$2 snoringRiskViewModel$setAutoFileCleanUp$2 = new SnoringRiskViewModel$setAutoFileCleanUp$2(this);
        snoringRiskViewModel$setAutoFileCleanUp$1.L$0 = null;
        snoringRiskViewModel$setAutoFileCleanUp$1.Z$0 = z;
        snoringRiskViewModel$setAutoFileCleanUp$1.label = 2;
        Object objB0 = snoringRiskViewModel.B0((Integer) objA, snoringRiskViewModel$setAutoFileCleanUp$2, snoringRiskViewModel$setAutoFileCleanUp$1);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object L0(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        SnoringRiskViewModel$setAutoStop$1 snoringRiskViewModel$setAutoStop$1;
        SnoringRiskViewModel snoringRiskViewModel;
        if (continuation instanceof SnoringRiskViewModel$setAutoStop$1) {
            snoringRiskViewModel$setAutoStop$1 = (SnoringRiskViewModel$setAutoStop$1) continuation;
            int i = snoringRiskViewModel$setAutoStop$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                snoringRiskViewModel$setAutoStop$1.label = i - Integer.MIN_VALUE;
            } else {
                snoringRiskViewModel$setAutoStop$1 = new SnoringRiskViewModel$setAutoStop$1(this, continuation);
            }
        }
        Object objA = snoringRiskViewModel$setAutoStop$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = snoringRiskViewModel$setAutoStop$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!I0()) {
                return Boxing.boxBoolean(false);
            }
            MutableLiveData<Integer> mutableLiveDataS = p0().s(SportHealthSetting.AUTO_STOP_AUDIO_FILE_ENABLE, z);
            snoringRiskViewModel$setAutoStop$1.L$0 = this;
            snoringRiskViewModel$setAutoStop$1.Z$0 = z;
            snoringRiskViewModel$setAutoStop$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataS, snoringRiskViewModel$setAutoStop$1);
            if (objA != coroutine_suspended) {
                snoringRiskViewModel = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        z = snoringRiskViewModel$setAutoStop$1.Z$0;
        snoringRiskViewModel = (SnoringRiskViewModel) snoringRiskViewModel$setAutoStop$1.L$0;
        ResultKt.throwOnFailure(objA);
        SnoringRiskViewModel$setAutoStop$2 snoringRiskViewModel$setAutoStop$2 = new SnoringRiskViewModel$setAutoStop$2(this);
        snoringRiskViewModel$setAutoStop$1.L$0 = null;
        snoringRiskViewModel$setAutoStop$1.Z$0 = z;
        snoringRiskViewModel$setAutoStop$1.label = 2;
        Object objB0 = snoringRiskViewModel.B0((Integer) objA, snoringRiskViewModel$setAutoStop$2, snoringRiskViewModel$setAutoStop$1);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object N0(boolean z, @NotNull Continuation<? super Boolean> continuation) {
        SnoringRiskViewModel$setSaveToCloud$1 snoringRiskViewModel$setSaveToCloud$1;
        SnoringRiskViewModel snoringRiskViewModel;
        if (continuation instanceof SnoringRiskViewModel$setSaveToCloud$1) {
            snoringRiskViewModel$setSaveToCloud$1 = (SnoringRiskViewModel$setSaveToCloud$1) continuation;
            int i = snoringRiskViewModel$setSaveToCloud$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                snoringRiskViewModel$setSaveToCloud$1.label = i - Integer.MIN_VALUE;
            } else {
                snoringRiskViewModel$setSaveToCloud$1 = new SnoringRiskViewModel$setSaveToCloud$1(this, continuation);
            }
        }
        Object objA = snoringRiskViewModel$setSaveToCloud$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = snoringRiskViewModel$setSaveToCloud$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!I0()) {
                return Boxing.boxBoolean(false);
            }
            MutableLiveData<Integer> mutableLiveDataS = p0().s(SportHealthSetting.AUDIO_FILE_KEEP_TO_CLOUD_ENABLE, z);
            snoringRiskViewModel$setSaveToCloud$1.L$0 = this;
            snoringRiskViewModel$setSaveToCloud$1.Z$0 = z;
            snoringRiskViewModel$setSaveToCloud$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataS, snoringRiskViewModel$setSaveToCloud$1);
            if (objA != coroutine_suspended) {
                snoringRiskViewModel = this;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        z = snoringRiskViewModel$setSaveToCloud$1.Z$0;
        snoringRiskViewModel = (SnoringRiskViewModel) snoringRiskViewModel$setSaveToCloud$1.L$0;
        ResultKt.throwOnFailure(objA);
        SnoringRiskViewModel$setSaveToCloud$2 snoringRiskViewModel$setSaveToCloud$2 = new SnoringRiskViewModel$setSaveToCloud$2(this);
        snoringRiskViewModel$setSaveToCloud$1.L$0 = null;
        snoringRiskViewModel$setSaveToCloud$1.Z$0 = z;
        snoringRiskViewModel$setSaveToCloud$1.label = 2;
        Object objB0 = snoringRiskViewModel.B0((Integer) objA, snoringRiskViewModel$setSaveToCloud$2, snoringRiskViewModel$setSaveToCloud$1);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0111 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object P0(@NotNull Activity activity, boolean z, @NotNull Continuation<? super Boolean> continuation) {
        SnoringRiskViewModel$setSnoringRiskAssessment$1 snoringRiskViewModel$setSnoringRiskAssessment$1;
        MutableLiveData<Integer> mutableLiveDataR;
        MutableLiveData<Integer> mutableLiveData;
        Activity activity2;
        boolean z2;
        SnoringRiskViewModel snoringRiskViewModel;
        if (continuation instanceof SnoringRiskViewModel$setSnoringRiskAssessment$1) {
            snoringRiskViewModel$setSnoringRiskAssessment$1 = (SnoringRiskViewModel$setSnoringRiskAssessment$1) continuation;
            int i = snoringRiskViewModel$setSnoringRiskAssessment$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                snoringRiskViewModel$setSnoringRiskAssessment$1.label = i - Integer.MIN_VALUE;
            } else {
                snoringRiskViewModel$setSnoringRiskAssessment$1 = new SnoringRiskViewModel$setSnoringRiskAssessment$1(this, continuation);
            }
        }
        SnoringRiskViewModel$setSnoringRiskAssessment$1 snoringRiskViewModel$setSnoringRiskAssessment$12 = snoringRiskViewModel$setSnoringRiskAssessment$1;
        Object objX = snoringRiskViewModel$setSnoringRiskAssessment$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = snoringRiskViewModel$setSnoringRiskAssessment$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objX);
            if (z) {
                int i3 = R$string.settings_osa_open_title;
                String strJ = w0h.j(R$string.settings_osa_open_desc);
                int i4 = R$string.settings_cancel;
                int i5 = R$string.band_setting_spo2_dialog_sure;
                snoringRiskViewModel$setSnoringRiskAssessment$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                snoringRiskViewModel$setSnoringRiskAssessment$12.Z$0 = z;
                snoringRiskViewModel$setSnoringRiskAssessment$12.label = 1;
                objX = kki.x(activity, i3, strJ, i4, i5, snoringRiskViewModel$setSnoringRiskAssessment$12);
                if (objX != coroutine_suspended) {
                    activity = activity;
                }
            }
            if (apk.a(n0().deviceMac).U3()) {
                SHSettingViewModel sHSettingViewModelP0 = p0();
                SportHealthSetting sportHealthSetting = SportHealthSetting.OXIMETRY;
                mutableLiveDataR = sHSettingViewModelP0.r(sportHealthSetting, MapsKt.mapOf(TuplesKt.to(sportHealthSetting, bbo.h(z)), TuplesKt.to(SportHealthSetting.OXIMETRY_TYPE, bbo.s(0))));
            } else {
                mutableLiveDataR = p0().s(SportHealthSetting.OSA_ENABLE, z);
            }
            mutableLiveData = mutableLiveDataR;
            snoringRiskViewModel$setSnoringRiskAssessment$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
            snoringRiskViewModel$setSnoringRiskAssessment$12.L$1 = SpillingKt.nullOutSpilledVariable(mutableLiveData);
            snoringRiskViewModel$setSnoringRiskAssessment$12.L$2 = this;
            snoringRiskViewModel$setSnoringRiskAssessment$12.Z$0 = z;
            snoringRiskViewModel$setSnoringRiskAssessment$12.label = 2;
            objX = ExpandKt.a(mutableLiveData, snoringRiskViewModel$setSnoringRiskAssessment$12);
            if (objX != coroutine_suspended) {
                activity2 = activity;
                z2 = z;
                snoringRiskViewModel = this;
                SnoringRiskViewModel$setSnoringRiskAssessment$2 snoringRiskViewModel$setSnoringRiskAssessment$2 = new SnoringRiskViewModel$setSnoringRiskAssessment$2(this);
                snoringRiskViewModel$setSnoringRiskAssessment$12.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
                snoringRiskViewModel$setSnoringRiskAssessment$12.L$1 = SpillingKt.nullOutSpilledVariable(mutableLiveData);
                snoringRiskViewModel$setSnoringRiskAssessment$12.L$2 = null;
                snoringRiskViewModel$setSnoringRiskAssessment$12.Z$0 = z2;
                snoringRiskViewModel$setSnoringRiskAssessment$12.label = 3;
                Object objB0 = snoringRiskViewModel.B0((Integer) objX, snoringRiskViewModel$setSnoringRiskAssessment$2, snoringRiskViewModel$setSnoringRiskAssessment$12);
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
            z2 = snoringRiskViewModel$setSnoringRiskAssessment$12.Z$0;
            snoringRiskViewModel = (SnoringRiskViewModel) snoringRiskViewModel$setSnoringRiskAssessment$12.L$2;
            mutableLiveData = (MutableLiveData) snoringRiskViewModel$setSnoringRiskAssessment$12.L$1;
            activity2 = (Activity) snoringRiskViewModel$setSnoringRiskAssessment$12.L$0;
            ResultKt.throwOnFailure(objX);
            SnoringRiskViewModel$setSnoringRiskAssessment$2 snoringRiskViewModel$setSnoringRiskAssessment$22 = new SnoringRiskViewModel$setSnoringRiskAssessment$2(this);
            snoringRiskViewModel$setSnoringRiskAssessment$12.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
            snoringRiskViewModel$setSnoringRiskAssessment$12.L$1 = SpillingKt.nullOutSpilledVariable(mutableLiveData);
            snoringRiskViewModel$setSnoringRiskAssessment$12.L$2 = null;
            snoringRiskViewModel$setSnoringRiskAssessment$12.Z$0 = z2;
            snoringRiskViewModel$setSnoringRiskAssessment$12.label = 3;
            Object objB02 = snoringRiskViewModel.B0((Integer) objX, snoringRiskViewModel$setSnoringRiskAssessment$22, snoringRiskViewModel$setSnoringRiskAssessment$12);
            return objB02 != coroutine_suspended ? coroutine_suspended : objB02;
        }
        z = snoringRiskViewModel$setSnoringRiskAssessment$12.Z$0;
        activity = (Activity) snoringRiskViewModel$setSnoringRiskAssessment$12.L$0;
        ResultKt.throwOnFailure(objX);
        if (!((Boolean) objX).booleanValue()) {
            return Boxing.boxBoolean(false);
        }
        if (apk.a(n0().deviceMac).U3()) {
        }
        mutableLiveData = mutableLiveDataR;
        snoringRiskViewModel$setSnoringRiskAssessment$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
        snoringRiskViewModel$setSnoringRiskAssessment$12.L$1 = SpillingKt.nullOutSpilledVariable(mutableLiveData);
        snoringRiskViewModel$setSnoringRiskAssessment$12.L$2 = this;
        snoringRiskViewModel$setSnoringRiskAssessment$12.Z$0 = z;
        snoringRiskViewModel$setSnoringRiskAssessment$12.label = 2;
        objX = ExpandKt.a(mutableLiveData, snoringRiskViewModel$setSnoringRiskAssessment$12);
        if (objX != coroutine_suspended) {
        }
    }

    public final SnoringRisk R0() {
        DeviceSettings deviceSettingsV = p0().v();
        if (apk.a(n0().deviceMac).U3()) {
            return new SnoringRisk(deviceSettingsV.getOsa().getSwitchEnable(), deviceSettingsV.getOsa().getAutoStopAudioFileEnable(), deviceSettingsV.getOsa().getAutoCleanUpAudioFileEnable(), deviceSettingsV.getOsa().getAudioFileKeepToCloudEnable());
        }
        return new SnoringRisk(deviceSettingsV.getSpo2().getOximetryEnable() && deviceSettingsV.getSpo2().getOximetryType() == 0, deviceSettingsV.getSpo2().getAutoStopAudioFileEnable(), deviceSettingsV.getSpo2().getAutoCleanUpAudioFileEnable(), deviceSettingsV.getSpo2().getAudioFileKeepToCloudEnable());
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    public boolean m0() {
        return false;
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @NotNull
    public Set<SportHealthSetting> w0() {
        return SetsKt.linkedSetOf(SportHealthSetting.OSA_ENABLE, SportHealthSetting.OXIMETRY, SportHealthSetting.OXIMETRY_TYPE, SportHealthSetting.AUTO_STOP_AUDIO_FILE_ENABLE, SportHealthSetting.AUTO_CLEAN_UP_AUDIO_FILE_ENABLE, SportHealthSetting.AUDIO_FILE_KEEP_TO_CLOUD_ENABLE);
    }
}
