package com.oplus.aiunit.vision;

import com.heytap.health.account.oppo.LoginBean;
import com.heytap.health.account.oppo.OppoAccountBean;
import com.heytap.health.network.core.BaseResponse;
import java.util.HashMap;

/* loaded from: classes8.dex */
public interface mm {
    @x1e("v1/c2s/account/queryAccountInfo")
    ocd<BaseResponse<OppoAccountBean>> a(@gy1 HashMap map);

    @x1e("v1/c2s/account/login")
    ocd<BaseResponse<LoginBean>> b(@gy1 HashMap map);
}
