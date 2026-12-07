package com.oplus.aiunit.vision;

import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import com.oplus.accountsdk.base.account.refresh.api.bean.AcRefreshTokenRequest;
import com.oplus.accountsdk.base.account.refresh.api.bean.AcRefreshTokenResponse;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import java.util.Map;

/* loaded from: classes11.dex */
public interface wi {
    @x1e("authorization/v1/token/refresh")
    @AcNeedEncrypt
    bo2<AcSdkNetResponse<AcRefreshTokenResponse, Object>> a(@xq8 Map<String, String> map, @gy1 AcRefreshTokenRequest acRefreshTokenRequest);
}
