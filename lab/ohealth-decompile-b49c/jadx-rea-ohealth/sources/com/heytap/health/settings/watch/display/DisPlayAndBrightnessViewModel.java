package com.heytap.health.settings.watch.display;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.clockwork.api.common.settings.DisplayApi;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.settings.watch.display.DisPlayAndBrightnessViewModel;
import com.oplus.aiunit.vision.f2b;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001a8\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001e¨\u0006#"}, d2 = {"Lcom/heytap/health/settings/watch/display/DisPlayAndBrightnessViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "", "t", "(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;)V", "", "value", "x", "(Ljava/lang/String;Z)V", "", "w", "(Ljava/lang/String;I)V", "j", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "k", "getSP_NAME", "SP_NAME", "Landroidx/lifecycle/MutableLiveData;", CmcdData.STREAM_TYPE_LIVE, "Landroidx/lifecycle/MutableLiveData;", CmcdData.STREAMING_FORMAT_SS, "()Landroidx/lifecycle/MutableLiveData;", "tiltToWakeLiveData", CmcdData.OBJECT_TYPE_MANIFEST, "r", "screenOffTimeOutLiveData", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class DisPlayAndBrightnessViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "DisPlayBrightness";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String SP_NAME = "DisPlayBrightness";

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> tiltToWakeLiveData = new MutableLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> screenOffTimeOutLiveData = new MutableLiveData<>();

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

    public static final Unit u(DisPlayAndBrightnessViewModel disPlayAndBrightnessViewModel, SettingResult settingResult) {
        f2b.o(disPlayAndBrightnessViewModel.TAG, "screenOff timeOut setting value=" + settingResult.getValue() + " isError=" + settingResult.getIsError() + " isAbsent=" + settingResult.isAbsent());
        if (settingResult.getIsError() || settingResult.getValue() == null) {
            disPlayAndBrightnessViewModel.tiltToWakeLiveData.postValue(Boolean.FALSE);
        } else {
            LiveData liveData = disPlayAndBrightnessViewModel.tiltToWakeLiveData;
            Object value = settingResult.getValue();
            Intrinsics.checkNotNull(value);
            liveData.postValue(value);
        }
        return Unit.INSTANCE;
    }

    public static final Unit v(DisPlayAndBrightnessViewModel disPlayAndBrightnessViewModel, SettingResult settingResult) {
        f2b.o(disPlayAndBrightnessViewModel.TAG, "screenOffTimeOut setting value=" + settingResult.getValue() + " isError=" + settingResult.getIsError() + " isAbsent=" + settingResult.isAbsent());
        if (settingResult.getIsError() || settingResult.getValue() == null) {
            disPlayAndBrightnessViewModel.screenOffTimeOutLiveData.postValue(5);
        } else {
            Object value = settingResult.getValue();
            Intrinsics.checkNotNull(value);
            disPlayAndBrightnessViewModel.screenOffTimeOutLiveData.postValue(Integer.valueOf(((Number) value).intValue() / 1000));
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final MutableLiveData<Integer> r() {
        return this.screenOffTimeOutLiveData;
    }

    @NotNull
    public final MutableLiveData<Boolean> s() {
        return this.tiltToWakeLiveData;
    }

    public final void t(@NotNull String mac, @NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Watch watchQ = WearOsHelper.a.q(mac);
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Boolean> SETTING_TILT_TO_WAKE = DisplayApi.SETTING_TILT_TO_WAKE;
            Intrinsics.checkNotNullExpressionValue(SETTING_TILT_TO_WAKE, "SETTING_TILT_TO_WAKE");
            watchSettingsModel.subscribeTo(SETTING_TILT_TO_WAKE).toLiveData().observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.da6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DisPlayAndBrightnessViewModel.u(this.i, (SettingResult) obj);
                }
            }));
            WatchSpecificSetting<Integer> SETTING_SCREEN_OFF_TIMEOUT_MS = DisplayApi.SETTING_SCREEN_OFF_TIMEOUT_MS;
            Intrinsics.checkNotNullExpressionValue(SETTING_SCREEN_OFF_TIMEOUT_MS, "SETTING_SCREEN_OFF_TIMEOUT_MS");
            watchSettingsModel.subscribeTo(SETTING_SCREEN_OFF_TIMEOUT_MS).toLiveData().observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.ea6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DisPlayAndBrightnessViewModel.v(this.i, (SettingResult) obj);
                }
            }));
        }
    }

    public final void w(@NotNull String mac, int value) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o(this.TAG, "Change timeout_ms value=" + value);
        Watch watchQ = WearOsHelper.a.q(mac);
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Integer> SETTING_SCREEN_OFF_TIMEOUT_MS = DisplayApi.SETTING_SCREEN_OFF_TIMEOUT_MS;
            Intrinsics.checkNotNullExpressionValue(SETTING_SCREEN_OFF_TIMEOUT_MS, "SETTING_SCREEN_OFF_TIMEOUT_MS");
            watchSettingsModel.set(SETTING_SCREEN_OFF_TIMEOUT_MS, Integer.valueOf(value));
        }
    }

    public final void x(@NotNull String mac, boolean value) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o(this.TAG, "Change TiltToWake value=" + value);
        Watch watchQ = WearOsHelper.a.q(mac);
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Boolean> SETTING_TILT_TO_WAKE = DisplayApi.SETTING_TILT_TO_WAKE;
            Intrinsics.checkNotNullExpressionValue(SETTING_TILT_TO_WAKE, "SETTING_TILT_TO_WAKE");
            watchSettingsModel.set(SETTING_TILT_TO_WAKE, Boolean.valueOf(value));
        }
    }
}
