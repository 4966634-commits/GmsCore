package com.heytap.wearable.watch.weather.bean;

import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: classes7.dex */
public class UltraVioleBean {
    public long expireTime;
    public long forecastTime;
    public List<UltravioletItem> hourlyWeatherForecastDetailList;
    public long sunriseTime;
    public long sunsetTime;

    public UltraVioleBean() {
    }

    public UltraVioleBean(long j, long j2, List<UltravioletItem> list, long j3, long j4) {
        this.forecastTime = j;
        this.expireTime = j2;
        this.hourlyWeatherForecastDetailList = list;
        this.sunriseTime = j3;
        this.sunsetTime = j4;
    }
}
