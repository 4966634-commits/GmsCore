package com.heytap.health.settings.watch.accessibility;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.google.android.clockwork.api.common.settings.AccessibilityApi;
import com.google.android.clockwork.api.common.settings.DisplayApi;
import com.google.android.libraries.wear.companion.settings.manager.WatchSettingsModel;
import com.google.android.libraries.wear.companion.watch.Watch;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.google.android.libraries.wear.protogen.manager.SettingResult;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.devicemanager.util.WearOsHelper;
import com.heytap.health.settings.watch.accessibility.AccessibilitySettingViewModel;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001d8\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010!R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u001d8\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010!¨\u0006)"}, d2 = {"Lcom/heytap/health/settings/watch/accessibility/AccessibilitySettingViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "", "w", "(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;)V", "", XmlReader.VALUE_ENABLE, "D", "(Ljava/lang/String;Z)V", "C", "", TtmlNode.ATTR_TTS_FONT_SIZE, "B", "(Ljava/lang/String;F)V", "", CmcdData.STREAMING_FORMAT_SS, "(F)I", "index", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(I)F", "j", "Ljava/lang/String;", "TAG", "Landroidx/lifecycle/MutableLiveData;", "k", "Landroidx/lifecycle/MutableLiveData;", "v", "()Landroidx/lifecycle/MutableLiveData;", "zoomLiveData", CmcdData.STREAM_TYPE_LIVE, "u", "talkbackLiveData", CmcdData.OBJECT_TYPE_MANIFEST, "t", "fontSizeLiveData", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class AccessibilitySettingViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "AccessibilitySetting";

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> zoomLiveData = new MutableLiveData<>();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> talkbackLiveData = new MutableLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Float> fontSizeLiveData = new MutableLiveData<>();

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

    public static final Unit x(AccessibilitySettingViewModel accessibilitySettingViewModel, SettingResult settingResult) {
        f2b.o(accessibilitySettingViewModel.TAG, "Zoom setting value=" + settingResult.getValue() + " isError=" + settingResult.getIsError() + " isAbsent=" + settingResult.isAbsent());
        if (settingResult.getIsError() || settingResult.getValue() == null) {
            accessibilitySettingViewModel.zoomLiveData.postValue(Boolean.FALSE);
        } else {
            LiveData liveData = accessibilitySettingViewModel.zoomLiveData;
            Object value = settingResult.getValue();
            Intrinsics.checkNotNull(value);
            liveData.postValue(value);
        }
        return Unit.INSTANCE;
    }

    public static final Unit y(AccessibilitySettingViewModel accessibilitySettingViewModel, SettingResult settingResult) {
        f2b.o(accessibilitySettingViewModel.TAG, "TalkBack setting value=" + settingResult.getValue() + " isError=" + settingResult.getIsError() + " isAbsent=" + settingResult.isAbsent());
        if (settingResult.getIsError() || settingResult.getValue() == null) {
            accessibilitySettingViewModel.talkbackLiveData.postValue(Boolean.FALSE);
        } else {
            LiveData liveData = accessibilitySettingViewModel.talkbackLiveData;
            Object value = settingResult.getValue();
            Intrinsics.checkNotNull(value);
            liveData.postValue(value);
        }
        return Unit.INSTANCE;
    }

    public static final Unit z(AccessibilitySettingViewModel accessibilitySettingViewModel, SettingResult settingResult) {
        f2b.o(accessibilitySettingViewModel.TAG, "FontSize setting value=" + settingResult.getValue() + " isError=" + settingResult.getIsError() + " isAbsent=" + settingResult.isAbsent());
        if (settingResult.getIsError() || settingResult.getValue() == null) {
            accessibilitySettingViewModel.fontSizeLiveData.postValue(Float.valueOf(-1.0f));
        } else {
            LiveData liveData = accessibilitySettingViewModel.fontSizeLiveData;
            Object value = settingResult.getValue();
            Intrinsics.checkNotNull(value);
            liveData.postValue(value);
        }
        return Unit.INSTANCE;
    }

    public final float A(int index) {
        if (index == 0) {
            return 0.94f;
        }
        if (index == 2) {
            return 1.06f;
        }
        if (index == 3) {
            return 1.12f;
        }
        if (index != 4) {
            return index != 5 ? 1.0f : 1.24f;
        }
        return 1.18f;
    }

    public final void B(@NotNull String mac, float fontSize) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o(this.TAG, "Change font size=" + fontSize);
        Watch watchQ = WearOsHelper.a.q(mac);
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Float> SETTING_FONT_SCALE = DisplayApi.SETTING_FONT_SCALE;
            Intrinsics.checkNotNullExpressionValue(SETTING_FONT_SCALE, "SETTING_FONT_SCALE");
            watchSettingsModel.set(SETTING_FONT_SCALE, Float.valueOf(fontSize));
        }
    }

    public final void C(@NotNull String mac, boolean enable) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o(this.TAG, "Change talkback enable=" + enable);
        Watch watchQ = WearOsHelper.a.q(mac);
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Boolean> SETTING_TALKBACK_ENABLED = AccessibilityApi.SETTING_TALKBACK_ENABLED;
            Intrinsics.checkNotNullExpressionValue(SETTING_TALKBACK_ENABLED, "SETTING_TALKBACK_ENABLED");
            watchSettingsModel.set(SETTING_TALKBACK_ENABLED, Boolean.valueOf(enable));
        }
    }

    public final void D(@NotNull String mac, boolean enable) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        f2b.o(this.TAG, "Change zoom enable=" + enable);
        Watch watchQ = WearOsHelper.a.q(mac);
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Boolean> SETTING_MAGNIFICATION = AccessibilityApi.SETTING_MAGNIFICATION;
            Intrinsics.checkNotNullExpressionValue(SETTING_MAGNIFICATION, "SETTING_MAGNIFICATION");
            watchSettingsModel.set(SETTING_MAGNIFICATION, Boolean.valueOf(enable));
        }
    }

    public final int s(float fontSize) {
        if (fontSize == 0.94f) {
            return 0;
        }
        if (fontSize == 1.0f) {
            return 1;
        }
        if (fontSize == 1.06f) {
            return 2;
        }
        if (fontSize == 1.12f) {
            return 3;
        }
        if (fontSize == 1.18f) {
            return 4;
        }
        return fontSize == 1.24f ? 5 : 1;
    }

    @NotNull
    public final MutableLiveData<Float> t() {
        return this.fontSizeLiveData;
    }

    @NotNull
    public final MutableLiveData<Boolean> u() {
        return this.talkbackLiveData;
    }

    @NotNull
    public final MutableLiveData<Boolean> v() {
        return this.zoomLiveData;
    }

    public final void w(@NotNull String mac, @NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Watch watchQ = WearOsHelper.a.q(mac);
        if (watchQ != null) {
            WatchSettingsModel watchSettingsModel = watchQ.getSettingsModel().getWatchSettingsModel();
            WatchSpecificSetting<Boolean> SETTING_MAGNIFICATION = AccessibilityApi.SETTING_MAGNIFICATION;
            Intrinsics.checkNotNullExpressionValue(SETTING_MAGNIFICATION, "SETTING_MAGNIFICATION");
            watchSettingsModel.subscribeTo(SETTING_MAGNIFICATION).toLiveData().observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.nl
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AccessibilitySettingViewModel.x(this.i, (SettingResult) obj);
                }
            }));
            WatchSpecificSetting<Boolean> SETTING_TALKBACK_ENABLED = AccessibilityApi.SETTING_TALKBACK_ENABLED;
            Intrinsics.checkNotNullExpressionValue(SETTING_TALKBACK_ENABLED, "SETTING_TALKBACK_ENABLED");
            watchSettingsModel.subscribeTo(SETTING_TALKBACK_ENABLED).toLiveData().observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.ol
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AccessibilitySettingViewModel.y(this.i, (SettingResult) obj);
                }
            }));
            WatchSpecificSetting<Float> SETTING_FONT_SCALE = DisplayApi.SETTING_FONT_SCALE;
            Intrinsics.checkNotNullExpressionValue(SETTING_FONT_SCALE, "SETTING_FONT_SCALE");
            watchSettingsModel.subscribeTo(SETTING_FONT_SCALE).toLiveData().observe(lifecycleOwner, new a(new Function1() { // from class: com.oplus.aiunit.vision.pl
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AccessibilitySettingViewModel.z(this.i, (SettingResult) obj);
                }
            }));
        }
    }
}
