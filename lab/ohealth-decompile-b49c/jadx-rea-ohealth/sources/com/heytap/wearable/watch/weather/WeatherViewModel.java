package com.heytap.wearable.watch.weather;

import android.content.Intent;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.allawn.weather.common.vo.CityVO;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.wearable.watch.weather.WeatherViewModel;
import com.heytap.wearable.watch.weather.api.WeatherApiImpl;
import com.oplus.aiunit.vision.afp;
import com.oplus.aiunit.vision.ecp;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hep;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.nl0;
import com.oplus.weatherservicesdk.BaseCallBack;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\bJ\u001d\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\bJ\u001d\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\bJ\u001d\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\fJ\u0015\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0015J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010 R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040#8\u0006¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b*\u0010'R!\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00060#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010'R!\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b1\u0010'R!\u00105\u001a\b\u0012\u0004\u0012\u00020\u00060#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010-\u001a\u0004\b4\u0010'¨\u00066"}, d2 = {"Lcom/heytap/wearable/watch/weather/WeatherViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/String;)I", "tempUnit", "", "K", "(Ljava/lang/String;I)V", "x", DBIndicatorStat.UNIT, "I", "C", "L", CmcdData.STREAMING_FORMAT_SS, UserInfo.SEX_FEMALE, "N", "(Ljava/lang/String;)V", "v", "()Ljava/lang/String;", "name", "G", "cityName", ExifInterface.LONGITUDE_EAST, "(Ljava/lang/String;Ljava/lang/String;)V", "locationKey", "H", "z", "(Ljava/lang/String;)Ljava/lang/String;", "userKey", "w", "Landroidx/lifecycle/MutableLiveData;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroidx/lifecycle/MutableLiveData;", "B", "()Landroidx/lifecycle/MutableLiveData;", "tempUnitLiveData", "j", "u", "cityNameLiveData", "k", "Lkotlin/Lazy;", "y", "speedLiveData", CmcdData.STREAM_TYPE_LIVE, "D", "visibilityLiveData", CmcdData.OBJECT_TYPE_MANIFEST, "t", "airPressureLiveData", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class WeatherViewModel extends ViewModel {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<Integer> tempUnitLiveData = new MutableLiveData<>();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<String> cityNameLiveData = new MutableLiveData<>();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Lazy speedLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bfp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WeatherViewModel.M();
        }
    });

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final Lazy visibilityLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cfp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WeatherViewModel.O();
        }
    });

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Lazy airPressureLiveData = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dfp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WeatherViewModel.r();
        }
    });

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/heytap/wearable/watch/weather/WeatherViewModel$a", "Lcom/oplus/weatherservicesdk/BaseCallBack;", "", "Lcom/allawn/weather/common/vo/CityVO;", "cities", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "", "p0", "onFail", "(Ljava/lang/String;)V", "interconnection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements BaseCallBack<List<? extends CityVO>> {
        public final /* synthetic */ String b;

        public a(String str) {
            this.b = str;
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<? extends CityVO> cities) {
            f2b.o("HtWeather_WeatherViewModel", "loadLocationKey() cities size: " + (cities != null ? Integer.valueOf(cities.size()) : null));
            List<? extends CityVO> list = cities;
            if (list == null || list.isEmpty()) {
                return;
            }
            String locationKey = cities.get(0).getLocationKey();
            f2b.o("HtWeather_WeatherViewModel", "loadLocationKey() locationKey: " + locationKey);
            if (TextUtils.isEmpty(locationKey)) {
                return;
            }
            WeatherViewModel weatherViewModel = WeatherViewModel.this;
            Intrinsics.checkNotNull(locationKey);
            weatherViewModel.H(locationKey, this.b);
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        public void onFail(String p0) {
            f2b.g("HtWeather_WeatherViewModel", p0);
        }
    }

    public static final MutableLiveData M() {
        return new MutableLiveData();
    }

    public static final MutableLiveData O() {
        return new MutableLiveData();
    }

    public static final MutableLiveData r() {
        return new MutableLiveData();
    }

    public final int A(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        int iO = hnh.l().o(z(mac));
        if (iO != -1) {
            return iO;
        }
        if (!ecp.a(lo4.managerApi.getCurrActiveMac()).T0()) {
            hnh.l().z(z(mac), 0);
            return 0;
        }
        String strA = nl0.a(jf8.a());
        Intrinsics.checkNotNull(strA);
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String upperCase = strA.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (TextUtils.equals("US", upperCase)) {
            hnh.l().z(z(mac), 1);
            return 1;
        }
        hnh.l().z(z(mac), 0);
        return 0;
    }

    @NotNull
    public final MutableLiveData<Integer> B() {
        return this.tempUnitLiveData;
    }

    public final int C(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return hnh.l().p("band_weather_unit_visibility_" + mac, 0);
    }

    @NotNull
    public final MutableLiveData<Integer> D() {
        return (MutableLiveData) this.visibilityLiveData.getValue();
    }

    public final void E(@NotNull String cityName, @Nullable String mac) {
        Intrinsics.checkNotNullParameter(cityName, "cityName");
        new WeatherApiImpl().k0(cityName, new a(mac));
    }

    public final void F(@NotNull String mac, int unit) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        t().setValue(Integer.valueOf(unit));
        hnh.l().z("band_weather_unit_air_pressure_" + mac, unit);
        if (ecp.a(lo4.managerApi.getCurrActiveMac()).c1()) {
            hep.C().Y();
        }
    }

    public final void G(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.cityNameLiveData.setValue(name);
        String strT = hnh.l().t("user_ssoid");
        hnh hnhVarL = hnh.l();
        Intrinsics.checkNotNull(strT);
        hnhVarL.B(w(strT), name);
    }

    public final void H(@NotNull String locationKey, @Nullable String mac) {
        Intrinsics.checkNotNullParameter(locationKey, "locationKey");
        afp.q(locationKey);
        int iG = afp.g();
        if ((iG != 2 && iG != 3) || !lo4.managerApi.isConnected(mac)) {
            f2b.v("HtWeather_WeatherViewModel", "setDefaultCityName() disconnected, can't sync weather");
        } else {
            f2b.o("HtWeather_WeatherViewModel", "setDefaultCityName() ready to sync weather");
            LocalBroadcastManager.getInstance(jf8.a()).sendBroadcast(new Intent("com.op.smartwear.native.weather.RECEIVER"));
        }
    }

    public final void I(@NotNull String mac, int unit) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        y().setValue(Integer.valueOf(unit));
        hnh.l().z("band_weather_unit_speed_" + mac, unit);
        if (ecp.a(lo4.managerApi.getCurrActiveMac()).z0()) {
            hep.C().Y();
        }
    }

    public final void K(@NotNull String mac, int tempUnit) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        this.tempUnitLiveData.setValue(Integer.valueOf(tempUnit));
        hnh.l().z(z(mac), tempUnit);
        if (ecp.a(lo4.managerApi.getCurrActiveMac()).T0()) {
            hep.C().Y();
        }
    }

    public final void L(@NotNull String mac, int unit) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        D().setValue(Integer.valueOf(unit));
        hnh.l().z("band_weather_unit_visibility_" + mac, unit);
        if (ecp.a(lo4.managerApi.getCurrActiveMac()).g3()) {
            hep.C().Y();
        }
    }

    public final void N(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        t().setValue(Integer.valueOf(s(mac)));
        D().setValue(Integer.valueOf(C(mac)));
        y().setValue(Integer.valueOf(x(mac)));
        this.tempUnitLiveData.setValue(Integer.valueOf(A(mac)));
        this.cityNameLiveData.setValue(v());
    }

    public final int s(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return hnh.l().p("band_weather_unit_air_pressure_" + mac, 0);
    }

    @NotNull
    public final MutableLiveData<Integer> t() {
        return (MutableLiveData) this.airPressureLiveData.getValue();
    }

    @NotNull
    public final MutableLiveData<String> u() {
        return this.cityNameLiveData;
    }

    @NotNull
    public final String v() {
        String strT = hnh.l().t("user_ssoid");
        hnh hnhVarL = hnh.l();
        Intrinsics.checkNotNull(strT);
        String strT2 = hnhVarL.t(w(strT));
        Intrinsics.checkNotNullExpressionValue(strT2, "getString(...)");
        return strT2;
    }

    public final String w(String userKey) {
        return "KEY_DEFAULT_CITY_NAME" + userKey;
    }

    public final int x(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return hnh.l().p("band_weather_unit_speed_" + mac, 1);
    }

    @NotNull
    public final MutableLiveData<Integer> y() {
        return (MutableLiveData) this.speedLiveData.getValue();
    }

    public final String z(String mac) {
        return "band_weather_unit_" + mac;
    }
}
