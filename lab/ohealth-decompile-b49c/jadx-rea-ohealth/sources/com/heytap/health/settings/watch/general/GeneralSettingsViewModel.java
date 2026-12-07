package com.heytap.health.settings.watch.general;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.clockwork.api.common.settings.MediaControlsApi;
import com.google.android.clockwork.api.common.settings.UnreadDotApi;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.settings.watch.general.GeneralSettingsViewModel;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00138\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/heytap/health/settings/watch/general/GeneralSettingsViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "", "t", "(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;)V", "", "value", "x", "(Ljava/lang/String;Z)V", "w", "j", "Ljava/lang/String;", "TAG", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", CmcdData.STREAMING_FORMAT_SS, "()Landroidx/lifecycle/MutableLiveData;", "showUnreadDotLiveData", CmcdData.STREAM_TYPE_LIVE, "r", "autoLaunchMediaControlLiveData", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class GeneralSettingsViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "GeneralSettingsViewMode";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> showUnreadDotLiveData = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> autoLaunchMediaControlLiveData = new MutableLiveData<>();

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

    public static final Unit u(GeneralSettingsViewModel generalSettingsViewModel, SettingResult settingResult) {
        f2b.o(generalSettingsViewModel.TAG, "setting show unread dot value=" + settingResult.getValue() + " isError=" + settingResult.getIsError() + " isAbsent=" + settingResult.isAbsent());
        if (settingResult.getIsError() || settingResult.getValue() == null) {
            generalSettingsViewModel.showUnreadDotLiveData.postValue(Boolean.FALSE);
        } else {
            LiveData liveData = generalSettingsViewModel.showUnreadDotLiveData;
            Object value = settingResult.getValue();
            Intrinsics.checkNotNull(value);
            liveData.postValue(value);
        }
        return Unit.INSTANCE;
    }

    public static final Unit v(GeneralSettingsViewModel generalSettingsViewModel, SettingResult settingResult) {
        f2b.o(generalSettingsViewModel.TAG, "auto launch media control value=" + settingResult.getValue() + " isError=" + settingResult.getIsError() + " isAbsent=" + settingResult.isAbsent());
        if (settingResult.getIsError() || settingResult.getValue() == null) {
            generalSettingsViewModel.autoLaunchMediaControlLiveData.postValue(Boolean.FALSE);
        } else {
            LiveData liveData = generalSettingsViewModel.autoLaunchMediaControlLiveData;
            Object value = settingResult.getValue();
            Intrinsics.checkNotNull(value);
            liveData.postValue(value);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final MutableLiveData<Boolean> r() {
        return this.autoLaunchMediaControlLiveData;
    }

    @NotNull
    public final MutableLiveData<Boolean> s() {
        return this.showUnreadDotLiveData;
    }

    public final void t(@NotNull String mac, @NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Watch watchQ = WearOsHelper.a.q(mac);
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Boolean> SETTING_SHOW_UNREAD_DOT = UnreadDotApi.SETTING_SHOW_UNREAD_DOT;
            Intrinsics.checkNotNullExpressionValue(SETTING_SHOW_UNREAD_DOT, "SETTING_SHOW_UNREAD_DOT");
            watchSettingsModel.subscribeTo(SETTING_SHOW_UNREAD_DOT).toLiveData().observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.pc8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeneralSettingsViewModel.u(this.i, (SettingResult) obj);
                }
            }));
            WatchSpecificSetting<Boolean> SETTING_AUTO_LAUNCH = MediaControlsApi.SETTING_AUTO_LAUNCH;
            Intrinsics.checkNotNullExpressionValue(SETTING_AUTO_LAUNCH, "SETTING_AUTO_LAUNCH");
            watchSettingsModel.subscribeTo(SETTING_AUTO_LAUNCH).toLiveData().observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.qc8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GeneralSettingsViewModel.v(this.i, (SettingResult) obj);
                }
            }));
        }
    }

    public final void w(@NotNull String mac, boolean value) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o(this.TAG, "Change auto launch media control value=" + value);
        Watch watchQ = WearOsHelper.a.q(mac);
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Boolean> SETTING_AUTO_LAUNCH = MediaControlsApi.SETTING_AUTO_LAUNCH;
            Intrinsics.checkNotNullExpressionValue(SETTING_AUTO_LAUNCH, "SETTING_AUTO_LAUNCH");
            watchSettingsModel.set(SETTING_AUTO_LAUNCH, Boolean.valueOf(value));
        }
    }

    public final void x(@NotNull String mac, boolean value) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o(this.TAG, "Change show unread dot value=" + value);
        Watch watchQ = WearOsHelper.a.q(mac);
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Boolean> SETTING_SHOW_UNREAD_DOT = UnreadDotApi.SETTING_SHOW_UNREAD_DOT;
            Intrinsics.checkNotNullExpressionValue(SETTING_SHOW_UNREAD_DOT, "SETTING_SHOW_UNREAD_DOT");
            watchSettingsModel.set(SETTING_SHOW_UNREAD_DOT, Boolean.valueOf(value));
        }
    }
}
