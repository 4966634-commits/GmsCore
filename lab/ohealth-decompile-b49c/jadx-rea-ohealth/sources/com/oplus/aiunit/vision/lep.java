package com.oplus.aiunit.vision;

import com.heytap.wearable.weather.Weather;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;

/* loaded from: classes7.dex */
public class lep {
    public void a(int i) {
        lo4.devicePrimary.messageApi.b(new MessageEvent(9, 6, Weather.BandWeather.newBuilder().setErrorCode(i).build().toByteArray()));
    }

    public void b() {
        f2b.o("HtWeather_Sender", "[sendBleQuest] --> set band request sync weather");
        lo4.devicePrimary.messageApi.b(new MessageEvent(9, 3, Weather.OOBESyncResult.newBuilder().build().toByteArray()));
    }

    public void c(Weather.BandCityWeather bandCityWeather, String str) {
        Weather.BandWeather bandWeatherBuild = Weather.BandWeather.newBuilder().addData(bandCityWeather).setErrorCode(0).setLanguage(str).setSyncType(0).build();
        MessageEvent messageEvent = new MessageEvent(9, 6, bandWeatherBuild.toByteArray());
        f2b.c("HtWeather_Sender", bandWeatherBuild.toString());
        lo4.devicePrimary.messageApi.b(messageEvent);
    }

    public void d(Weather.CityListResponse cityListResponse) {
        lo4.devicePrimary.messageApi.b(new MessageEvent(9, 1, cityListResponse.toByteArray()));
    }

    public void e() {
        lo4.devicePrimary.messageApi.b(new MessageEvent(9, 5, Weather.LocationResponse.newBuilder().setCanLocation(false).build().toByteArray()));
    }

    public void f(Weather.LocationResponse locationResponse) {
        f2b.i("HtWeather_Sender", "[sendLocationMsg] --> " + locationResponse.toString(), afp.a);
        lo4.devicePrimary.messageApi.b(new MessageEvent(9, 5, locationResponse.toByteArray()));
    }

    public void g(Weather.UltraVioleResponse ultraVioleResponse) {
        f2b.o("HtWeather_Sender", "sendUltraVioleData code=" + ultraVioleResponse.getCode());
        lo4.devicePrimary.messageApi.b(new MessageEvent(9, 13, ultraVioleResponse.toByteArray()));
    }

    public void h(int i, int i2, int i3, int i4) {
        Weather.WeatherTempUnit weatherTempUnitBuild = Weather.WeatherTempUnit.newBuilder().setUnit(i).setSpeed(i2).setVisibility(i3).setAirPressure(i4).build();
        f2b.c("HtWeather_Sender", "[sendWatchTempUnit] --> " + weatherTempUnitBuild.toString());
        lo4.devicePrimary.messageApi.b(new MessageEvent(9, 9, weatherTempUnitBuild.toByteArray()));
    }

    public void i(Weather.BraceletWeather braceletWeather) {
        byte[] byteArray = braceletWeather.toByteArray();
        if (byteArray.length > 510) {
            f2b.g("HtWeather_Sender", "getBraceletWeather() the data length than 510");
        } else {
            lo4.devicePrimary.messageApi.b(new MessageEvent(9, 4, byteArray));
        }
    }

    public void j(Weather.WeatherDetailResponse weatherDetailResponse) {
        f2b.c("HtWeather_Sender", "[sendWeatherDetail] --> " + weatherDetailResponse.toString());
        lo4.devicePrimary.messageApi.b(new MessageEvent(9, 2, weatherDetailResponse.toByteArray()));
    }
}
