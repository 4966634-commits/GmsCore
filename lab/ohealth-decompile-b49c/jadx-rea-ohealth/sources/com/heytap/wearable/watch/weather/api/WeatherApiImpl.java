package com.heytap.wearable.watch.weather.api;

import android.annotation.SuppressLint;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.PeriodicWorkRequest;
import com.allawn.weather.common.vo.CityVO;
import com.allawn.weather.common.vo.WeatherSummaryVO;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.databaseengineservice.db.table.healtharchives.DBIndicatorStat;
import com.heytap.health.base.oplus.RegionUtils;
import com.heytap.health.devicemanager.api.R$string;
import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.network.core.WeatherBaseResponse;
import com.heytap.health.sport.location.ILocationSource;
import com.heytap.health.sport.location.amap.LocationSource;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.wearable.watch.weather.WeatherDataClientWrap;
import com.heytap.wearable.watch.weather.api.WeatherApiImpl;
import com.heytap.wearable.watch.weather.bean.CityInfoJson;
import com.heytap.wearable.watch.weather.bean.DailyWeatherForecastDetail;
import com.heytap.wearable.watch.weather.bean.DailyWeatherForecastDetailItem;
import com.heytap.wearable.watch.weather.bean.UltraVioleBean;
import com.heytap.wearable.watch.weather.bean.UltraVioleData;
import com.heytap.wearable.watch.weather.bean.UltraVioleResponseData;
import com.heytap.wearable.watch.weather.bean.UltravioletItem;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.afp;
import com.oplus.aiunit.vision.bh0;
import com.oplus.aiunit.vision.cdp;
import com.oplus.aiunit.vision.f1h;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.g98;
import com.oplus.aiunit.vision.gcp;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.hep;
import com.oplus.aiunit.vision.hnh;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k3h;
import com.oplus.aiunit.vision.lki;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.nl0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.rs9;
import com.oplus.aiunit.vision.udd;
import com.oplus.aiunit.vision.v2i;
import com.oplus.servicesdk.WeatherRequest;
import com.oplus.weatherservicesdk.BaseCallBack;
import com.oplus.weatherservicesdk.model.WatchAttendCity;
import com.oplus.weatherservicesdk.service.WeatherBaseDataTask;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* loaded from: classes7.dex */
public class WeatherApiImpl implements gcp {
    public static long i;
    public static UltraVioleBean j;
    public static volatile RegionUtils.AccountRegion l;
    public static volatile boolean m;
    public static volatile long n;
    public final int a = 200;
    public final CopyOnWriteArrayList<rs9<Location>> b = new CopyOnWriteArrayList<>();
    public LocationListener c = null;
    public rs9<Location> d = null;
    public LocationManager e = null;
    public ILocationSource f;
    public io.reactivex.rxjava3.disposables.a g;
    public static final Object h = new Object();
    public static final Object k = new Object();

    public class a implements rs9<Location> {
        public final /* synthetic */ rs9 a;

        public a(rs9 rs9Var) {
            this.a = rs9Var;
        }

        @Override // com.oplus.aiunit.vision.rs9
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Location location) {
            WeatherApiImpl.this.o0(this);
            WeatherApiImpl weatherApiImpl = WeatherApiImpl.this;
            weatherApiImpl.n0(weatherApiImpl.c);
            if (!WeatherApiImpl.this.H(this.a)) {
                f2b.o("HtWeather_WeatherApiImpl", "will abandon this gms location");
                return;
            }
            f2b.o("HtWeather_WeatherApiImpl", "will use this gms location");
            this.a.a(location);
            WeatherApiImpl.this.g0(this.a);
        }
    }

    public class b implements LocationListener {
        public final /* synthetic */ rs9 a;

        public b(rs9 rs9Var) {
            this.a = rs9Var;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(@NonNull Location location) {
            WeatherApiImpl weatherApiImpl = WeatherApiImpl.this;
            weatherApiImpl.o0(weatherApiImpl.d);
            if (!WeatherApiImpl.this.H(this.a)) {
                f2b.o("HtWeather_WeatherApiImpl", "will abandon this android location, provider: " + location.getProvider());
                return;
            }
            f2b.o("HtWeather_WeatherApiImpl", "will use this android location, provider: " + location.getProvider());
            this.a.a(location);
            WeatherApiImpl.this.g0(this.a);
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(@NonNull String str) {
            f2b.o("HtWeather_WeatherApiImpl", "onProviderDisabled() provider: " + str);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(@NonNull String str) {
            f2b.o("HtWeather_WeatherApiImpl", "onProviderEnabled() provider: " + str);
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
            f2b.o("HtWeather_WeatherApiImpl", "onStatusChanged() status: " + i);
        }
    }

    public class c implements BaseCallBack<Integer> {
        public final /* synthetic */ long a;

        public c(long j) {
            this.a = j;
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Integer num) {
            f2b.o("HtWeather_WeatherApiImpl", "sendCities2WeatherService() mModifyAttendCityCallBack, insert record count = " + num);
            hep.C().Z(this.a + 1);
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        public void onFail(String str) {
            f2b.c("HtWeather_WeatherApiImpl", "sendCities2WeatherService() mModifyAttendCityCallBack, insert fail, message = " + str);
        }
    }

    public class d implements BaseCallBack<List<WatchAttendCity>> {
        public final /* synthetic */ BaseCallBack a;

        public d(BaseCallBack baseCallBack) {
            this.a = baseCallBack;
        }

        public final /* synthetic */ Unit c(WatchAttendCity watchAttendCity, List list, BaseCallBack baseCallBack, int i, CityInfoJson cityInfoJson) {
            if (watchAttendCity.cityCode.equals(cityInfoJson.getLocationKey())) {
                f2b.o("HtWeather_WeatherApiImpl", "[onSuccess] --> same location");
                WeatherDataClientWrap.a.e(list, baseCallBack);
                return null;
            }
            try {
                List<WatchAttendCity> listK = WeatherApiImpl.K(list);
                listK.get(i).cityCode = cityInfoJson.getLocationKey();
                WeatherApiImpl.this.e(listK, hep.o + 1);
                return null;
            } catch (Exception e) {
                f2b.g("HtWeather_WeatherApiImpl", "[onSuccess] --> " + e.getMessage());
                return null;
            }
        }

        public final /* synthetic */ void d(final List list, final BaseCallBack baseCallBack, final WatchAttendCity watchAttendCity, final int i, Location location) {
            if (location != null) {
                WeatherDataClientWrap.a.c(location.getLatitude(), location.getLongitude(), new Function1() { // from class: com.oplus.aiunit.vision.ycp
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return this.i.c(watchAttendCity, list, baseCallBack, i, (CityInfoJson) obj);
                    }
                });
            } else {
                f2b.o("HtWeather_WeatherApiImpl", "[onSuccess] --> location fail");
                WeatherDataClientWrap.a.e(list, baseCallBack);
            }
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void onSuccess(final List<WatchAttendCity> list) {
            final int i;
            if (list == null || list.isEmpty()) {
                WeatherApiImpl.this.O(this.a);
                return;
            }
            if (System.currentTimeMillis() - hep.p < PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS) {
                f2b.o("HtWeather_WeatherApiImpl", "[onSuccess] --> duration less than 15min");
                WeatherDataClientWrap.a.e(list, this.a);
                return;
            }
            hep.p = System.currentTimeMillis();
            boolean z = false;
            int i2 = 0;
            while (true) {
                if (i2 >= list.size()) {
                    i = 0;
                    break;
                } else {
                    if (list.get(i2).isLocalCity == 1) {
                        i = i2;
                        z = true;
                        break;
                    }
                    i2++;
                }
            }
            if (!z) {
                WeatherDataClientWrap.a.e(list, this.a);
                return;
            }
            final WatchAttendCity watchAttendCity = list.get(i);
            WeatherApiImpl weatherApiImpl = WeatherApiImpl.this;
            final BaseCallBack baseCallBack = this.a;
            weatherApiImpl.d(new rs9() { // from class: com.oplus.aiunit.vision.xcp
                @Override // com.oplus.aiunit.vision.rs9
                public final void a(Object obj) {
                    this.a.d(list, baseCallBack, watchAttendCity, i, (Location) obj);
                }
            });
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        public void onFail(String str) {
            f2b.v("HtWeather_WeatherApiImpl", "getCityWeatherForSync() mSyncCallBack, message = " + str);
        }
    }

    public WeatherApiImpl() {
        q0();
    }

    @Nullable
    public static UltraVioleBean I(@Nullable UltraVioleBean ultraVioleBean) {
        ArrayList arrayList = null;
        if (ultraVioleBean == null) {
            return null;
        }
        if (ultraVioleBean.hourlyWeatherForecastDetailList != null) {
            arrayList = new ArrayList();
            Iterator<UltravioletItem> it = ultraVioleBean.hourlyWeatherForecastDetailList.iterator();
            while (it.hasNext()) {
                arrayList.add(J(it.next()));
            }
        }
        return new UltraVioleBean(ultraVioleBean.forecastTime, ultraVioleBean.expireTime, arrayList, ultraVioleBean.sunriseTime, ultraVioleBean.sunsetTime);
    }

    @Nullable
    public static UltravioletItem J(@Nullable UltravioletItem ultravioletItem) {
        if (ultravioletItem == null) {
            return null;
        }
        UltravioletItem ultravioletItem2 = new UltravioletItem();
        ultravioletItem2.hourth = ultravioletItem.hourth;
        ultravioletItem2.time = ultravioletItem.time;
        ultravioletItem2.weatherCode = ultravioletItem.weatherCode;
        ultravioletItem2.darkWeatherIcon = ultravioletItem.darkWeatherIcon;
        ultravioletItem2.weatherIcon = ultravioletItem.weatherIcon;
        ultravioletItem2.weatherDesc = ultravioletItem.weatherDesc;
        ultravioletItem2.temp = ultravioletItem.temp;
        ultravioletItem2.rainProbability = ultravioletItem.rainProbability;
        ultravioletItem2.uvIndex = ultravioletItem.uvIndex;
        return ultravioletItem2;
    }

    public static List<WatchAttendCity> K(List<WatchAttendCity> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (int i2 = 0; i2 < list.size(); i2++) {
            WatchAttendCity watchAttendCity = new WatchAttendCity();
            WatchAttendCity watchAttendCity2 = list.get(i2);
            watchAttendCity.cityCode = watchAttendCity2.cityCode;
            watchAttendCity.cityName = watchAttendCity2.cityName;
            watchAttendCity.cityNameEn = watchAttendCity2.cityNameEn;
            watchAttendCity.countryEn = watchAttendCity2.countryEn;
            watchAttendCity.provinceCn = watchAttendCity2.provinceCn;
            watchAttendCity.provinceEn = watchAttendCity2.provinceEn;
            watchAttendCity.parentCityCode = watchAttendCity2.parentCityCode;
            watchAttendCity.timeZone = watchAttendCity2.timeZone;
            watchAttendCity.isLocalCity = watchAttendCity2.isLocalCity;
            watchAttendCity.sort = watchAttendCity2.sort;
            arrayList.add(watchAttendCity);
        }
        return arrayList;
    }

    public static double M(double d2) {
        if (l == null) {
            q0();
        }
        double d3 = (l == null || l == RegionUtils.AccountRegion.US) ? 100.0d : 1000.0d;
        return Math.rint(d2 * d3) / d3;
    }

    @Nullable
    public static UltraVioleBean N() {
        synchronized (h) {
            try {
                if (!X() || !U(j)) {
                    return null;
                }
                return I(j);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean U(UltraVioleBean ultraVioleBean) {
        List<UltravioletItem> list;
        if (ultraVioleBean != null && (list = ultraVioleBean.hourlyWeatherForecastDetailList) != null && !list.isEmpty()) {
            for (UltravioletItem ultravioletItem : ultraVioleBean.hourlyWeatherForecastDetailList) {
                if (ultravioletItem != null && ultravioletItem.uvIndex != null) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean X() {
        return i != 0 && SystemClock.elapsedRealtime() - i < 5400000;
    }

    public static /* synthetic */ void i(Boolean bool) {
    }

    public static /* synthetic */ Boolean m() {
        try {
            l = nl0.b(jf8.a());
        } finally {
            try {
                return Boolean.TRUE;
            } finally {
            }
        }
        return Boolean.TRUE;
    }

    public static /* synthetic */ void n(a04 a04Var, a04 a04Var2, BaseResponse baseResponse) throws Throwable {
        if (baseResponse == null || !baseResponse.isSuccess() || baseResponse.getBody() == null) {
            a04Var2.accept(new IllegalStateException("request ultra violet failed"));
        } else {
            a04Var.accept((UltraVioleResponseData) baseResponse.getBody());
        }
    }

    public static /* synthetic */ void p(BaseCallBack baseCallBack, WeatherBaseResponse weatherBaseResponse) {
        List<CityVO> citySearchList = weatherBaseResponse.getCitySearchList();
        if (citySearchList == null || citySearchList.isEmpty()) {
            baseCallBack.onFail("no city found");
        } else {
            baseCallBack.onSuccess(citySearchList);
        }
    }

    @SuppressLint({"CheckResult"})
    public static void q0() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (l != null || m || jElapsedRealtime - n < 300000) {
            return;
        }
        synchronized (k) {
            if (l == null && !m && jElapsedRealtime - n >= 300000) {
                m = true;
                try {
                    lki.q(new Callable() { // from class: com.oplus.aiunit.vision.icp
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return WeatherApiImpl.m();
                        }
                    }).y(mqh.d()).b(new a04() { // from class: com.oplus.aiunit.vision.ocp
                        @Override // com.oplus.aiunit.vision.a04
                        public final void accept(Object obj) {
                            WeatherApiImpl.i((Boolean) obj);
                        }
                    }, new a04() { // from class: com.oplus.aiunit.vision.pcp
                        @Override // com.oplus.aiunit.vision.a04
                        public final void accept(Object obj) {
                            WeatherApiImpl.v((Throwable) obj);
                        }
                    });
                } catch (Throwable th) {
                    n = SystemClock.elapsedRealtime();
                    m = false;
                    f2b.v("HtWeather_WeatherApiImpl", "warmUpAccountRegion schedule error: " + th);
                }
            }
        }
    }

    public static /* synthetic */ void u(BaseCallBack baseCallBack, WeatherBaseResponse weatherBaseResponse) {
        WeatherSummaryVO weatherSummaryVO = weatherBaseResponse.getWeatherSummaryVO();
        CityVO cityVO = weatherBaseResponse.getCityVO();
        ArrayList arrayList = new ArrayList();
        arrayList.add(cdp.s(cityVO, weatherSummaryVO));
        baseCallBack.onSuccess(arrayList);
    }

    public static /* synthetic */ void v(Throwable th) {
        if (l == null) {
            n = SystemClock.elapsedRealtime();
        }
        m = false;
        f2b.v("HtWeather_WeatherApiImpl", "warmUpAccountRegion error: " + th);
    }

    public final void E(rs9<Location> rs9Var) {
        this.b.add(rs9Var);
    }

    public final void F(UltraVioleBean ultraVioleBean) {
        List<UltravioletItem> list;
        String strU;
        if (ultraVioleBean == null || (list = ultraVioleBean.hourlyWeatherForecastDetailList) == null || list.isEmpty()) {
            return;
        }
        try {
            hnh hnhVarM = hnh.m("weather_debug_pref");
            if (hnhVarM.h("is_uv_debug_open", false) && (strU = hnhVarM.u("uv_values", "")) != null && !strU.isEmpty()) {
                String[] strArrSplit = strU.split(Consistents.CONTACT_DOS);
                ArrayList arrayList = new ArrayList();
                for (String str : strArrSplit) {
                    try {
                        arrayList.add(Integer.valueOf(Integer.parseInt(str.trim())));
                    } catch (Exception unused) {
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                List<UltravioletItem> list2 = ultraVioleBean.hourlyWeatherForecastDetailList;
                int iMin = Math.min(Math.min(arrayList.size(), list2.size()), 8);
                for (int i2 = 0; i2 < iMin; i2++) {
                    list2.get(i2).uvIndex = (Integer) arrayList.get(i2);
                }
                f2b.o("HtWeather_WeatherApiImpl", "applyDebugUvData: replaced " + iMin + " items");
            }
        } catch (Exception e) {
            f2b.g("HtWeather_WeatherApiImpl", "applyDebugUvData error: " + e);
        }
    }

    public final void G(rs9<Location> rs9Var) {
        g0(rs9Var);
        this.c = null;
        this.d = null;
    }

    public final boolean H(rs9<Location> rs9Var) {
        return this.b.contains(rs9Var);
    }

    public final UltravioletItem L(UltravioletItem ultravioletItem) {
        ultravioletItem.time = System.currentTimeMillis() / 1000;
        ultravioletItem.hourth = Q();
        return ultravioletItem;
    }

    public final void O(final BaseCallBack<List<WatchAttendCity>> baseCallBack) {
        d(new rs9() { // from class: com.oplus.aiunit.vision.jcp
            @Override // com.oplus.aiunit.vision.rs9
            public final void a(Object obj) {
                this.a.Y(baseCallBack, (Location) obj);
            }
        });
    }

    public final void P(BaseCallBack<List<WatchAttendCity>> baseCallBack) {
        j0("getWatchCityList", null, new TypeToken<List<WatchAttendCity>>() { // from class: com.heytap.wearable.watch.weather.api.WeatherApiImpl.6
        }.getType(), new d(baseCallBack));
    }

    public final int Q() {
        return Calendar.getInstance().get(11);
    }

    public final void R(final rs9<Location> rs9Var, boolean z) {
        f2b.o("HtWeather_WeatherApiImpl", "getLocation() foregroundOnly=" + z);
        if (!(z ? afp.b() : afp.a())) {
            rs9Var.a(null);
            return;
        }
        Location locationP0 = p0();
        if (locationP0 != null) {
            f2b.c("HtWeather_WeatherApiImpl", "getLocation() use recent last known location");
            rs9Var.a(locationP0);
        } else {
            E(rs9Var);
            m0(rs9Var);
            l0(rs9Var);
            lki.B(10, TimeUnit.SECONDS).w(new a04() { // from class: com.oplus.aiunit.vision.wcp
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.Z(rs9Var, (Long) obj);
                }
            });
        }
    }

    public final Map<String, Object> S(String str, boolean z) {
        HashMap map = new HashMap();
        map.put("language", str);
        map.put("version", "1.0");
        map.put("dataType", z ? "0,1,2,3" : "0,1");
        return map;
    }

    public final Map<String, Object> T(String str, boolean z, String str2, String str3) {
        Map<String, Object> mapS = S(str, z);
        if (str3 != null) {
            mapS.put("longitude", Double.valueOf(M(Double.parseDouble(str3))));
        }
        if (str2 != null) {
            mapS.put("latitude", Double.valueOf(M(Double.parseDouble(str2))));
        }
        return mapS;
    }

    public final void V() {
        if (this.e == null) {
            this.e = (LocationManager) jf8.a().getSystemService("location");
        }
    }

    public final void W() {
        if (this.f == null) {
            LocationSource locationSource = new LocationSource(jf8.a());
            this.f = locationSource;
            locationSource.h(false);
            this.f.setPriority(102);
        }
    }

    public final /* synthetic */ void Y(final BaseCallBack baseCallBack, Location location) {
        if (location == null) {
            baseCallBack.onFail("failed to locate");
            return;
        }
        h0(T(afp.i(), false, String.valueOf(location.getLatitude()), String.valueOf(location.getLongitude())), new a04() { // from class: com.oplus.aiunit.vision.mcp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                WeatherApiImpl.u(baseCallBack, (WeatherBaseResponse) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.ncp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                f2b.o("HtWeather_WeatherApiImpl", "[getCitiesFromServer] --> " + ((Throwable) obj).getMessage());
            }
        });
    }

    public final /* synthetic */ void Z(rs9 rs9Var, Long l2) throws Throwable {
        if (H(rs9Var)) {
            Location locationP0 = p0();
            if (locationP0 != null) {
                f2b.c("HtWeather_WeatherApiImpl", "getLocation() timeout, use last known location");
                rs9Var.a(locationP0);
                G(rs9Var);
            } else {
                f2b.o("HtWeather_WeatherApiImpl", "getLocation() stop location because of timeout");
                rs9Var.a(null);
                n0(this.c);
                o0(this.d);
                G(rs9Var);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.gcp
    public void a(boolean z, BaseCallBack<List<WatchAttendCity>> baseCallBack) {
        if (!z) {
            f2b.c("HtWeather_WeatherApiImpl", "getCitiesFromServer");
            O(baseCallBack);
        } else if (!bh0.c("com.coloros.weather.service", jf8.a().getString(R$string.settings_weather), true)) {
            baseCallBack.onFail("weather service is not enable");
        } else {
            f2b.c("HtWeather_WeatherApiImpl", "getCitiesFromWeatherService");
            P(baseCallBack);
        }
    }

    public final /* synthetic */ void a0(UltraVioleBean ultraVioleBean, BaseCallBack baseCallBack, UltraVioleResponseData ultraVioleResponseData) throws Throwable {
        DailyWeatherForecastDetailItem next;
        DailyWeatherForecastDetail dailyWeatherForecastDetail;
        List<DailyWeatherForecastDetailItem> list;
        synchronized (h) {
            i = SystemClock.elapsedRealtime();
        }
        UltraVioleData ultraVioleData = ultraVioleResponseData == null ? null : ultraVioleResponseData.hourlyForeCast;
        long jB = h55.b();
        if (ultraVioleResponseData == null || (dailyWeatherForecastDetail = ultraVioleResponseData.dailyForecast) == null || (list = dailyWeatherForecastDetail.dailyWeatherForecastDetailList) == null) {
            next = null;
        } else {
            Iterator<DailyWeatherForecastDetailItem> it = list.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next != null && next.time == jB) {
                    break;
                }
            }
            next = null;
        }
        f2b.o("HtWeather_WeatherApiImpl", "getUltraVioleData: todayTs " + jB + ", dailyForecastItem " + next);
        UltraVioleBean ultraVioleBean2 = new UltraVioleBean(ultraVioleData == null ? 0L : ultraVioleData.forecastTime, ultraVioleData == null ? 0L : ultraVioleData.expireTime, f0(ultraVioleData == null ? null : ultraVioleData.hourlyWeatherForecastDetailList, ultraVioleResponseData != null ? ultraVioleResponseData.realTimeData : null), next == null ? 0L : next.sunriseTime, next != null ? next.sunsetTime : 0L);
        if (U(ultraVioleBean2)) {
            synchronized (h) {
                j = ultraVioleBean2;
            }
            UltraVioleBean ultraVioleBeanI = I(ultraVioleBean2);
            F(ultraVioleBeanI);
            baseCallBack.onSuccess(ultraVioleBeanI);
            return;
        }
        f2b.v("HtWeather_WeatherApiImpl", "getUltraVioleData: invalid uv list");
        if (ultraVioleBean == null) {
            baseCallBack.onSuccess(new UltraVioleBean());
        } else {
            F(ultraVioleBean);
            baseCallBack.onSuccess(ultraVioleBean);
        }
    }

    @Override // com.oplus.aiunit.vision.gcp
    public void b(String str, a04<WeatherBaseResponse> a04Var, a04<Throwable> a04Var2) {
        f2b.o("HtWeather_WeatherApiImpl", "getWeatherDetail() for locationKey");
        Map<String, Object> mapS = S(afp.i(), true);
        mapS.put("locationKey", str);
        mapS.put(DBIndicatorStat.UNIT, cdp.x().b());
        h0(mapS, a04Var, a04Var2);
    }

    public final /* synthetic */ void b0(UltraVioleBean ultraVioleBean, BaseCallBack baseCallBack, Throwable th) throws Throwable {
        f2b.v("HtWeather_WeatherApiImpl", "getUltraVioleData: error " + th);
        if (ultraVioleBean == null) {
            baseCallBack.onSuccess(new UltraVioleBean());
        } else {
            F(ultraVioleBean);
            baseCallBack.onSuccess(ultraVioleBean);
        }
    }

    @Override // com.oplus.aiunit.vision.gcp
    public void c(BaseCallBack<Long> baseCallBack) {
        f2b.o("HtWeather_WeatherApiImpl", "getDataModifyTime()");
        j0("getAttendCitiesLastModifyTime", null, new TypeToken<Long>() { // from class: com.heytap.wearable.watch.weather.api.WeatherApiImpl.5
        }.getType(), baseCallBack);
    }

    public final /* synthetic */ void c0(final UltraVioleBean ultraVioleBean, final BaseCallBack baseCallBack, Location location) {
        if (location != null) {
            HashMap map = new HashMap();
            map.put("language", afp.i());
            map.put("latitude", Double.valueOf(M(location.getLatitude())));
            map.put("longitude", Double.valueOf(M(location.getLongitude())));
            i0(map, new a04() { // from class: com.oplus.aiunit.vision.ucp
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.a0(ultraVioleBean, baseCallBack, (UltraVioleResponseData) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.vcp
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.b0(ultraVioleBean, baseCallBack, (Throwable) obj);
                }
            });
            return;
        }
        f2b.v("HtWeather_WeatherApiImpl", "getUltraVioleData: locate failed");
        if (ultraVioleBean == null) {
            baseCallBack.onFail("failed to locate");
        } else {
            F(ultraVioleBean);
            baseCallBack.onSuccess(ultraVioleBean);
        }
    }

    @Override // com.oplus.aiunit.vision.gcp
    @SuppressLint({"CheckResult"})
    public void d(rs9<Location> rs9Var) {
        R(rs9Var, false);
    }

    public final /* synthetic */ udd d0(final f1h f1hVar) throws Throwable {
        return ocd.q(new odd() { // from class: com.oplus.aiunit.vision.kcp
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) throws Throwable {
                this.a.e0(f1hVar, addVar);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.gcp
    public void e(List<WatchAttendCity> list, long j2) {
        if (!afp.a()) {
            f2b.v("HtWeather_WeatherApiImpl", "sendCities2WeatherService, no permission");
            return;
        }
        f2b.o("HtWeather_WeatherApiImpl", "sendCities2WeatherService()");
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(nk8.g(list));
        j0("insertAttendCity", arrayList, new TypeToken<Integer>() { // from class: com.heytap.wearable.watch.weather.api.WeatherApiImpl.3
        }.getType(), new c(j2));
    }

    public final /* synthetic */ void e0(f1h f1hVar, add addVar) throws Throwable {
        int iB = f1hVar.b();
        f2b.c("HtWeather_WeatherApiImpl", "httpCode: " + iB);
        if (iB == 200 && f1hVar.a() != null) {
            addVar.onNext((WeatherBaseResponse) f1hVar.a());
        }
        addVar.onComplete();
    }

    @Override // com.oplus.aiunit.vision.gcp
    public void f(boolean z, final BaseCallBack<UltraVioleBean> baseCallBack) {
        UltraVioleBean ultraVioleBeanN;
        f2b.o("HtWeather_WeatherApiImpl", "getUltraVioleData: forceUpdate " + z);
        boolean zL = afp.l();
        boolean zB = afp.b();
        if (!zL && !zB) {
            f2b.v("HtWeather_WeatherApiImpl", "getUltraVioleData: no location permission");
            baseCallBack.onFail("no location permission");
            return;
        }
        boolean z2 = !zL;
        if (z || (ultraVioleBeanN = N()) == null) {
            final UltraVioleBean ultraVioleBeanN2 = N();
            R(new rs9() { // from class: com.oplus.aiunit.vision.qcp
                @Override // com.oplus.aiunit.vision.rs9
                public final void a(Object obj) {
                    this.a.c0(ultraVioleBeanN2, baseCallBack, (Location) obj);
                }
            }, z2);
        } else {
            f2b.c("HtWeather_WeatherApiImpl", "getUltraVioleData return last cache");
            F(ultraVioleBeanN);
            baseCallBack.onSuccess(ultraVioleBeanN);
        }
    }

    public final List<UltravioletItem> f0(List<UltravioletItem> list, UltravioletItem ultravioletItem) {
        if (list == null || list.isEmpty()) {
            if (ultravioletItem == null) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(L(ultravioletItem));
            return arrayList;
        }
        boolean z = list.get(0).hourth == Q();
        ArrayList arrayList2 = new ArrayList();
        if (z) {
            int iMin = Math.min(24, list.size());
            if (ultravioletItem == null || iMin <= 0) {
                for (int i2 = 0; i2 < iMin; i2++) {
                    arrayList2.add(list.get(i2));
                }
            } else {
                arrayList2.add(L(ultravioletItem));
                for (int i3 = 1; i3 < iMin; i3++) {
                    arrayList2.add(list.get(i3));
                }
            }
            f2b.o("HtWeather_WeatherApiImpl", "processUltraVioleList: first item is current hour, replaced with realTimeData");
        } else {
            if (ultravioletItem != null) {
                arrayList2.add(L(ultravioletItem));
                int iMin2 = Math.min(23, list.size());
                for (int i4 = 0; i4 < iMin2; i4++) {
                    arrayList2.add(list.get(i4));
                }
            } else {
                int iMin3 = Math.min(24, list.size());
                for (int i5 = 0; i5 < iMin3; i5++) {
                    arrayList2.add(list.get(i5));
                }
            }
            f2b.o("HtWeather_WeatherApiImpl", "processUltraVioleList: first item is not current hour, added realTimeData as first");
        }
        return arrayList2.size() > 24 ? new ArrayList(arrayList2.subList(0, 24)) : arrayList2;
    }

    @Override // com.oplus.aiunit.vision.gcp
    public void g(String str, String str2, String str3, String str4, a04<WeatherBaseResponse> a04Var, a04<Throwable> a04Var2) {
        f2b.o("HtWeather_WeatherApiImpl", "getWeatherDetail() for longitude, latitude");
        Map<String, Object> mapT = T(str, true, str3, str2);
        mapT.put(DBIndicatorStat.UNIT, str4);
        h0(mapT, a04Var, a04Var2);
    }

    public final void g0(rs9<Location> rs9Var) {
        this.b.remove(rs9Var);
    }

    @Override // com.oplus.aiunit.vision.gcp
    public void h(String str, String str2, a04<WeatherBaseResponse> a04Var, a04<Throwable> a04Var2) {
        f2b.o("HtWeather_WeatherApiImpl", "getWeatherDetail() for locationKey");
        Map<String, Object> mapS = S("zh-cn", true);
        mapS.put(DBIndicatorStat.UNIT, str2);
        mapS.put("locationKey", str);
        h0(mapS, a04Var, a04Var2);
    }

    @SuppressLint({"CheckResult"})
    public final io.reactivex.rxjava3.disposables.a h0(Map<String, Object> map, a04<WeatherBaseResponse> a04Var, a04<Throwable> a04Var2) {
        ocd<f1h<WeatherBaseResponse>> ocdVarA = ((v2i) k3h.i(v2i.class)).a(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), new Gson().toJson(map)));
        if (Looper.getMainLooper() == Looper.myLooper()) {
            ocdVarA = ocdVarA.D0(mqh.d());
        }
        return ocdVarA.N(new g98() { // from class: com.oplus.aiunit.vision.tcp
            @Override // com.oplus.aiunit.vision.g98
            public final Object apply(Object obj) {
                return this.i.d0((f1h) obj);
            }
        }).b(a04Var, a04Var2);
    }

    @SuppressLint({"CheckResult"})
    public final void i0(Map<String, Object> map, final a04<UltraVioleResponseData> a04Var, final a04<Throwable> a04Var2) {
        ocd<BaseResponse<UltraVioleResponseData>> ocdVarB = ((v2i) k3h.c(v2i.class)).b(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), new Gson().toJson(map)));
        if (Looper.getMainLooper() == Looper.myLooper()) {
            ocdVarB = ocdVarB.D0(mqh.d());
        }
        ocdVarB.b(new a04() { // from class: com.oplus.aiunit.vision.lcp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                WeatherApiImpl.n(a04Var, a04Var2, (BaseResponse) obj);
            }
        }, a04Var2);
    }

    public final <T> void j0(String str, @Nullable ArrayList<String> arrayList, Type type, BaseCallBack<T> baseCallBack) {
        new WeatherBaseDataTask(type, jf8.a(), new WeatherRequest().setRequestID(String.valueOf(System.currentTimeMillis())).setCallMethodName(str).setPackageName(jf8.a().getPackageName()).setParams(arrayList), baseCallBack).startServiceRequest();
    }

    public void k0(String str, final BaseCallBack<List<CityVO>> baseCallBack) {
        f2b.o("HtWeather_WeatherApiImpl", "searchCity()");
        io.reactivex.rxjava3.disposables.a aVar = this.g;
        if (aVar != null && !aVar.isDisposed()) {
            this.g.dispose();
            f2b.c("HtWeather_WeatherApiImpl", "searchCity() last search request is disposed");
        }
        HashMap map = new HashMap();
        map.put("language", afp.i());
        map.put("version", "1.0");
        map.put("dataType", "6");
        map.put("searchWord", str);
        this.g = h0(map, new a04() { // from class: com.oplus.aiunit.vision.rcp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                WeatherApiImpl.p(baseCallBack, (WeatherBaseResponse) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.scp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) {
                baseCallBack.onFail(((Throwable) obj).getMessage());
            }
        });
    }

    @SuppressLint({"MissingPermission"})
    public final void l0(rs9<Location> rs9Var) {
        LocationListener locationListener;
        f2b.o("HtWeather_WeatherApiImpl", "startAndroidLocation");
        V();
        this.c = new b(rs9Var);
        Criteria criteria = new Criteria();
        criteria.setAccuracy(2);
        criteria.setPowerRequirement(0);
        criteria.setAltitudeRequired(false);
        criteria.setSpeedRequired(false);
        criteria.setCostAllowed(false);
        String bestProvider = this.e.getBestProvider(criteria, true);
        if (bestProvider == null || (locationListener = this.c) == null) {
            return;
        }
        this.e.requestSingleUpdate(bestProvider, locationListener, Looper.getMainLooper());
    }

    public final void m0(rs9<Location> rs9Var) {
        f2b.o("HtWeather_WeatherApiImpl", "startGmsLocation");
        W();
        a aVar = new a(rs9Var);
        this.d = aVar;
        this.f.N2(aVar);
        this.f.l();
    }

    public final void n0(LocationListener locationListener) {
        f2b.o("HtWeather_WeatherApiImpl", "stopAndroidLocation");
        if (locationListener != null) {
            this.e.removeUpdates(locationListener);
        }
    }

    public final void o0(rs9<Location> rs9Var) {
        f2b.o("HtWeather_WeatherApiImpl", "stopGmsLocation");
        if (rs9Var != null) {
            this.f.M0(rs9Var);
            this.f.I3();
        }
    }

    @Nullable
    @SuppressLint({"MissingPermission"})
    public final Location p0() {
        V();
        String[] strArr = {"network", "gps"};
        Location location = null;
        for (int i2 = 0; i2 < 2; i2++) {
            String str = strArr[i2];
            if (this.e.isProviderEnabled(str)) {
                try {
                    Location lastKnownLocation = this.e.getLastKnownLocation(str);
                    if (lastKnownLocation != null && System.currentTimeMillis() - lastKnownLocation.getTime() <= 300000 && (location == null || lastKnownLocation.getTime() > location.getTime())) {
                        location = lastKnownLocation;
                    }
                } catch (SecurityException e) {
                    f2b.c("HtWeather_WeatherApiImpl", "tryGetRecentLastKnownLocation security error: " + e.getMessage());
                }
            }
        }
        return location;
    }
}
