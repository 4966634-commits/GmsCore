package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.allawn.weather.common.vo.CityVO;
import com.allawn.weather.common.vo.WeatherSummaryVO;
import com.heytap.health.network.core.WeatherBaseResponse;
import com.heytap.wearable.watch.weather.api.WeatherApiImpl;
import com.heytap.wearable.watch.weather.bean.UltraVioleBean;
import com.heytap.wearable.watch.weather.bean.UltravioletItem;
import com.heytap.wearable.weather.Weather;
import com.oplus.aiunit.vision.bcp;
import com.oplus.aiunit.vision.up4;
import com.oplus.wearable.linkservice.sdk.Node;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import com.oplus.weatherservicesdk.BaseCallBack;
import com.oplus.weatherservicesdk.model.WatchAttendCity;
import com.oplus.weatherservicesdk.model.WatchWeatherInfo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.TimeZone;

/* loaded from: classes7.dex */
public class hep implements Handler.Callback, up4.a {
    public static long o;
    public static long p;
    public final Context i;
    public final Handler j;
    public final boolean k;
    public String l;
    public gcp m;
    public final lep n;

    public class a extends ContentObserver {
        public a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            String queryParameter = uri != null ? uri.getQueryParameter(TypedValues.TransitionType.S_FROM) : null;
            f2b.c("HtWeather_WeatherMessageManager", "ContentObserver onChange() uri param=" + queryParameter);
            if ("watch".equals(queryParameter) || hep.this.j.hasMessages(1)) {
                return;
            }
            f2b.c("HtWeather_WeatherMessageManager", "onChange() attend city update");
            hep.this.j.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            hep.this.s();
            hep.this.Y();
        }
    }

    public class c implements BaseCallBack<List<WatchAttendCity>> {
        public c() {
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<WatchAttendCity> list) {
            if (list == null) {
                return;
            }
            hep.this.a0(list, System.currentTimeMillis(), false);
            if (bcp.INSTANCE.c() != ecp.a(lo4.managerApi.getCurrentConnectId()).R0()) {
                return;
            }
            Weather.CityListResponse cityListResponseB = cdp.b(list, 0, 2, hep.o, hep.this.k);
            f2b.i("HtWeather_WeatherMessageManager", "getCityWeatherForSync() mSyncCallBack, CityListResponse_Oversea = " + cityListResponseB.toString(), afp.a);
            hep.this.n.d(cityListResponseB);
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        public void onFail(String str) {
            f2b.v("HtWeather_WeatherMessageManager", "getCityWeatherForSync() mSyncCallBack, message = " + str);
        }
    }

    public class d implements BaseCallBack<List<WatchAttendCity>> {
        public d() {
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<WatchAttendCity> list) {
            Weather.CityListResponse cityListResponseB = cdp.b(list, 0, 0, hep.o, hep.this.k);
            f2b.c("HtWeather_WeatherMessageManager", "getCityWeather() mCityCallBack, CityListResponse_Oversea = " + cityListResponseB.toString());
            hep.this.n.d(cityListResponseB);
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        public void onFail(String str) {
            f2b.g("HtWeather_WeatherMessageManager", "getCityWeather() mCityCallBack, message = " + str);
            hep.this.n.d(cdp.b(null, -1, 0, hep.o, hep.this.k));
        }
    }

    public class e implements BaseCallBack<List<WatchAttendCity>> {
        public e() {
        }

        public final /* synthetic */ void c(String str, WeatherBaseResponse weatherBaseResponse) throws Throwable {
            Weather.BraceletWeather braceletWeatherE = cdp.e(cdp.t(weatherBaseResponse), str);
            f2b.c("HtWeather_WeatherMessageManager", "getCityWeatherForStubModule() BraceletWeather = " + braceletWeatherE.toString());
            hep.this.n.i(braceletWeatherE);
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<WatchAttendCity> list) {
            if (list == null || list.isEmpty()) {
                return;
            }
            final String str = "";
            String str2 = "";
            for (WatchAttendCity watchAttendCity : list) {
                if (1 == watchAttendCity.isLocalCity || TextUtils.isEmpty(str2)) {
                    str = watchAttendCity.unit;
                    str2 = watchAttendCity.cityCode;
                }
            }
            f2b.c("HtWeather_WeatherMessageManager", "getCityWeatherForStubModule() watchAttendCities = " + list);
            hep.this.m.b(str2, new a04() { // from class: com.oplus.aiunit.vision.iep
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.c(str, (WeatherBaseResponse) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.jep
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) {
                    f2b.o("HtWeather_WeatherMessageManager", "getCityWeatherForStubModule() onFail " + ((Throwable) obj).getMessage());
                }
            });
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        public void onFail(String str) {
            f2b.v("HtWeather_WeatherMessageManager", "getCityWeatherForStubModule() onFail " + str);
            Weather.BraceletWeather braceletWeatherE = cdp.e(null, "");
            f2b.v("HtWeather_WeatherMessageManager", "getCityWeatherForStubModule() onFail BraceletWeather = " + braceletWeatherE.toString());
            hep.this.n.i(braceletWeatherE);
        }
    }

    public class f implements BaseCallBack<List<WatchAttendCity>> {
        public f() {
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<WatchAttendCity> list) {
            if (list == null) {
                hep.this.X(false);
            }
            hep.this.a0(list, System.currentTimeMillis(), false);
            Weather.CityListResponse cityListResponseB = cdp.b(list, 0, 1, hep.o, hep.this.k);
            f2b.c("HtWeather_WeatherMessageManager", "getCityWeatherForOobe() mOobCallBack, CityListResponse_Oversea = " + cityListResponseB.toString());
            hep.this.n.d(cityListResponseB);
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        public void onFail(String str) {
            f2b.c("HtWeather_WeatherMessageManager", "getCityWeatherForOobe() mOobCallBack, message = " + str);
            hep.this.X(false);
        }
    }

    public class g implements BaseCallBack<UltraVioleBean> {
        public g() {
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(UltraVioleBean ultraVioleBean) {
            hep.this.n.g(hep.this.r(ultraVioleBean));
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        public void onFail(String str) {
            f2b.g("HtWeather_WeatherMessageManager", "onUltraVioleRequest fail: " + str);
            hep.this.n.g(hep.this.r(null));
        }
    }

    public class h implements BaseCallBack<Long> {
        public h() {
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Long l) {
            f2b.c("HtWeather_WeatherMessageManager", "WeatherMessageManager() WeatherService last update time=" + l);
            hep.o = l.longValue();
        }

        @Override // com.oplus.weatherservicesdk.BaseCallBack
        public void onFail(String str) {
            f2b.g("HtWeather_WeatherMessageManager", "WeatherMessageManager() getTime fail");
            if (afp.n()) {
                return;
            }
            hep.o = System.currentTimeMillis();
        }
    }

    public static class i {

        @SuppressLint({"StaticFieldLeak"})
        public static final hep a = new hep();
    }

    public static hep C() {
        return i.a;
    }

    public final int A(WeatherBaseResponse weatherBaseResponse) {
        return cdp.v(weatherBaseResponse.getWeatherSummaryVO().getDfw().getData().get(0), TimeZone.getTimeZone(weatherBaseResponse.getCityVO().getTimezone()));
    }

    public final void B(boolean z) {
        String strE = afp.e();
        f2b.o("HtWeather_WeatherMessageManager", "getBandWeather() defaultLocationKey: " + strE);
        if (TextUtils.isEmpty(strE)) {
            T(ecp.a(this.l).F5() ? !z ? 2 : 3 : -1);
            return;
        }
        f2b.o("HtWeather_WeatherMessageManager", "getBandWeather() request weather of default city");
        final bnm bnmVarX = cdp.x();
        this.m.h(strE, bnmVarX.b(), new a04() { // from class: com.oplus.aiunit.vision.aep
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.L(bnmVarX, (WeatherBaseResponse) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.bep
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.M((Throwable) obj);
            }
        });
    }

    public final void D() {
        this.m.d(new rs9() { // from class: com.oplus.aiunit.vision.eep
            @Override // com.oplus.aiunit.vision.rs9
            public final void a(Object obj) throws IOException {
                this.a.N((Location) obj);
            }
        });
    }

    public final void E(final String str) {
        if (!ecp.a(this.l).F5() || wrc.e()) {
            this.m.b(str, new a04() { // from class: com.oplus.aiunit.vision.fep
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.O(str, (WeatherBaseResponse) obj);
                }
            }, new a04() { // from class: com.oplus.aiunit.vision.gep
                @Override // com.oplus.aiunit.vision.a04
                public final void accept(Object obj) throws Throwable {
                    this.i.P(str, (Throwable) obj);
                }
            });
            return;
        }
        Weather.WeatherDetailResponse weatherDetailResponseH = cdp.h(str, 1);
        f2b.c("HtWeather_WeatherMessageManager", "getWeatherDetail() errorCode = 1, WeatherDetailResponse = " + weatherDetailResponseH.toString());
        this.n.j(weatherDetailResponseH);
    }

    public final void F(WeatherBaseResponse weatherBaseResponse, bnm bnmVar) {
        WeatherSummaryVO weatherSummaryVO = weatherBaseResponse.getWeatherSummaryVO();
        CityVO cityVO = weatherBaseResponse.getCityVO();
        f2b.i("HtWeather_WeatherMessageManager", "[getBandWeather] --> location city=" + cityVO.getCityName(), afp.a);
        try {
            this.n.c(cdp.d(cityVO, weatherSummaryVO, bnmVar, A(weatherBaseResponse)), afp.i());
        } catch (Exception e2) {
            f2b.g("HtWeather_WeatherMessageManager", "[getBandWeather] --> build weatherData error=" + e2.getMessage());
        }
    }

    public void G() {
        z();
    }

    public final void H() {
        this.m = new WeatherApiImpl();
    }

    public final /* synthetic */ void I(Location location) {
        if (location != null) {
            u(String.valueOf(location.getLongitude()), String.valueOf(location.getLatitude()));
        } else {
            f2b.g("HtWeather_WeatherMessageManager", "[getBandWeather], location failed");
            B(true);
        }
    }

    public final /* synthetic */ void J(bnm bnmVar, String str, WeatherBaseResponse weatherBaseResponse) throws Throwable {
        WeatherSummaryVO weatherSummaryVO = weatherBaseResponse.getWeatherSummaryVO();
        CityVO cityVO = weatherBaseResponse.getCityVO();
        if (cityVO == null || weatherSummaryVO == null) {
            f2b.g("HtWeather_WeatherMessageManager", "[getBandWeather] city or weather is null");
            return;
        }
        f2b.i("HtWeather_WeatherMessageManager", "[getBandWeather] --> location city=" + cityVO.getCityName(), afp.a);
        try {
            this.n.c(cdp.d(cityVO, weatherSummaryVO, bnmVar, A(weatherBaseResponse)), str);
        } catch (Exception e2) {
            f2b.g("HtWeather_WeatherMessageManager", "[getBandWeather] --> build weatherData error=" + e2.getMessage());
        }
    }

    public final /* synthetic */ void K(Throwable th) throws Throwable {
        f2b.g("HtWeather_WeatherMessageManager", "[getBandWeather]: not success, " + th.getMessage());
        this.n.a(1);
    }

    public final /* synthetic */ void L(bnm bnmVar, WeatherBaseResponse weatherBaseResponse) throws Throwable {
        WeatherSummaryVO weatherSummaryVO = weatherBaseResponse.getWeatherSummaryVO();
        if (weatherBaseResponse.getCityVO() == null || weatherSummaryVO == null) {
            T(-1);
        } else {
            F(weatherBaseResponse, bnmVar);
        }
    }

    public final /* synthetic */ void M(Throwable th) throws Throwable {
        f2b.g("HtWeather_WeatherMessageManager", "[getBandWeather]: not success, " + th.getMessage());
        T(-1);
    }

    public final /* synthetic */ void N(Location location) throws IOException {
        if (location == null) {
            f2b.v("HtWeather_WeatherMessageManager", "no location permission");
            this.n.e();
            return;
        }
        try {
            List<Address> fromLocation = new Geocoder(this.i).getFromLocation(location.getLatitude(), location.getLongitude(), 1);
            if (fromLocation == null || fromLocation.isEmpty()) {
                f2b.c("HtWeather_WeatherMessageManager", "sen location error");
                return;
            }
            Address address = fromLocation.get(0);
            this.n.f(cdp.l(true, address.getAdminArea(), address.getLocality(), address.getSubLocality(), address.getLatitude(), address.getLongitude(), address.getFeatureName()));
        } catch (IOException e2) {
            f2b.c("HtWeather_WeatherMessageManager", "sen location error:" + e2.getMessage());
        }
    }

    public final /* synthetic */ void O(String str, WeatherBaseResponse weatherBaseResponse) throws Throwable {
        List<WatchWeatherInfo> listT = cdp.t(weatherBaseResponse);
        this.n.j(listT == null ? cdp.m(str, -1, null, weatherBaseResponse) : cdp.m(str, 0, listT, weatherBaseResponse));
    }

    public final /* synthetic */ void P(String str, Throwable th) throws Throwable {
        f2b.c("HtWeather_WeatherMessageManager", "onFail() getWeatherDetail, message = " + th.getMessage());
        Weather.WeatherDetailResponse weatherDetailResponseM = cdp.m(str, -1, null, null);
        f2b.c("HtWeather_WeatherMessageManager", "onFail() getWeatherDetail, WeatherDetailResponse = " + weatherDetailResponseM.toString());
        this.n.j(weatherDetailResponseM);
    }

    public final /* synthetic */ void Q(Boolean bool) throws Throwable {
        orf.a(jf8.a(), new b(), new IntentFilter("health.action.account.login"), 4);
    }

    public void R(MessageEvent messageEvent) {
        int commandId;
        try {
            commandId = messageEvent.getCommandId();
        } catch (Exception e2) {
            f2b.v("HtWeather_WeatherMessageManager", "error " + e2.getMessage());
        }
        if (commandId == 13) {
            f2b.o("HtWeather_WeatherMessageManager", "onMessageReceived() request ultra violet");
            S(messageEvent);
            return;
        }
        switch (commandId) {
            case 1:
                f2b.c("HtWeather_WeatherMessageManager", "onMessageReceived() watch request city list");
                v();
                break;
            case 2:
                String locationKey = Weather.WeatherDetailRequest.parseFrom(messageEvent.getData()).getLocationKey();
                f2b.o("HtWeather_WeatherMessageManager", "onMessageReceived() get weather detail, locationKey = " + locationKey);
                E(locationKey);
                break;
            case 3:
                X(Weather.OOBESyncResult.parseFrom(messageEvent.getData()).getResult());
                break;
            case 4:
                f2b.o("HtWeather_WeatherMessageManager", "onMessageReceived() sync display city info");
                x();
                break;
            case 5:
                f2b.o("HtWeather_WeatherMessageManager", "onMessageReceived() location");
                D();
                break;
            case 6:
                f2b.o("HtWeather_WeatherMessageManager", "onMessageReceived() band request city list");
                W();
                break;
            case 7:
                Weather.SyncAttendCity from = Weather.SyncAttendCity.parseFrom(messageEvent.getData());
                f2b.i("HtWeather_WeatherMessageManager", "onMessageReceived() watch send city list to sync = " + from.toString(), afp.a);
                V(from);
                break;
        }
    }

    public final void S(MessageEvent messageEvent) {
        try {
            this.m.f(Weather.UltraVioleRequest.parseFrom(messageEvent.getData()).getForceUpdate(), new g());
        } catch (Exception e2) {
            f2b.g("HtWeather_WeatherMessageManager", "onUltraVioleRequest parse error: " + e2.getMessage());
            this.n.g(r(null));
        }
    }

    public final void T(int i2) {
        f2b.v("HtWeather_WeatherMessageManager", "getBandWeather() errorCode: " + i2);
        this.n.a(i2);
    }

    public void U() {
        Handler handler = this.j;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(7)) {
            this.j.removeMessages(7);
        }
        this.j.sendEmptyMessage(7);
    }

    public final void V(Weather.SyncAttendCity syncAttendCity) {
        if (!this.k) {
            f2b.v("HtWeather_WeatherMessageManager", "[sendCities2WeatherService] it is not oppo phone");
            return;
        }
        long modifyDataTime = syncAttendCity.getModifyDataTime();
        if (!afp.i().equalsIgnoreCase(syncAttendCity.getLanguage())) {
            f2b.v("HtWeather_WeatherMessageManager", "[sendCities2WeatherService] language not match");
            return;
        }
        if (o > modifyDataTime) {
            this.j.removeMessages(1);
            y();
        } else {
            List<WatchAttendCity> listC = cdp.c(syncAttendCity.getDataList());
            a0(listC, modifyDataTime, true);
            this.m.e(listC, modifyDataTime);
        }
    }

    public final void W() {
        if (this.j.hasMessages(6)) {
            f2b.v("HtWeather_WeatherMessageManager", "sendGetBandWeatherMsg() --> hasMessages(WHAT_SYNC_WEATHER)");
        } else {
            this.j.sendEmptyMessage(6);
        }
    }

    public final void X(boolean z) {
        f2b.c("HtWeather_WeatherMessageManager", "sendOOBEBroadcast() syncResult = " + z);
        Intent intent = new Intent("com.op.smartwear.public.wearable.RECEIVER");
        intent.putExtra("native_sync_action", "com.op.smartwear.native.weather.RECEIVER");
        intent.putExtra("native_sync_result", z);
        LocalBroadcastManager.getInstance(this.i).sendBroadcast(intent);
    }

    public void Y() {
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        String strA = nl0.a(jf8.a());
        int iO = hnh.l().o("band_weather_unit_" + currActiveMac);
        int i2 = 1;
        if (iO == -1) {
            if (TextUtils.equals("US", strA.toUpperCase())) {
                f2b.o("HtWeather_WeatherMessageManager", "sendUnitSettings: temp auto set US");
                hnh.l().z("band_weather_unit_" + currActiveMac, 1);
                iO = 1;
            } else {
                f2b.o("HtWeather_WeatherMessageManager", "sendUnitSettings: temp auto set not US");
                hnh.l().z("band_weather_unit_" + currActiveMac, 0);
                iO = 0;
            }
        }
        int iP = hnh.l().p("band_weather_unit_speed_" + currActiveMac, -1);
        if (iP == -1) {
            if (TextUtils.equals("US", strA.toUpperCase()) || TextUtils.equals("UK", strA.toUpperCase()) || TextUtils.equals("GB", strA.toUpperCase())) {
                f2b.o("HtWeather_WeatherMessageManager", "sendUnitSettings: speed auto set US/UK");
                hnh.l().z("band_weather_unit_speed_" + currActiveMac, 4);
                iP = 4;
            } else {
                f2b.o("HtWeather_WeatherMessageManager", "sendUnitSettings: speed auto set not US/UK");
                hnh.l().z("band_weather_unit_speed_" + currActiveMac, 1);
                iP = 1;
            }
        }
        int iP2 = hnh.l().p("band_weather_unit_visibility_" + currActiveMac, -1);
        if (iP2 != -1) {
            i2 = iP2;
        } else if (TextUtils.equals("US", strA.toUpperCase()) || TextUtils.equals("MM", strA.toUpperCase())) {
            f2b.o("HtWeather_WeatherMessageManager", "sendUnitSettings: visibility auto set US/MM");
            hnh.l().z("band_weather_unit_visibility_" + currActiveMac, 1);
        } else {
            f2b.o("HtWeather_WeatherMessageManager", "sendUnitSettings: visibility auto set not US/MM");
            hnh.l().z("band_weather_unit_visibility_" + currActiveMac, 0);
            i2 = 0;
        }
        this.n.h(iO, iP, i2, hnh.l().p("band_weather_unit_air_pressure_" + currActiveMac, 0));
    }

    public void Z(long j) {
        f2b.o("HtWeather_WeatherMessageManager", "setDataModifyTime: " + j);
        o = j;
    }

    public final void a0(List<WatchAttendCity> list, long j, boolean z) {
        boolean zM = afp.m(list);
        f2b.o("HtWeather_WeatherMessageManager", "setDataModifyTime: " + zM + "; fromWatch: " + z);
        if (zM) {
            if (z) {
                j++;
            }
            o = j;
        }
    }

    public void b0() {
        y();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        int i2 = message.what;
        if (i2 == 1) {
            y();
            if (lo4.managerApi.isStubModule()) {
                x();
            }
            f2b.c("HtWeather_WeatherMessageManager", "handleMessage() update watch attend city");
        } else if (i2 == 6) {
            t();
            if (!this.j.hasMessages(7)) {
                this.j.sendEmptyMessageDelayed(7, new Random().nextInt(1800000) + 3600000);
            }
        } else if (i2 == 7) {
            this.n.b();
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerConnected(@NonNull Node node) {
        f2b.c("HtWeather_WeatherMessageManager", "onConnect");
        if (!TextUtils.equals(this.l, node.getNodeId())) {
            this.l = node.getNodeId();
            H();
        }
        int iR0 = ecp.a(lo4.managerApi.getCurrentConnectId()).R0();
        bcp.Companion bVar = bcp.INSTANCE;
        if (bVar.c() == iR0) {
            y();
        } else if (bVar.b() == iR0) {
            U();
        }
        Y();
    }

    @Override // com.oplus.aiunit.vision.up4.a
    public void onPeerDisconnected(@NonNull Node node) {
        f2b.c("HtWeather_WeatherMessageManager", "onDisconnect");
    }

    public final Weather.UltraVioleResponse r(UltraVioleBean ultraVioleBean) {
        if (ultraVioleBean == null) {
            return Weather.UltraVioleResponse.newBuilder().setCode(-1).build();
        }
        ArrayList arrayList = new ArrayList();
        List<UltravioletItem> list = ultraVioleBean.hourlyWeatherForecastDetailList;
        if (list != null) {
            for (UltravioletItem ultravioletItem : list) {
                Weather.UltravioletItem.Builder hourth = Weather.UltravioletItem.newBuilder().setTime(ultravioletItem.time).setHourth(ultravioletItem.hourth);
                Integer num = ultravioletItem.temp;
                if (num != null) {
                    hourth.setTemp(num.intValue());
                }
                Integer num2 = ultravioletItem.uvIndex;
                if (num2 != null) {
                    hourth.setUvIndex(num2.intValue());
                }
                arrayList.add(hourth.build());
            }
        }
        return Weather.UltraVioleResponse.newBuilder().setCode(0).setForecastTime(ultraVioleBean.forecastTime).setExpireTime(ultraVioleBean.expireTime).setSunriseTime(ultraVioleBean.sunriseTime).setSunsetTime(ultraVioleBean.sunsetTime).addAllUltravioletList(arrayList).build();
    }

    public final void s() {
        f2b.o("HtWeather_WeatherMessageManager", "[clearUnit] --> login");
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        hnh.l().z("band_weather_unit_" + currActiveMac, -1);
        hnh.l().z("band_weather_unit_speed_" + currActiveMac, -1);
        hnh.l().z("band_weather_unit_visibility_" + currActiveMac, -1);
    }

    public final void t() {
        f2b.o("HtWeather_WeatherMessageManager", "getBandWeather");
        if (!wrc.f(jf8.a())) {
            T(1);
            return;
        }
        boolean zL = afp.l();
        boolean zA = f0b.a(this.i);
        if (!zL || !zA) {
            B(zL);
        } else {
            f2b.o("HtWeather_WeatherMessageManager", "getBandWeather() location service is enable");
            this.m.d(new rs9() { // from class: com.oplus.aiunit.vision.zdp
                @Override // com.oplus.aiunit.vision.rs9
                public final void a(Object obj) {
                    this.a.I((Location) obj);
                }
            });
        }
    }

    @SuppressLint({"CheckResult"})
    public final void u(String str, String str2) {
        final bnm bnmVarX = cdp.x();
        final String strI = afp.i();
        this.m.g(strI, str, str2, bnmVarX.b(), new a04() { // from class: com.oplus.aiunit.vision.cep
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.J(bnmVarX, strI, (WeatherBaseResponse) obj);
            }
        }, new a04() { // from class: com.oplus.aiunit.vision.dep
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.K((Throwable) obj);
            }
        });
    }

    public final void v() {
        if (ecp.a(this.l).F5()) {
            if (!wrc.e()) {
                f2b.v("HtWeather_WeatherMessageManager", "getCityWeather() ERROR_NO_INTERNET");
                this.n.d(cdp.b(null, 1, 0, o, this.k));
                return;
            } else if (!afp.a()) {
                f2b.v("HtWeather_WeatherMessageManager", "getCityWeather() ERROR_NO_PERMISSION -1");
                this.n.d(cdp.b(null, -1, 0, o, this.k));
                return;
            }
        }
        this.m.a(this.k, new d());
    }

    public void w() {
        f2b.c("HtWeather_WeatherMessageManager", "getCityWeatherForOobe() enter.");
        this.m.a(this.k, new f());
    }

    public final void x() {
        if (!ecp.a(this.l).F5() || wrc.e()) {
            this.m.a(this.k, new e());
            return;
        }
        Weather.WeatherDetailResponse weatherDetailResponseH = cdp.h("", 1);
        f2b.c("HtWeather_WeatherMessageManager", "getCityWeatherForStubModule() errorCode = 1, WeatherDetailResponse = " + weatherDetailResponseH.toString());
        this.n.j(weatherDetailResponseH);
    }

    public final void y() {
        int iG = ecp.a(this.l).F5() ? afp.g() : 0;
        if (iG == 0 || this.k) {
            this.m.a(this.k, new c());
            return;
        }
        f2b.c("HtWeather_WeatherMessageManager", "getCityWeatherForSync() errorCode = " + iG);
    }

    public final void z() {
        if (this.k) {
            this.m.c(new h());
            return;
        }
        f2b.g("HtWeather_WeatherMessageManager", "getDataModifyTime fail");
        if (afp.n()) {
            return;
        }
        o = System.currentTimeMillis();
    }

    @SuppressLint({"UnspecifiedRegisterReceiverFlag", "CheckResult"})
    public hep() {
        Context contextA = jf8.a();
        this.i = contextA;
        f2b.c("HtWeather_WeatherMessageManager", "WeatherMessageManager() enter");
        this.j = new Handler(Looper.getMainLooper(), this);
        this.k = afp.o(contextA, new a(null));
        H();
        this.n = new lep();
        lo4.devicePrimary.nodeApi.h(this);
        ocd.d0(Boolean.TRUE).h0(pz8.b("HtWeather_WeatherMessageManager")).D0(pz8.b("HtWeather_WeatherMessageManager")).d(new a04() { // from class: com.oplus.aiunit.vision.ydp
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.Q((Boolean) obj);
            }
        });
    }
}
