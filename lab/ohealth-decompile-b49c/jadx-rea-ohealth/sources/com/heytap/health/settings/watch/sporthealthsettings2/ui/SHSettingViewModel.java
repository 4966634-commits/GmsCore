package com.heytap.health.settings.watch.sporthealthsettings2.ui;

import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.device.entity.DeviceParam;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.watch.sporthealthsettings.bean.DeviceSettings;
import com.heytap.health.settings.watch.sporthealthsettings2.SHSettingManager;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingMainAdapter;
import com.heytap.health.settings.watch.sporthealthsettings2.ui.SHSettingViewModel;
import com.oplus.aiunit.vision.apk;
import com.oplus.aiunit.vision.bbo;
import com.oplus.aiunit.vision.e43;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.f46;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nxa;
import com.oplus.aiunit.vision.r6i;
import com.oplus.aiunit.vision.ur5;
import com.oplus.aiunit.vision.uv5;
import com.oplus.aiunit.vision.z36;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u001b\u0010\u0015\u001a\u00020\b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0017¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0013¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u000b¢\u0006\u0004\b#\u0010\u001fJ\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0005J\u0017\u0010%\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u0013H\u0016¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u000b¢\u0006\u0004\b'\u0010\u001fJ%\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u00172\u0006\u0010 \u001a\u00020\u00132\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J%\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u00172\u0006\u0010 \u001a\u00020\u00132\u0006\u0010,\u001a\u00020\u000b¢\u0006\u0004\b-\u0010.J3\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u00172\u0006\u0010 \u001a\u00020\u00132\u0012\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u0002000/H\u0016¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\b¢\u0006\u0004\b4\u0010\u0005J\u0015\u00106\u001a\u00020(2\u0006\u00105\u001a\u00020(¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\bH\u0014¢\u0006\u0004\b8\u0010\u0005R\u0014\u0010;\u001a\u0002008\u0002X\u0082D¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010=R\u001d\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00130\u00178\u0006¢\u0006\f\n\u0004\b%\u0010?\u001a\u0004\b@\u0010\u0019R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010?R$\u0010I\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010\nR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020J0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010?R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010M¨\u0006N"}, d2 = {"Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "Lcom/oplus/aiunit/vision/r6i;", "Lcom/oplus/aiunit/vision/nxa;", "<init>", "()V", "Lcom/heytap/health/device/entity/DeviceParam;", "param", "", "z", "(Lcom/heytap/health/device/entity/DeviceParam;)V", "", "onlyStepAndCalorie", "", "Lcom/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingMainAdapter$d;", "x", "(Z)Ljava/util/List;", ExifInterface.LONGITUDE_EAST, "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "items", UserInfo.SEX_FEMALE, "(Ljava/util/Collection;)V", "Landroidx/lifecycle/MutableLiveData;", "y", "()Landroidx/lifecycle/MutableLiveData;", "w", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;", "v", "()Lcom/heytap/health/settings/watch/sporthealthsettings/bean/DeviceSettings;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Z", "item", "C", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;)Z", "B", "k", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;)V", "D", "", "value", TtmlNode.TAG_P, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;I)Landroidx/lifecycle/MutableLiveData;", XmlReader.VALUE_ENABLE, CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Z)Landroidx/lifecycle/MutableLiveData;", "", "", "data", "r", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/util/Map;)Landroidx/lifecycle/MutableLiveData;", "G", "errorCode", "t", "(I)I", "onCleared", "j", "Ljava/lang/String;", "TAG", "Lcom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager;", "Lcom/heytap/health/settings/watch/sporthealthsettings2/SHSettingManager;", "settingManager", "Landroidx/lifecycle/MutableLiveData;", "getLoadSettingResult", "loadSettingResult", CmcdData.OBJECT_TYPE_MANIFEST, "loadAllState", "n", "Lcom/heytap/health/device/entity/DeviceParam;", "getDeviceParam", "()Lcom/heytap/health/device/entity/DeviceParam;", "setDeviceParam", "deviceParam", "", "o", "appInstallBean", "Z", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public class SHSettingViewModel extends BaseViewModel implements r6i, nxa {

    /* renamed from: k, reason: from kotlin metadata */
    public SHSettingManager settingManager;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public DeviceParam deviceParam;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean onlyStepAndCalorie;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "SHS-SHSettingViewModel";

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<SportHealthSetting> loadSettingResult = new MutableLiveData<>();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Boolean> loadAllState = new MutableLiveData<>();

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Object> appInstallBean = new MutableLiveData<>();

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/settings/watch/sporthealthsettings2/ui/SHSettingViewModel$a", "Lcom/oplus/aiunit/vision/e43;", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "settingType", "", "resultCode", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;I)V", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements e43 {
        public final /* synthetic */ MutableLiveData<Integer> a;

        public a(MutableLiveData<Integer> mutableLiveData) {
            this.a = mutableLiveData;
        }

        @Override // com.oplus.aiunit.vision.e43
        public void a(SportHealthSetting settingType, int resultCode) {
            Intrinsics.checkNotNullParameter(settingType, "settingType");
            this.a.postValue(Integer.valueOf(resultCode));
        }
    }

    public static final boolean u(uv5 applyInfo) {
        Intrinsics.checkNotNullParameter(applyInfo, "$this$applyInfo");
        return applyInfo.F7();
    }

    public final boolean A() {
        SHSettingManager sHSettingManager = this.settingManager;
        if (sHSettingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingManager");
            sHSettingManager = null;
        }
        return sHSettingManager.y();
    }

    public final boolean B() {
        DeviceParam deviceParam = this.deviceParam;
        return z36.a(deviceParam != null ? deviceParam.deviceModel : null).D2();
    }

    public final boolean C(@NotNull SportHealthSetting item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return (!D() || item == SportHealthSetting.ACTIVITY_COMPLETE_NOTIFY_ENABLE || item == SportHealthSetting.ACTIVITY_PRAISE_NOTIFY_ENABLE || item == SportHealthSetting.HEALTH_DAILY_REPORT_ENABLE || item == SportHealthSetting.HEALTH_WEEK_REPORT_ENABLE || SHSettingManager.INSTANCE.c(item) || B()) ? false : true;
    }

    public final boolean D() {
        return lo4.managerApi.isStubModule();
    }

    public void E() {
        SHSettingManager sHSettingManager = this.settingManager;
        SHSettingManager sHSettingManager2 = null;
        if (sHSettingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingManager");
            sHSettingManager = null;
        }
        sHSettingManager.m(this);
        SHSettingManager sHSettingManager3 = this.settingManager;
        if (sHSettingManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingManager");
            sHSettingManager3 = null;
        }
        sHSettingManager3.n(this);
        SHSettingManager sHSettingManager4 = this.settingManager;
        if (sHSettingManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingManager");
        } else {
            sHSettingManager2 = sHSettingManager4;
        }
        sHSettingManager2.A();
    }

    public final void F(@NotNull Collection<? extends SportHealthSetting> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        SHSettingManager sHSettingManager = this.settingManager;
        SHSettingManager sHSettingManager2 = null;
        if (sHSettingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingManager");
            sHSettingManager = null;
        }
        sHSettingManager.n(this);
        SHSettingManager sHSettingManager3 = this.settingManager;
        if (sHSettingManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingManager");
            sHSettingManager3 = null;
        }
        sHSettingManager3.m(this);
        SHSettingManager sHSettingManager4 = this.settingManager;
        if (sHSettingManager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingManager");
        } else {
            sHSettingManager2 = sHSettingManager4;
        }
        sHSettingManager2.C(items);
    }

    public final void G() {
        SHSettingManager.INSTANCE.d();
    }

    @Override // com.oplus.aiunit.vision.nxa
    public void k() {
        f2b.o(this.TAG, "onAllSettingLoadComplete");
        this.loadAllState.postValue(Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.r6i
    public void l(@NotNull SportHealthSetting item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.loadSettingResult.postValue(item);
    }

    @Override // com.heytap.health.base.base.BaseViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        SHSettingManager sHSettingManager = this.settingManager;
        SHSettingManager sHSettingManager2 = null;
        if (sHSettingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingManager");
            sHSettingManager = null;
        }
        sHSettingManager.H(this);
        SHSettingManager sHSettingManager3 = this.settingManager;
        if (sHSettingManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingManager");
        } else {
            sHSettingManager2 = sHSettingManager3;
        }
        sHSettingManager2.G(this);
    }

    @NotNull
    public final MutableLiveData<Integer> p(@NotNull SportHealthSetting item, int value) {
        Intrinsics.checkNotNullParameter(item, "item");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(item, bbo.s(value));
        return r(item, linkedHashMap);
    }

    @NotNull
    public MutableLiveData<Integer> r(@NotNull SportHealthSetting item, @NotNull Map<SportHealthSetting, String> data) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(data, "data");
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        if (C(item)) {
            f2b.g(this.TAG, "Device in power save mode, change setting fail");
            mutableLiveData.postValue(3);
            return mutableLiveData;
        }
        SHSettingManager sHSettingManager = this.settingManager;
        if (sHSettingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingManager");
            sHSettingManager = null;
        }
        sHSettingManager.p(item, data, new a(mutableLiveData));
        return mutableLiveData;
    }

    @NotNull
    public final MutableLiveData<Integer> s(@NotNull SportHealthSetting item, boolean enable) {
        Intrinsics.checkNotNullParameter(item, "item");
        HashMap map = new HashMap();
        map.put(item, bbo.h(enable));
        return r(item, map);
    }

    public final int t(int errorCode) {
        int iC;
        if (errorCode == 2) {
            return R$string.settings_device_network_disconnect;
        }
        DeviceParam deviceParam = this.deviceParam;
        Intrinsics.checkNotNull(deviceParam);
        return (((Boolean) ur5.d(deviceParam.deviceMac).a(new Function1() { // from class: com.oplus.aiunit.vision.omh
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(SHSettingViewModel.u((uv5) obj));
            }
        })).booleanValue() || (iC = f46.a(lo4.managerApi.getCurrentConnectId()).C(true)) == -1) ? com.heytap.health.base.R$string.lib_base_device_disconnected_retry_later : iC;
    }

    @NotNull
    public final DeviceSettings v() {
        SHSettingManager sHSettingManager = this.settingManager;
        if (sHSettingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("settingManager");
            sHSettingManager = null;
        }
        return sHSettingManager.getDeviceSettings();
    }

    @NotNull
    public final MutableLiveData<Boolean> w() {
        return this.loadAllState;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<SHSettingMainAdapter.d> x(boolean onlyStepAndCalorie) {
        String mac;
        this.onlyStepAndCalorie = onlyStepAndCalorie;
        DeviceParam deviceParam = this.deviceParam;
        if (deviceParam != null) {
            Intrinsics.checkNotNull(deviceParam);
            if (TextUtils.isEmpty(deviceParam.deviceMac)) {
                UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
                mac = userDeviceInfoH != null ? userDeviceInfoH.getMac() : null;
            } else {
                DeviceParam deviceParam2 = this.deviceParam;
                Intrinsics.checkNotNull(deviceParam2);
                mac = deviceParam2.deviceMac;
            }
        }
        return apk.a(mac).F3(onlyStepAndCalorie);
    }

    @NotNull
    public final MutableLiveData<SportHealthSetting> y() {
        return this.loadSettingResult;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(@Nullable DeviceParam param) {
        String deviceMac;
        String deviceModel;
        this.deviceParam = param;
        if (param != null) {
            Intrinsics.checkNotNull(param);
            if (TextUtils.isEmpty(param.deviceMac)) {
                UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
                if (userDeviceInfoH != null) {
                    String mac = userDeviceInfoH.getMac();
                    Intrinsics.checkNotNullExpressionValue(mac, "getMac(...)");
                    String model = userDeviceInfoH.getModel();
                    Intrinsics.checkNotNullExpressionValue(model, "getModel(...)");
                    deviceModel = model;
                    deviceMac = mac;
                } else {
                    deviceMac = "";
                    deviceModel = "";
                }
            } else {
                DeviceParam deviceParam = this.deviceParam;
                Intrinsics.checkNotNull(deviceParam);
                deviceMac = deviceParam.deviceMac;
                Intrinsics.checkNotNullExpressionValue(deviceMac, "deviceMac");
                DeviceParam deviceParam2 = this.deviceParam;
                Intrinsics.checkNotNull(deviceParam2);
                deviceModel = deviceParam2.deviceModel;
                Intrinsics.checkNotNullExpressionValue(deviceModel, "deviceModel");
            }
        }
        this.settingManager = SHSettingManager.INSTANCE.b(deviceMac, deviceModel);
    }
}
