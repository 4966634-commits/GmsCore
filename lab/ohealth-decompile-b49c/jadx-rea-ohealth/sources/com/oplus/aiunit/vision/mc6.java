package com.oplus.aiunit.vision;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.sleep.disturb.bean.AppTypeRspItem;
import java.util.List;

/* loaded from: classes11.dex */
public interface mc6 {
    @x1e("v1/c2s/health/queryAppPackageList")
    ocd<BaseResponse<List<AppTypeRspItem>>> a(@gy1 Object obj);
}
