package com.oplus.aiunit.vision;

import com.heytap.health.network.api.request.AirPressureRequest;
import com.heytap.health.network.api.response.Altitude;
import com.heytap.health.network.core.BaseResponse;

/* loaded from: classes10.dex */
public interface hcp {
    @x1e("v1/c2s/weather/queryCurrentAltitude")
    ocd<BaseResponse<Altitude>> a(@gy1 AirPressureRequest airPressureRequest);
}
