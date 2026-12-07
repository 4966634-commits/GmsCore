package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.sporthealth.blib.helper.ExpandKt;
import com.oplus.aiunit.vision.QuietHeartRateSetting;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.hkf;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u00108\u0006X\u0086D¢\u0006\f\n\u0004\b\u0016\u0010\u000e\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u00108\u0006X\u0086D¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/QuietHRSettingViewModel;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingBaseViewModel;", "Lcom/oplus/aiunit/vision/fkf;", "Landroidx/lifecycle/SavedStateHandle;", "stateHandle", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "m0", "()Z", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "w0", "()Ljava/util/Set;", "I", "(Landroidx/lifecycle/SavedStateHandle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "heartRateType", XmlReader.VALUE_ENABLE, "value", "G0", "(IZILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "E0", "()I", "TYPE_HEART_RATE_HIGH", "z", "F0", "TYPE_HEART_RATE_LOW", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class QuietHRSettingViewModel extends SHSettingBaseViewModel<QuietHeartRateSetting> {

    /* renamed from: y, reason: from kotlin metadata */
    public final int TYPE_HEART_RATE_HIGH;

    /* renamed from: z, reason: from kotlin metadata */
    public final int TYPE_HEART_RATE_LOW;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuietHRSettingViewModel(@NotNull SavedStateHandle stateHandle) {
        super(stateHandle);
        Intrinsics.checkNotNullParameter(stateHandle, "stateHandle");
        this.TYPE_HEART_RATE_HIGH = 1;
        this.TYPE_HEART_RATE_LOW = 2;
    }

    /* renamed from: E0, reason: from getter */
    public final int getTYPE_HEART_RATE_HIGH() {
        return this.TYPE_HEART_RATE_HIGH;
    }

    /* renamed from: F0, reason: from getter */
    public final int getTYPE_HEART_RATE_LOW() {
        return this.TYPE_HEART_RATE_LOW;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G0(int i, boolean z, int i2, @NotNull Continuation<? super Boolean> continuation) {
        QuietHRSettingViewModel$setQuietRateRemind$1 quietHRSettingViewModel$setQuietRateRemind$1;
        Map<SportHealthSetting, String> map;
        if (continuation instanceof QuietHRSettingViewModel$setQuietRateRemind$1) {
            quietHRSettingViewModel$setQuietRateRemind$1 = (QuietHRSettingViewModel$setQuietRateRemind$1) continuation;
            int i3 = quietHRSettingViewModel$setQuietRateRemind$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                quietHRSettingViewModel$setQuietRateRemind$1.label = i3 - Integer.MIN_VALUE;
            } else {
                quietHRSettingViewModel$setQuietRateRemind$1 = new QuietHRSettingViewModel$setQuietRateRemind$1(this, continuation);
            }
        }
        Object objA = quietHRSettingViewModel$setQuietRateRemind$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = quietHRSettingViewModel$setQuietRateRemind$1.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(objA);
            dxg.h("1000607", z ? "0" : "1");
            map = new HashMap<>();
            SportHealthSetting sportHealthSetting = SportHealthSetting.QUIET_RATE_NOTIFICATION_ENABLE;
            map.put(sportHealthSetting, bbo.h(z));
            if (i == this.TYPE_HEART_RATE_HIGH) {
                map.put(SportHealthSetting.QUIET_RATE_VALUE, bbo.s(i2));
                map.put(SportHealthSetting.QUIET_RATE_LOW_VALUE, bbo.s(p0().v().getQuietHeartRate().getQuietHeartRateLowValue()));
            } else {
                map.put(SportHealthSetting.QUIET_RATE_LOW_VALUE, bbo.s(i2));
                map.put(SportHealthSetting.QUIET_RATE_VALUE, bbo.s(p0().v().getQuietHeartRate().getQuietHeartRateValue()));
            }
            MutableLiveData<Integer> mutableLiveDataR = p0().r(sportHealthSetting, map);
            quietHRSettingViewModel$setQuietRateRemind$1.L$0 = SpillingKt.nullOutSpilledVariable(map);
            quietHRSettingViewModel$setQuietRateRemind$1.I$0 = i;
            quietHRSettingViewModel$setQuietRateRemind$1.Z$0 = z;
            quietHRSettingViewModel$setQuietRateRemind$1.I$1 = i2;
            quietHRSettingViewModel$setQuietRateRemind$1.label = 1;
            objA = ExpandKt.a(mutableLiveDataR, quietHRSettingViewModel$setQuietRateRemind$1);
            if (objA != coroutine_suspended) {
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objA);
            return objA;
        }
        i2 = quietHRSettingViewModel$setQuietRateRemind$1.I$1;
        z = quietHRSettingViewModel$setQuietRateRemind$1.Z$0;
        i = quietHRSettingViewModel$setQuietRateRemind$1.I$0;
        map = (HashMap) quietHRSettingViewModel$setQuietRateRemind$1.L$0;
        ResultKt.throwOnFailure(objA);
        Integer num = (Integer) objA;
        quietHRSettingViewModel$setQuietRateRemind$1.L$0 = SpillingKt.nullOutSpilledVariable(map);
        quietHRSettingViewModel$setQuietRateRemind$1.L$1 = SpillingKt.nullOutSpilledVariable(num);
        quietHRSettingViewModel$setQuietRateRemind$1.I$0 = i;
        quietHRSettingViewModel$setQuietRateRemind$1.Z$0 = z;
        quietHRSettingViewModel$setQuietRateRemind$1.I$1 = i2;
        quietHRSettingViewModel$setQuietRateRemind$1.label = 2;
        Object objA0 = A0(num, quietHRSettingViewModel$setQuietRateRemind$1);
        return objA0 == coroutine_suspended ? coroutine_suspended : objA0;
    }

    @Override // com.heytap.sporthealth.blib.basic.BasicStateViewModel
    @Nullable
    public Object I(@NotNull SavedStateHandle savedStateHandle, @NotNull Continuation<? super QuietHeartRateSetting> continuation) {
        hkf quietHeartRate = p0().v().getQuietHeartRate();
        return new QuietHeartRateSetting(quietHeartRate.getQuietRateNotificationEnable(), quietHeartRate.getQuietHeartRateValue(), quietHeartRate.getQuietHeartRateLowValue());
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    public boolean m0() {
        return false;
    }

    @Override // com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingBaseViewModel
    @NotNull
    public Set<SportHealthSetting> w0() {
        return SetsKt.linkedSetOf(SportHealthSetting.QUIET_RATE_NOTIFICATION_ENABLE, SportHealthSetting.QUIET_RATE_VALUE, SportHealthSetting.QUIET_RATE_LOW_VALUE);
    }
}
