package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.bbo;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SedentaryViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", XmlReader.VALUE_ENABLE, "isDisableInLunchBreak", "E0", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SedentaryViewModel extends SHSettingBaseViewModel<DeviceSettings> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SedentaryViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E0(boolean z, boolean z2, @NotNull Continuation<? super Boolean> continuation) {
        SedentaryViewModel$setSedentaryRemind$1 sedentaryViewModel$setSedentaryRemind$1;
        Map<SportHealthSetting, String> mapHashMapOf;
        if (continuation instanceof SedentaryViewModel$setSedentaryRemind$1) {
            sedentaryViewModel$setSedentaryRemind$1 = (SedentaryViewModel$setSedentaryRemind$1) continuation;
            int i = sedentaryViewModel$setSedentaryRemind$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                sedentaryViewModel$setSedentaryRemind$1.label = i - Integer.MIN_VALUE;
            } else {
                sedentaryViewModel$setSedentaryRemind$1 = new SedentaryViewModel$setSedentaryRemind$1(this, continuation);
            }
        }
        Object objA = sedentaryViewModel$setSedentaryRemind$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = sedentaryViewModel$setSedentaryRemind$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            SportHealthSetting sportHealthSetting = SportHealthSetting.SEDENTARY_REMIND_ENABLE;
            mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to(sportHealthSetting, bbo.h(z)), TuplesKt.to(SportHealthSetting.DISABLE_IN_LUNCH_BREAK, bbo.h(z2)));
            MutableLiveData<Integer> mutableLiveDataR = p0().r(sportHealthSetting, mapHashMapOf);
            sedentaryViewModel$setSedentaryRemind$1.L$0 = SpillingKt.nullOutSpilledVariable(mapHashMapOf);
            sedentaryViewModel$setSedentaryRemind$1.Z$0 = z;
            sedentaryViewModel$setSedentaryRemind$1.Z$1 = z2;
            sedentaryViewModel$setSedentaryRemind$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataR, sedentaryViewModel$setSedentaryRemind$1);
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
        z2 = sedentaryViewModel$setSedentaryRemind$1.Z$1;
        z = sedentaryViewModel$setSedentaryRemind$1.Z$0;
        mapHashMapOf = (HashMap) sedentaryViewModel$setSedentaryRemind$1.L$0;
        ResultKt.throwOnFailure(objA);
        Integer num = (Integer) objA;
        sedentaryViewModel$setSedentaryRemind$1.L$0 = SpillingKt.nullOutSpilledVariable(mapHashMapOf);
        sedentaryViewModel$setSedentaryRemind$1.L$1 = SpillingKt.nullOutSpilledVariable(num);
        sedentaryViewModel$setSedentaryRemind$1.Z$0 = z;
        sedentaryViewModel$setSedentaryRemind$1.Z$1 = z2;
        sedentaryViewModel$setSedentaryRemind$1.label = 2;
        Object objA0 = A0(num, sedentaryViewModel$setSedentaryRemind$1);
        return objA0 == coroutine_suspended ? coroutine_suspended : objA0;
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super DeviceSettings> continuation) {
        return p0().v();
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    public boolean m0() {
        return false;
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @NotNull
    public Set<SportHealthSetting> w0() {
        return SetsKt.linkedSetOf(SportHealthSetting.SEDENTARY_REMIND_ENABLE, SportHealthSetting.DISABLE_IN_LUNCH_BREAK);
    }
}
