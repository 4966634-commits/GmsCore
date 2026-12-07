package com.oplus.aiunit.vision;

import com.heytap.health.main.protocol.ProtocolUpdateBean;
import com.heytap.health.network.core.BaseResponse;
import java.util.HashMap;

/* loaded from: classes8.dex */
public interface ol0 {
    @x1e("v1/c2s/protocol/privacy/queryPrivacyVersionV2")
    ocd<BaseResponse<ProtocolUpdateBean>> a(@gy1 HashMap map);
}
