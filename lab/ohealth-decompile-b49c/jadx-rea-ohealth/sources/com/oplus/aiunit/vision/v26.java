package com.oplus.aiunit.vision;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.processor.cloundaccess.reponse.ProductCategoryRsp;

/* loaded from: classes2.dex */
public interface v26 {
    @x1e("v1/c2s/device/new/queryDeviceModelDetail")
    ocd<BaseResponse<o06>> a(@gy1 Object obj);

    @x1e("v1/c2s/device/new/queryDeviceList")
    ocd<BaseResponse<ProductCategoryRsp>> b(@gy1 Object obj);
}
