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
import com.oplus.aiunit.vision.hxj;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0014\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/spo2monitor/Spo2SettingViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/oplus/aiunit/vision/hxj;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/app/Activity;", "activity", XmlReader.VALUE_ENABLE, "interval", "F0", "(Landroid/app/Activity;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class Spo2SettingViewModel extends SHSettingBaseViewModel<hxj> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Spo2SettingViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ec A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F0(@Nullable Activity activity, boolean z, boolean z2, @NotNull Continuation<? super Boolean> continuation) {
        Spo2SettingViewModel$changeSpo2$1 spo2SettingViewModel$changeSpo2$1;
        Activity activity2;
        Activity activity3;
        boolean z3;
        Spo2SettingViewModel spo2SettingViewModel;
        if (continuation instanceof Spo2SettingViewModel$changeSpo2$1) {
            spo2SettingViewModel$changeSpo2$1 = (Spo2SettingViewModel$changeSpo2$1) continuation;
            int i = spo2SettingViewModel$changeSpo2$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                spo2SettingViewModel$changeSpo2$1.label = i - Integer.MIN_VALUE;
            } else {
                spo2SettingViewModel$changeSpo2$1 = new Spo2SettingViewModel$changeSpo2$1(this, continuation);
            }
        }
        Spo2SettingViewModel$changeSpo2$1 spo2SettingViewModel$changeSpo2$12 = spo2SettingViewModel$changeSpo2$1;
        Object objX = spo2SettingViewModel$changeSpo2$12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = spo2SettingViewModel$changeSpo2$12.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objX);
            if (z && activity != null) {
                int i3 = R$string.band_open_spo2;
                String strJ = w0h.j(R$string.band_open_spo2_notice);
                int i4 = R$string.settings_cancel;
                int i5 = R$string.settings_bluetooth_dialog_positive;
                spo2SettingViewModel$changeSpo2$12.L$0 = SpillingKt.nullOutSpilledVariable(activity);
                spo2SettingViewModel$changeSpo2$12.Z$0 = z;
                spo2SettingViewModel$changeSpo2$12.Z$1 = z2;
                spo2SettingViewModel$changeSpo2$12.label = 1;
                objX = kki.x(activity, i3, strJ, i4, i5, spo2SettingViewModel$changeSpo2$12);
                if (objX != coroutine_suspended) {
                    activity2 = activity;
                }
            }
            activity2 = activity;
            SHSettingViewModel sHSettingViewModelP0 = p0();
            SportHealthSetting sportHealthSetting = SportHealthSetting.OXIMETRY;
            MutableLiveData<Integer> mutableLiveDataR = sHSettingViewModelP0.r(sportHealthSetting, MapsKt.mapOf(TuplesKt.to(sportHealthSetting, bbo.h(z)), TuplesKt.to(SportHealthSetting.OXIMETRY_TYPE, bbo.h(z2))));
            spo2SettingViewModel$changeSpo2$12.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
            spo2SettingViewModel$changeSpo2$12.L$1 = this;
            spo2SettingViewModel$changeSpo2$12.Z$0 = z;
            spo2SettingViewModel$changeSpo2$12.Z$1 = z2;
            spo2SettingViewModel$changeSpo2$12.label = 2;
            objX = ExpandKt.a(mutableLiveDataR, spo2SettingViewModel$changeSpo2$12);
            if (objX != coroutine_suspended) {
                activity3 = activity2;
                z3 = z2;
                spo2SettingViewModel = this;
                Spo2SettingViewModel$changeSpo2$2 spo2SettingViewModel$changeSpo2$2 = new Spo2SettingViewModel$changeSpo2$2(this, null);
                spo2SettingViewModel$changeSpo2$12.L$0 = SpillingKt.nullOutSpilledVariable(activity3);
                spo2SettingViewModel$changeSpo2$12.L$1 = null;
                spo2SettingViewModel$changeSpo2$12.Z$0 = z;
                spo2SettingViewModel$changeSpo2$12.Z$1 = z3;
                spo2SettingViewModel$changeSpo2$12.label = 3;
                Object objB0 = spo2SettingViewModel.B0((Integer) objX, spo2SettingViewModel$changeSpo2$2, spo2SettingViewModel$changeSpo2$12);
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
            z3 = spo2SettingViewModel$changeSpo2$12.Z$1;
            z = spo2SettingViewModel$changeSpo2$12.Z$0;
            spo2SettingViewModel = (Spo2SettingViewModel) spo2SettingViewModel$changeSpo2$12.L$1;
            activity3 = (Activity) spo2SettingViewModel$changeSpo2$12.L$0;
            ResultKt.throwOnFailure(objX);
            Spo2SettingViewModel$changeSpo2$2 spo2SettingViewModel$changeSpo2$22 = new Spo2SettingViewModel$changeSpo2$2(this, null);
            spo2SettingViewModel$changeSpo2$12.L$0 = SpillingKt.nullOutSpilledVariable(activity3);
            spo2SettingViewModel$changeSpo2$12.L$1 = null;
            spo2SettingViewModel$changeSpo2$12.Z$0 = z;
            spo2SettingViewModel$changeSpo2$12.Z$1 = z3;
            spo2SettingViewModel$changeSpo2$12.label = 3;
            Object objB02 = spo2SettingViewModel.B0((Integer) objX, spo2SettingViewModel$changeSpo2$22, spo2SettingViewModel$changeSpo2$12);
            return objB02 != coroutine_suspended ? coroutine_suspended : objB02;
        }
        z2 = spo2SettingViewModel$changeSpo2$12.Z$1;
        z = spo2SettingViewModel$changeSpo2$12.Z$0;
        activity2 = (Activity) spo2SettingViewModel$changeSpo2$12.L$0;
        ResultKt.throwOnFailure(objX);
        if (!((Boolean) objX).booleanValue()) {
            return Boxing.boxBoolean(false);
        }
        SHSettingViewModel sHSettingViewModelP02 = p0();
        SportHealthSetting sportHealthSetting2 = SportHealthSetting.OXIMETRY;
        MutableLiveData<Integer> mutableLiveDataR2 = sHSettingViewModelP02.r(sportHealthSetting2, MapsKt.mapOf(TuplesKt.to(sportHealthSetting2, bbo.h(z)), TuplesKt.to(SportHealthSetting.OXIMETRY_TYPE, bbo.h(z2))));
        spo2SettingViewModel$changeSpo2$12.L$0 = SpillingKt.nullOutSpilledVariable(activity2);
        spo2SettingViewModel$changeSpo2$12.L$1 = this;
        spo2SettingViewModel$changeSpo2$12.Z$0 = z;
        spo2SettingViewModel$changeSpo2$12.Z$1 = z2;
        spo2SettingViewModel$changeSpo2$12.label = 2;
        objX = ExpandKt.a(mutableLiveDataR2, spo2SettingViewModel$changeSpo2$12);
        if (objX != coroutine_suspended) {
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super hxj> continuation) {
        return p0().v().getSpo2();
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
