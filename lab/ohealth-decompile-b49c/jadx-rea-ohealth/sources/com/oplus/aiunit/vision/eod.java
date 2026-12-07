package com.oplus.aiunit.vision;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.watch0.watchface.business.main.bean.ResourceRequestBean;
import com.heytap.health.watch0.watchface.business.main.bean.ResourceResultBean;
import com.heytap.health.watch0.watchface.business.main.bean.WatchDetailInfo;
import com.heytap.health.watch0.watchface.business.main.bean.WatchFaceFindResponse;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public interface eod {
    @x1e("v1/c2s/device/new/queryDeviceModelDetail")
    ocd<BaseResponse<WatchDetailInfo>> a(@gy1 Map<String, String> map);

    @x1e("v1/c2s/dial/queryDialPackageList")
    ocd<BaseResponse<List<ResourceResultBean>>> b(@gy1 List<ResourceRequestBean> list);

    @x1e("v1/c2s/dial/queryDialDetailList")
    ocd<BaseResponse<WatchFaceFindResponse>> c(@gy1 Map<String, Object> map);
}
