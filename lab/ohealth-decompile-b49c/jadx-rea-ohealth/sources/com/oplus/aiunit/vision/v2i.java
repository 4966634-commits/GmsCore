package com.oplus.aiunit.vision;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.network.core.WeatherBaseResponse;
import com.heytap.wearable.watch.weather.bean.UltraVioleResponseData;
import okhttp3.RequestBody;

/* loaded from: classes7.dex */
public interface v2i {
    @x1e("/weather/fusion/data/v1")
    ocd<f1h<WeatherBaseResponse>> a(@gy1 RequestBody requestBody);

    @x1e("v1/c2s/weather/queryWeatherSummary")
    ocd<BaseResponse<UltraVioleResponseData>> b(@gy1 RequestBody requestBody);
}
