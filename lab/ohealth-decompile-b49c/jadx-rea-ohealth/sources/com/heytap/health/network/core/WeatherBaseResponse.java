package com.heytap.health.network.core;

import androidx.annotation.Keep;
import com.allawn.weather.common.vo.CityVO;
import com.allawn.weather.common.vo.WeatherSummaryVO;
import java.util.List;

@Keep
/* loaded from: classes10.dex */
public class WeatherBaseResponse {
    List<CityVO> citySearchList;
    CityVO cityVO;
    WeatherSummaryVO weatherSummaryVO;

    public List<CityVO> getCitySearchList() {
        return this.citySearchList;
    }

    public CityVO getCityVO() {
        return this.cityVO;
    }

    public WeatherSummaryVO getWeatherSummaryVO() {
        return this.weatherSummaryVO;
    }

    public void setWeatherSummaryVO(WeatherSummaryVO weatherSummaryVO) {
        this.weatherSummaryVO = weatherSummaryVO;
    }
}
