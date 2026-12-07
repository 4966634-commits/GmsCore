package com.oplus.aiunit.vision;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.network.overseas.exchangeKey.bean.AsymmetricEncryptionBean;
import java.util.Map;

/* loaded from: classes10.dex */
public interface gp0 {
    @x1e("v1/c2s/encrypt/exchangeSymmetricKey")
    ocd<BaseResponse<AsymmetricEncryptionBean>> a(@gy1 Map map);
}
