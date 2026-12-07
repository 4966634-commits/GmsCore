package com.oplus.aiunit.vision;

import com.allawn.weather.common.vo.AirqualityVO;
import com.allawn.weather.common.vo.AlertDataVO;
import com.allawn.weather.common.vo.AlertVO;
import com.allawn.weather.common.vo.CityVO;
import com.allawn.weather.common.vo.DailyForecastVO;
import com.allawn.weather.common.vo.HourlyForecastVO;
import com.allawn.weather.common.vo.IndexDataVO;
import com.allawn.weather.common.vo.IndexVO;
import com.allawn.weather.common.vo.ObserveVO;
import com.allawn.weather.common.vo.WeatherSummaryVO;
import com.heytap.health.network.core.WeatherBaseResponse;
import com.heytap.wearable.weather.Weather;
import com.oplus.aiunit.vision.bcp;
import com.oplus.weatherservicesdk.model.WatchAttendCity;
import com.oplus.weatherservicesdk.model.WatchWeatherInfo;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes7.dex */
public class cdp {
    public static Weather.Alert a(WatchWeatherInfo.AlertInfo alertInfo) {
        Weather.Alert.Builder builderNewBuilder = Weather.Alert.newBuilder();
        if (alertInfo != null) {
            builderNewBuilder.setAlertsContent(w(alertInfo.alertsContent));
            builderNewBuilder.setAlertsDescription(w(alertInfo.alertsDescription));
            builderNewBuilder.setAlertsHomeDescription(w(alertInfo.alertsHomeDescription));
            builderNewBuilder.setAlertsLevel(alertInfo.alertsLevel);
            builderNewBuilder.setAlertsSource(w(alertInfo.alertsSource));
            builderNewBuilder.setExpiredTime(alertInfo.expiredTime);
        }
        return builderNewBuilder.build();
    }

    public static Weather.CityListResponse b(List<WatchAttendCity> list, int i, int i2, long j, boolean z) {
        Weather.CityListResponse.Builder builderNewBuilder = Weather.CityListResponse.newBuilder();
        builderNewBuilder.setErrorCode(i);
        builderNewBuilder.setSyncType(i2);
        builderNewBuilder.setModifyDataTime(j);
        builderNewBuilder.setEditEnableOld(afp.p());
        builderNewBuilder.setEditEnable(afp.p());
        builderNewBuilder.setLanguage(afp.i());
        builderNewBuilder.setIsLinked(z ? 1 : -1);
        if (list != null) {
            Iterator<WatchAttendCity> it = list.iterator();
            while (it.hasNext()) {
                builderNewBuilder.addData(f(it.next()));
            }
        }
        return builderNewBuilder.build();
    }

    public static List<WatchAttendCity> c(List<Weather.AttendCity> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            Weather.AttendCity attendCity = list.get(i);
            WatchAttendCity watchAttendCity = new WatchAttendCity();
            watchAttendCity.cityCode = attendCity.getCityCode();
            watchAttendCity.cityName = attendCity.getCityName();
            watchAttendCity.isLocalCity = attendCity.getIsLocalCity();
            watchAttendCity.currentWeather = attendCity.getWeatherId();
            watchAttendCity.currentTemp = attendCity.getTemp();
            watchAttendCity.unit = attendCity.getUnit();
            watchAttendCity.aqiLevelStr = attendCity.getAqiLevelStr();
            watchAttendCity.timeZone = attendCity.getTimeZone();
            watchAttendCity.sort = i;
            arrayList.add(watchAttendCity);
        }
        return arrayList;
    }

    public static Weather.BandCityWeather d(CityVO cityVO, WeatherSummaryVO weatherSummaryVO, bnm bnmVar, int i) throws Exception {
        ArrayList arrayList = new ArrayList();
        DailyForecastVO dfw = weatherSummaryVO.getDfw();
        if (dfw != null) {
            List<DailyForecastVO.ForecastData> data = dfw.getData();
            if (data != null) {
                if (ecp.a(lo4.managerApi.getActiveNodeId()).u4()) {
                    f2b.c("HtWeather_WeatherDataUtil", "buildBandWeather() dayOffset: " + i);
                    if (i == 0) {
                        arrayList.add(Weather.DailyWeather.newBuilder().build());
                    } else if (i > 1) {
                        if (i < data.size()) {
                            data = data.subList(i, data.size());
                        }
                    } else if (i < 0) {
                        f2b.c("HtWeather_WeatherDataUtil", "[buildBandWeather] --> dayOffset < 0");
                    }
                }
                for (DailyForecastVO.ForecastData forecastData : data) {
                    if (arrayList.size() >= 7) {
                        break;
                    }
                    arrayList.add(Weather.DailyWeather.newBuilder().setDayWeatherId(u(forecastData.getDayCode())).setNightWeatherId(forecastData.getNightCode()).setDayTemp((int) forecastData.getTempMax()).setNightTemp((int) forecastData.getTempMin()).setSunriseTime(forecastData.getSunriseTime()).setSunsetTime(forecastData.getSunsetTime()).setDateTimeInMills(forecastData.getTime()).build());
                }
            } else {
                f2b.g("HtWeather_WeatherDataUtil", "[sendWeather2Band] --> dfw ForecastData null");
            }
        } else {
            f2b.g("HtWeather_WeatherDataUtil", "[sendWeather2Band] --> dfw null");
        }
        int rawOffset = TimeZone.getTimeZone(w(cityVO.getTimezone())).getRawOffset();
        Weather.BandCityWeather.Builder provinceEn = Weather.BandCityWeather.newBuilder().setCityCode(w(cityVO.getLocationKey())).setCityName(w(cityVO.getCityName())).setTimeZone(rawOffset % 3600000 == 0 ? String.valueOf(rawOffset / 3600000) : String.valueOf(rawOffset / 3600000.0f)).addAllWeathers(arrayList).setUnit(bnmVar.a()).setCityNameEn(w(cityVO.getEnName())).setIsLocalCity(1).setParentCityCode(w(cityVO.getParentLocationKey())).setProvinceCn(w(cityVO.getSecondaryName())).setProvinceEn(w(cityVO.getSecondaryEnName()));
        ObserveVO obw = weatherSummaryVO.getObw();
        if (obw != null) {
            provinceEn.setWeatherId(obw.getWeatherCode() + "").setRealFeelTemp(((int) obw.getBodyTemp()) + "").setWindPower(obw.getWindPower() + "").setWindDegrees(obw.getWindDegree()).setWindDirection(obw.getWindSpeed() + "").setTemp(((int) obw.getTemp()) + "").setUvIndex(obw.getUvIndex());
            AirqualityVO aq = weatherSummaryVO.getAq();
            if (aq != null) {
                provinceEn.setAqiLevelStr(aq.getIndex() + "");
            } else {
                provinceEn.setAqiLevelStr("-1");
                f2b.g("HtWeather_WeatherDataUtil", "[sendWeather2Band] --> aq null");
            }
        } else {
            f2b.g("HtWeather_WeatherDataUtil", "[sendWeather2Band] --> obw null");
        }
        return provinceEn.build();
    }

    public static Weather.BraceletWeather e(List<WatchWeatherInfo> list, String str) {
        Weather.BraceletWeather.Builder builderNewBuilder = Weather.BraceletWeather.newBuilder();
        builderNewBuilder.setTempUnit(str);
        builderNewBuilder.setIsSupportSync(xim.E());
        if (list != null) {
            for (WatchWeatherInfo watchWeatherInfo : list) {
                if (watchWeatherInfo.weatherIndex == 0) {
                    builderNewBuilder.addData(i(watchWeatherInfo.currentInfo));
                    List<WatchWeatherInfo.HourWeather> list2 = watchWeatherInfo.hoursTemp;
                    if (list2 == null || list2.size() == 0) {
                        break;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int i = 0;
                    for (WatchWeatherInfo.HourWeather hourWeather : list2) {
                        if (Long.parseLong(hourWeather.hour) > jCurrentTimeMillis) {
                            builderNewBuilder.addData(j(hourWeather));
                            i++;
                        }
                        if (i >= 5) {
                            break;
                        }
                    }
                }
            }
        }
        return builderNewBuilder.build();
    }

    public static Weather.AttendCity f(WatchAttendCity watchAttendCity) {
        Weather.AttendCity.Builder builderNewBuilder = Weather.AttendCity.newBuilder();
        if (watchAttendCity == null) {
            return builderNewBuilder.build();
        }
        builderNewBuilder.setCityCode(w(watchAttendCity.cityCode));
        bcp.a aVarA = ecp.a(lo4.managerApi.getCurrentConnectId());
        builderNewBuilder.setCityName(aVarA.k6(w(watchAttendCity.cityName)));
        builderNewBuilder.setCityNameEn(aVarA.k6(w(watchAttendCity.cityNameEn)));
        builderNewBuilder.setCountryEn(w(watchAttendCity.countryEn));
        builderNewBuilder.setTemp(w(watchAttendCity.currentTemp));
        builderNewBuilder.setIsLocalCity(watchAttendCity.isLocalCity);
        builderNewBuilder.setParentCityCode(w(watchAttendCity.parentCityCode));
        builderNewBuilder.setProvinceCn(w(watchAttendCity.provinceCn));
        builderNewBuilder.setProvinceEn(w(watchAttendCity.provinceEn));
        builderNewBuilder.setTimeZone(w(watchAttendCity.timeZone));
        builderNewBuilder.setUnit(w(watchAttendCity.unit));
        builderNewBuilder.setWeatherId(w(watchAttendCity.weatherId));
        builderNewBuilder.setAqiLevelStr(w(watchAttendCity.aqiLevelStr));
        return builderNewBuilder.build();
    }

    public static Weather.DailyWeather g(WatchWeatherInfo watchWeatherInfo) {
        Weather.DailyWeather.Builder builderNewBuilder = Weather.DailyWeather.newBuilder();
        builderNewBuilder.setDayWeatherId(watchWeatherInfo.dayWeatherId);
        builderNewBuilder.setNightWeatherId(watchWeatherInfo.nightWeatherId);
        builderNewBuilder.setDayTemp((int) Float.parseFloat(watchWeatherInfo.currentInfo.dayTemp));
        builderNewBuilder.setNightTemp((int) Float.parseFloat(watchWeatherInfo.currentInfo.nightTemp));
        builderNewBuilder.setSunriseTime(Long.parseLong(watchWeatherInfo.sunriseTime));
        builderNewBuilder.setSunsetTime(Long.parseLong(watchWeatherInfo.sunsetTime));
        builderNewBuilder.setDateTimeInMills(watchWeatherInfo.dateTimeInMills);
        return builderNewBuilder.build();
    }

    public static Weather.WeatherDetailResponse h(String str, int i) {
        Weather.WeatherDetailResponse.Builder builderNewBuilder = Weather.WeatherDetailResponse.newBuilder();
        builderNewBuilder.setLanguage(afp.i());
        builderNewBuilder.setLocationKey(str);
        builderNewBuilder.setErrorCode(i);
        return builderNewBuilder.build();
    }

    public static Weather.HourlyWeather i(WatchWeatherInfo.CurrentInfo currentInfo) {
        Weather.HourlyWeather.Builder builderNewBuilder = Weather.HourlyWeather.newBuilder();
        builderNewBuilder.setTemp((int) Float.parseFloat(currentInfo.currentTemp));
        builderNewBuilder.setWeatherId(currentInfo.currentWeatherId);
        builderNewBuilder.setHour(System.currentTimeMillis());
        return builderNewBuilder.build();
    }

    public static Weather.HourlyWeather j(WatchWeatherInfo.HourWeather hourWeather) {
        Weather.HourlyWeather.Builder builderNewBuilder = Weather.HourlyWeather.newBuilder();
        builderNewBuilder.setHour(Long.parseLong(hourWeather.hour));
        builderNewBuilder.setTemp(Float.valueOf(hourWeather.temp).intValue());
        builderNewBuilder.setWeatherId(hourWeather.weatherId);
        return builderNewBuilder.build();
    }

    public static Weather.LifeIndex k(WatchWeatherInfo.LifeIndexInfo lifeIndexInfo) {
        Weather.LifeIndex.Builder builderNewBuilder = Weather.LifeIndex.newBuilder();
        builderNewBuilder.setPos(lifeIndexInfo.pos);
        builderNewBuilder.setLevel(w(lifeIndexInfo.level));
        builderNewBuilder.setName(w(lifeIndexInfo.name));
        builderNewBuilder.setType(lifeIndexInfo.type);
        return builderNewBuilder.build();
    }

    public static Weather.LocationResponse l(boolean z, String str, String str2, String str3, double d, double d2, String str4) {
        return Weather.LocationResponse.newBuilder().setLatitude(d).setLongitude(d2).setCanLocation(z).setProvince(w(str)).setCity(w(str2)).setDistrict(w(str3)).setAddress(w(str4)).build();
    }

    public static Weather.WeatherDetailResponse m(String str, int i, List<WatchWeatherInfo> list, WeatherBaseResponse weatherBaseResponse) {
        ObserveVO obw;
        Weather.WeatherDetailResponse.Builder builderNewBuilder = Weather.WeatherDetailResponse.newBuilder();
        builderNewBuilder.setLanguage(afp.i());
        builderNewBuilder.setLocationKey(str);
        builderNewBuilder.setErrorCode(i);
        if (list != null) {
            Weather.WeatherInfo.Builder builderNewBuilder2 = Weather.WeatherInfo.newBuilder();
            int windSpeed = (weatherBaseResponse == null || (obw = weatherBaseResponse.getWeatherSummaryVO().getObw()) == null) ? 0 : obw.getWindSpeed();
            for (WatchWeatherInfo watchWeatherInfo : list) {
                WatchAttendCity watchAttendCity = watchWeatherInfo.cityInfo;
                builderNewBuilder2.addDailyWeather(g(watchWeatherInfo));
                if (watchAttendCity != null) {
                    builderNewBuilder2.setCityCode(w(watchAttendCity.cityCode));
                    builderNewBuilder2.setCityName(ecp.a(lo4.managerApi.getCurrentConnectId()).k6(w(watchAttendCity.cityName)));
                    builderNewBuilder2.setTimeZone(w(watchAttendCity.timeZone));
                    WatchWeatherInfo.CurrentInfo currentInfo = watchWeatherInfo.currentInfo;
                    if (currentInfo != null) {
                        builderNewBuilder2.setTemp((int) Float.parseFloat(currentInfo.currentTemp));
                        builderNewBuilder2.setRealFeelTemp(currentInfo.realFeelTemp);
                        builderNewBuilder2.setWindPower(w(currentInfo.currentWindPower));
                        builderNewBuilder2.setWindDegrees(currentInfo.currentWindDegrees);
                        builderNewBuilder2.setHumidity(w(currentInfo.currentHumidity));
                        builderNewBuilder2.setUvDesc(w(currentInfo.currentUVDesc));
                        builderNewBuilder2.setUvIndex(currentInfo.currentUVIndex);
                        builderNewBuilder2.setPressure(w(currentInfo.pressure));
                        builderNewBuilder2.setVisibility(w(currentInfo.visibility));
                    }
                    builderNewBuilder2.setWindDirection(windSpeed + "");
                    builderNewBuilder2.setWeatherId(watchWeatherInfo.weatherId);
                    builderNewBuilder2.setDateTimeInMills(System.currentTimeMillis() - 10000);
                    builderNewBuilder2.setSunsetTime(Long.parseLong(watchWeatherInfo.sunsetTime));
                    builderNewBuilder2.setSunriseTime(Long.parseLong(watchWeatherInfo.sunriseTime));
                    WatchWeatherInfo.AQI aqi = watchWeatherInfo.aqi;
                    if (aqi != null) {
                        builderNewBuilder2.setAqiCO(w(aqi.aqiCO));
                        builderNewBuilder2.setAqiLevel(w(aqi.aqiLevel));
                        builderNewBuilder2.setAvgAqi(w(aqi.avgAqi));
                        builderNewBuilder2.setAqiNO(w(aqi.aqiNO));
                        builderNewBuilder2.setAqiNO2(w(aqi.aqiNO2));
                        builderNewBuilder2.setAqiO3(w(aqi.aqiO3));
                        builderNewBuilder2.setAqiPm10(w(aqi.aqiPm10));
                        builderNewBuilder2.setAqiSO(w(aqi.aqiSO));
                        builderNewBuilder2.setAvgPm25(w(aqi.avgPm25));
                    }
                    List<WatchWeatherInfo.HourWeather> list2 = watchWeatherInfo.hoursTemp;
                    if (list2 != null) {
                        for (int i2 = 0; i2 < list2.size(); i2++) {
                            WatchWeatherInfo.HourWeather hourWeather = list2.get(i2);
                            builderNewBuilder2.addHourlyWeather(j(hourWeather));
                            if (i2 == 0) {
                                builderNewBuilder2.setRainProbability(hourWeather.rain);
                            }
                        }
                    }
                    List<WatchWeatherInfo.LifeIndexInfo> list3 = watchWeatherInfo.lifeIndex;
                    if (list3 != null) {
                        Iterator<WatchWeatherInfo.LifeIndexInfo> it = list3.iterator();
                        while (it.hasNext()) {
                            builderNewBuilder2.addLifeIndex(k(it.next()));
                        }
                    }
                    List<WatchWeatherInfo.AlertInfo> list4 = watchWeatherInfo.alertInfo;
                    if (list4 != null) {
                        Iterator<WatchWeatherInfo.AlertInfo> it2 = list4.iterator();
                        while (it2.hasNext()) {
                            builderNewBuilder2.addAlertInfo(a(it2.next()));
                        }
                    }
                }
            }
            builderNewBuilder.setData(builderNewBuilder2.build());
        }
        return builderNewBuilder.build();
    }

    public static List<WatchWeatherInfo.AlertInfo> n(WeatherSummaryVO weatherSummaryVO) {
        AlertVO alert = weatherSummaryVO.getAlert();
        ArrayList arrayList = new ArrayList();
        if (alert != null && alert.getData() != null && alert.getData().size() > 0) {
            String homeDes = alert.getHomeDes();
            long jLongValue = alert.getExpireTime().longValue();
            for (AlertDataVO alertDataVO : alert.getData()) {
                WatchWeatherInfo.AlertInfo alertInfo = new WatchWeatherInfo.AlertInfo();
                alertInfo.alertsDescription = alertDataVO.getDescription();
                alertInfo.alertsContent = alertDataVO.getText();
                alertInfo.alertsLevel = alertDataVO.getLevelValue();
                alertInfo.alertsHomeDescription = homeDes;
                alertInfo.expiredTime = jLongValue;
                arrayList.add(alertInfo);
            }
        }
        return arrayList;
    }

    public static WatchWeatherInfo.AQI o(WeatherSummaryVO weatherSummaryVO) {
        WatchWeatherInfo.AQI aqi = new WatchWeatherInfo.AQI();
        AirqualityVO aq = weatherSummaryVO.getAq();
        if (aq != null) {
            aqi.aqiCO = aq.getCo() + "";
            aqi.aqiNO2 = aq.getNo2() + "";
            aqi.aqiO3 = aq.getO3() + "";
            aqi.aqiPm10 = aq.getPm10() + "";
            aqi.avgPm25 = aq.getPm25() + "";
            aqi.avgAqi = aq.getIndex() + "";
            aqi.aqiLevel = "";
        }
        return aqi;
    }

    @NotNull
    public static WatchWeatherInfo.CurrentInfo p(DailyForecastVO.ForecastData forecastData, ObserveVO observeVO) {
        WatchWeatherInfo.CurrentInfo currentInfo = new WatchWeatherInfo.CurrentInfo();
        currentInfo.dayTemp = Math.round(forecastData.getTempMax()) + "";
        currentInfo.nightTemp = Math.round(forecastData.getTempMin()) + "";
        currentInfo.currentWeatherId = observeVO.getWeatherCode();
        currentInfo.currentUVIndex = observeVO.getUvIndex();
        currentInfo.currentWindDegrees = observeVO.getWindDegree();
        currentInfo.currentTemp = Math.round(observeVO.getTemp()) + "";
        currentInfo.realFeelTemp = Math.round(observeVO.getBodyTemp()) + "";
        currentInfo.currentWindPower = observeVO.getWindPower() + "";
        currentInfo.currentHumidity = Math.round(observeVO.getHumidity()) + "";
        currentInfo.visibility = observeVO.getVisibility() + "";
        currentInfo.pressure = observeVO.getPressure() + "";
        return currentInfo;
    }

    public static List<WatchWeatherInfo.HourWeather> q(WeatherSummaryVO weatherSummaryVO) {
        HourlyForecastVO hfw = weatherSummaryVO.getHfw();
        ArrayList arrayList = new ArrayList();
        if (hfw != null && hfw.getData() != null && hfw.getData().size() > 0) {
            for (HourlyForecastVO.ForecastData forecastData : hfw.getData()) {
                WatchWeatherInfo.HourWeather hourWeather = new WatchWeatherInfo.HourWeather();
                hourWeather.hour = (forecastData.getTime() * 1000) + "";
                hourWeather.temp = Math.round(forecastData.getTemp()) + "";
                hourWeather.weatherId = forecastData.getWeatherCode();
                hourWeather.rain = String.valueOf(forecastData.getRainProbability());
                arrayList.add(hourWeather);
            }
        }
        return arrayList;
    }

    public static List<WatchWeatherInfo.LifeIndexInfo> r(WeatherSummaryVO weatherSummaryVO) {
        IndexVO index = weatherSummaryVO.getIndex();
        ArrayList arrayList = new ArrayList();
        if (index != null && index.getData() != null && index.getData().size() > 0) {
            for (IndexDataVO indexDataVO : index.getData()) {
                WatchWeatherInfo.LifeIndexInfo lifeIndexInfo = new WatchWeatherInfo.LifeIndexInfo();
                lifeIndexInfo.adLink = indexDataVO.getAdUrl();
                lifeIndexInfo.icon = indexDataVO.getIcon();
                lifeIndexInfo.level = indexDataVO.getLevel();
                lifeIndexInfo.name = indexDataVO.getName();
                lifeIndexInfo.pos = indexDataVO.getPos();
                lifeIndexInfo.type = indexDataVO.getType();
                arrayList.add(lifeIndexInfo);
            }
        }
        return arrayList;
    }

    public static WatchAttendCity s(CityVO cityVO, WeatherSummaryVO weatherSummaryVO) {
        WatchAttendCity watchAttendCity = new WatchAttendCity();
        watchAttendCity.cityCode = cityVO.getLocationKey();
        watchAttendCity.cityName = cityVO.getCityName();
        watchAttendCity.cityNameEn = cityVO.getEnName();
        watchAttendCity.countryEn = cityVO.getCountryEnName();
        watchAttendCity.provinceCn = cityVO.getSecondaryName();
        watchAttendCity.provinceEn = cityVO.getSecondaryEnName();
        watchAttendCity.parentCityCode = cityVO.getParentLocationKey();
        watchAttendCity.weatherId = weatherSummaryVO.getObw().getWeatherCode() + "";
        watchAttendCity.timeZone = (((float) TimeZone.getTimeZone(w(cityVO.getTimezone())).getRawOffset()) / 3600000.0f) + "";
        watchAttendCity.sort = cityVO.getDataSouceType();
        watchAttendCity.currentTemp = Math.round(weatherSummaryVO.getObw().getTemp()) + "";
        watchAttendCity.isLocalCity = 1;
        watchAttendCity.unit = "℃";
        if (weatherSummaryVO.getAq() != null) {
            watchAttendCity.aqiLevelStr = weatherSummaryVO.getAq().getIndex() + "";
        }
        return watchAttendCity;
    }

    public static List<WatchWeatherInfo> t(WeatherBaseResponse weatherBaseResponse) {
        WeatherSummaryVO weatherSummaryVO = weatherBaseResponse.getWeatherSummaryVO();
        CityVO cityVO = weatherBaseResponse.getCityVO();
        TimeZone timeZone = TimeZone.getTimeZone(cityVO.getTimezone());
        ArrayList arrayList = new ArrayList();
        DailyForecastVO dfw = weatherSummaryVO.getDfw();
        if (dfw != null && dfw.getData() != null && dfw.getData().size() > 0) {
            int i = -1;
            boolean z = false;
            for (DailyForecastVO.ForecastData forecastData : dfw.getData()) {
                WatchWeatherInfo watchWeatherInfo = new WatchWeatherInfo();
                watchWeatherInfo.weatherIndex = i;
                watchWeatherInfo.dayWeatherId = forecastData.getDayCode();
                watchWeatherInfo.nightWeatherId = forecastData.getNightCode();
                watchWeatherInfo.sunriseTime = forecastData.getSunriseTime() + "";
                watchWeatherInfo.sunsetTime = forecastData.getSunsetTime() + "";
                watchWeatherInfo.dateTimeInMills = forecastData.getTime();
                watchWeatherInfo.weatherId = weatherSummaryVO.getObw().getWeatherCode();
                watchWeatherInfo.currentInfo = p(forecastData, weatherSummaryVO.getObw());
                if (!z && v(forecastData, timeZone) == 0) {
                    watchWeatherInfo.hoursTemp = q(weatherSummaryVO);
                    watchWeatherInfo.lifeIndex = r(weatherSummaryVO);
                    watchWeatherInfo.aqi = o(weatherSummaryVO);
                    watchWeatherInfo.cityInfo = s(cityVO, weatherSummaryVO);
                    watchWeatherInfo.alertInfo = n(weatherSummaryVO);
                    z = true;
                }
                arrayList.add(watchWeatherInfo);
                i++;
            }
        }
        return !df3.a(arrayList) ? arrayList.subList(0, 7) : arrayList;
    }

    public static int u(int i) {
        if (i == 21) {
            return 18;
        }
        if (i == 55) {
            return 54;
        }
        if (i != 56) {
            return i;
        }
        return 57;
    }

    public static int v(DailyForecastVO.ForecastData forecastData, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(new Date(forecastData.getTime()));
        int i = calendar.get(6);
        int i2 = calendar.get(1);
        Calendar calendar2 = Calendar.getInstance(timeZone);
        int i3 = calendar2.get(6);
        int i4 = calendar2.get(1);
        f2b.c("HtWeather_WeatherDataUtil", "getFirstDailyWeatherTimeOffset() nowYear: " + i4 + "; nowDayOfYear: " + i3 + "; year: " + i2 + "; dayOfYear: " + i);
        if (i4 == i2) {
            return i3 - i;
        }
        return (i3 + ((i4 - i2) * (((i2 % 4 != 0 || i2 % 100 == 0) && i2 % 400 != 0) ? 365 : 366))) - i;
    }

    public static String w(Object obj) {
        return obj == null ? "" : String.valueOf(obj);
    }

    public static bnm x() {
        String currActiveMac = lo4.managerApi.getCurrActiveMac();
        return bnm.c(ecp.a(currActiveMac).j0(currActiveMac));
    }
}
