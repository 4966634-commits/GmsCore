package com.heytap.health.devicemanagerimpl.processor.cloundaccess.devicecloud.reponse;

import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: classes10.dex */
public class QuerySeriesListRsp {
    public List<DeviceSeriesListBean> deviceSeriesList;

    @Keep
    public static class DeviceSeriesListBean {
        public String deviceSeriesCode;
        public String deviceSeriesName;
        public int deviceType;
        public String imageUrl;
    }
}
