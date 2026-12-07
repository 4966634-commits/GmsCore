package com.heytap.health.settings.watch.wearpreference;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.clockwork.api.common.settings.WristOrientationApi;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.settings.watch.wearpreference.WearingPreferenceViewModel;
import com.oplus.aiunit.vision.f2b;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/settings/watch/wearpreference/WearingPreferenceViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;)V", "", "value", "v", "(Ljava/lang/String;I)V", "u", "j", "Ljava/lang/String;", "TAG", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "r", "()Landroidx/lifecycle/MutableLiveData;", "wristLiveData", CmcdData.STREAM_TYPE_LIVE, TtmlNode.TAG_P, "crownLiveData", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class WearingPreferenceViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearingPreferenceView";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> wristLiveData = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> crownLiveData = new MutableLiveData<>();

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public a(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    public static final Unit t(WearingPreferenceViewModel wearingPreferenceViewModel, SettingResult settingResult) {
        f2b.o(wearingPreferenceViewModel.TAG, "setting wrist orientation mode value=" + settingResult.getValue() + " isError=" + settingResult.getIsError() + " isAbsent=" + settingResult.isAbsent());
        if (settingResult.getIsError() || settingResult.getValue() == null) {
            wearingPreferenceViewModel.wristLiveData.postValue(0);
            wearingPreferenceViewModel.crownLiveData.postValue(0);
        } else {
            Object value = settingResult.getValue();
            Intrinsics.checkNotNull(value);
            int iIntValue = (((Number) value).intValue() >> 1) & 1;
            Object value2 = settingResult.getValue();
            Intrinsics.checkNotNull(value2);
            int iIntValue2 = ((Number) value2).intValue() & 1;
            wearingPreferenceViewModel.wristLiveData.postValue(Integer.valueOf(iIntValue));
            wearingPreferenceViewModel.crownLiveData.postValue(Integer.valueOf(iIntValue2));
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final MutableLiveData<Integer> p() {
        return this.crownLiveData;
    }

    @NotNull
    public final MutableLiveData<Integer> r() {
        return this.wristLiveData;
    }

    public final void s(@NotNull String mac, @NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Watch watchQ = WearOsHelper.a.q(mac);
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Integer> SETTING_WRIST_ORIENTATION_MODE = WristOrientationApi.SETTING_WRIST_ORIENTATION_MODE;
            Intrinsics.checkNotNullExpressionValue(SETTING_WRIST_ORIENTATION_MODE, "SETTING_WRIST_ORIENTATION_MODE");
            watchSettingsModel.subscribeTo(SETTING_WRIST_ORIENTATION_MODE).toLiveData().observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.a7p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WearingPreferenceViewModel.t(this.i, (SettingResult) obj);
                }
            }));
        }
    }

    public final void u(@NotNull String mac, int value) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o(this.TAG, "Change crown orientation mode value=" + value);
        Watch watchQ = WearOsHelper.a.q(mac);
        Integer value2 = this.wristLiveData.getValue();
        StringBuilder sb = new StringBuilder();
        sb.append(value2);
        sb.append(value);
        int i = Integer.parseInt(sb.toString(), CharsKt.checkRadix(2));
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Integer> SETTING_WRIST_ORIENTATION_MODE = WristOrientationApi.SETTING_WRIST_ORIENTATION_MODE;
            Intrinsics.checkNotNullExpressionValue(SETTING_WRIST_ORIENTATION_MODE, "SETTING_WRIST_ORIENTATION_MODE");
            watchSettingsModel.set(SETTING_WRIST_ORIENTATION_MODE, Integer.valueOf(i));
        }
    }

    public final void v(@NotNull String mac, int value) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o(this.TAG, "Change wrist orientation mode value=" + value);
        Watch watchQ = WearOsHelper.a.q(mac);
        Integer value2 = this.crownLiveData.getValue();
        StringBuilder sb = new StringBuilder();
        sb.append(value);
        sb.append(value2);
        int i = Integer.parseInt(sb.toString(), CharsKt.checkRadix(2));
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Integer> SETTING_WRIST_ORIENTATION_MODE = WristOrientationApi.SETTING_WRIST_ORIENTATION_MODE;
            Intrinsics.checkNotNullExpressionValue(SETTING_WRIST_ORIENTATION_MODE, "SETTING_WRIST_ORIENTATION_MODE");
            watchSettingsModel.set(SETTING_WRIST_ORIENTATION_MODE, Integer.valueOf(i));
        }
    }
}
