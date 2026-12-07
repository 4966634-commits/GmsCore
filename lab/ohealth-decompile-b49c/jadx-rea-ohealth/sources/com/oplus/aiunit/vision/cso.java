package com.oplus.aiunit.vision;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.wallet.bean.PrivacyBean;
import java.util.HashMap;

/* loaded from: classes10.dex */
public interface cso {
    @x1e("v1/c2s/protocol/privacy/queryLastPrivacyContent")
    ocd<BaseResponse<PrivacyBean>> a(@gy1 HashMap map);
}
