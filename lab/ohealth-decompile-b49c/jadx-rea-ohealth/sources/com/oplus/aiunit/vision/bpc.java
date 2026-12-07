package com.oplus.aiunit.vision;

import com.heytap.health.network.core.BaseResponse;
import com.heytap.health.wallet.healthcloud.response.RfFileDownloadRsp;
import java.util.HashMap;

/* loaded from: classes10.dex */
public interface bpc {
    @x1e("v1/c2s/common/queryNfcFile")
    ocd<BaseResponse<RfFileDownloadRsp>> a(@gy1 HashMap map);
}
