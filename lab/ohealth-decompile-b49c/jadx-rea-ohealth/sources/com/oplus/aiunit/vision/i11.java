package com.oplus.aiunit.vision;

import com.heytap.health.band.bean.DialListBean;
import com.heytap.health.band.bean.DialOnlineBean;
import com.heytap.health.band.bean.DialTypeListBean;
import com.heytap.health.network.core.BaseResponse;
import java.util.HashMap;

/* loaded from: classes8.dex */
public interface i11 {
    @x1e("v1/c2s/dial/queryDialDetailV2")
    ocd<BaseResponse<DialOnlineBean>> a(@gy1 HashMap map);

    @x1e("v1/c2s/dial/queryDialTypeList")
    ocd<BaseResponse<DialTypeListBean>> b(@gy1 HashMap map);

    @x1e("v1/c2s/dial/queryDialListV2")
    ocd<BaseResponse<DialListBean>> c(@gy1 HashMap map);
}
