package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.blb;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.zyk;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SportHeartRateViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/oplus/aiunit/vision/zyk;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", XmlReader.VALUE_ENABLE, "", "value", "E0", "(ZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class SportHeartRateViewModel extends SHSettingBaseViewModel<zyk> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SportHeartRateViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object E0(boolean z, int i, @NotNull Continuation<? super Boolean> continuation) {
        SportHeartRateViewModel$setSportHeartRateRemind$1 sportHeartRateViewModel$setSportHeartRateRemind$1;
        if (continuation instanceof SportHeartRateViewModel$setSportHeartRateRemind$1) {
            sportHeartRateViewModel$setSportHeartRateRemind$1 = (SportHeartRateViewModel$setSportHeartRateRemind$1) continuation;
            int i2 = sportHeartRateViewModel$setSportHeartRateRemind$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sportHeartRateViewModel$setSportHeartRateRemind$1.label = i2 - Integer.MIN_VALUE;
            } else {
                sportHeartRateViewModel$setSportHeartRateRemind$1 = new SportHeartRateViewModel$setSportHeartRateRemind$1(this, continuation);
            }
        }
        Object objA = sportHeartRateViewModel$setSportHeartRateRemind$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = sportHeartRateViewModel$setSportHeartRateRemind$1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objA);
            if (s0()) {
                dxg.h("1000606", z ? blb.a : blb.b);
                dxg.h("1000617", String.valueOf(i));
            }
            SHSettingViewModel sHSettingViewModelP0 = p0();
            SportHealthSetting sportHealthSetting = SportHealthSetting.HIGH_RATE_NOTIFICATION_ENABLE;
            MutableLiveData<Integer> mutableLiveDataR = sHSettingViewModelP0.r(sportHealthSetting, MapsKt.mapOf(TuplesKt.to(sportHealthSetting, bbo.h(z)), TuplesKt.to(SportHealthSetting.HIGH_RATE_VALUE, bbo.s(i))));
            sportHeartRateViewModel$setSportHeartRateRemind$1.Z$0 = z;
            sportHeartRateViewModel$setSportHeartRateRemind$1.I$0 = i;
            sportHeartRateViewModel$setSportHeartRateRemind$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataR, sportHeartRateViewModel$setSportHeartRateRemind$1);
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
        i = sportHeartRateViewModel$setSportHeartRateRemind$1.I$0;
        z = sportHeartRateViewModel$setSportHeartRateRemind$1.Z$0;
        ResultKt.throwOnFailure(objA);
        Integer num = (Integer) objA;
        SportHeartRateViewModel$setSportHeartRateRemind$2 sportHeartRateViewModel$setSportHeartRateRemind$2 = new SportHeartRateViewModel$setSportHeartRateRemind$2(this, null);
        sportHeartRateViewModel$setSportHeartRateRemind$1.L$0 = SpillingKt.nullOutSpilledVariable(num);
        sportHeartRateViewModel$setSportHeartRateRemind$1.Z$0 = z;
        sportHeartRateViewModel$setSportHeartRateRemind$1.I$0 = i;
        sportHeartRateViewModel$setSportHeartRateRemind$1.label = 2;
        Object objB0 = B0(num, sportHeartRateViewModel$setSportHeartRateRemind$2, sportHeartRateViewModel$setSportHeartRateRemind$1);
        return objB0 == coroutine_suspended ? coroutine_suspended : objB0;
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super zyk> continuation) {
        return p0().v().getSportsHeartRate();
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    public boolean m0() {
        return false;
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @NotNull
    public Set<SportHealthSetting> w0() {
        return SetsKt.linkedSetOf(SportHealthSetting.HIGH_RATE_NOTIFICATION_ENABLE, SportHealthSetting.HIGH_RATE_VALUE);
    }
}
