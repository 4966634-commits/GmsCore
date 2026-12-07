package com.oplus.aiunit.vision;

import com.oplus.account.netrequest.annotation.AcIgnoreIntercept;
import com.oplus.account.netrequest.annotation.AcNeedEncrypt;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.open.core.beans.AcRefreshTokenRequest;
import com.oplus.accountsdk.open.core.beans.AcRefreshTokenResponse;
import com.oplus.accountsdk.open.core.interceptor.AcOpenCoreTokenExpiredInterceptor;
import com.oplus.accountsdk.open.core.net.bean.AcOpenAccountInfoResponse;
import com.oplus.accountsdk.open.core.net.bean.AcOpenBizAuthRequest;
import com.oplus.accountsdk.open.core.net.bean.AcOpenBizAuthResponse;
import com.oplus.accountsdk.open.core.net.bean.AcOpenBizOAuthCodeRequest;
import com.oplus.accountsdk.open.core.net.bean.AcOpenBizOAuthCodeResponse;
import com.oplus.accountsdk.open.core.net.bean.AcOpenLogoutRequest;
import com.oplus.accountsdk.open.core.net.bean.AcOpenSystemConfigData;
import com.oplus.accountsdk.open.core.net.bean.AcOpenSystemConfigRequest;
import com.oplus.accountsdk.open.core.net.bean.AcVerifyUrlConfigRequest;
import com.oplus.accountsdk.open.core.net.bean.AcVerifyUrlConfigResponse;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public interface dc {
    @x1e("config/system-configurations")
    @AcNeedEncrypt(version = "V1")
    bo2<AcSdkNetResponse<AcOpenSystemConfigData, Object>> a(@gy1 AcOpenSystemConfigRequest acOpenSystemConfigRequest);

    @x1e("/uc/v1/config/h5-sdk/webview-domain-list")
    @AcNeedEncrypt
    bo2<AcSdkNetResponse<List<String>, Object>> b();

    @sb
    @rb
    @qb
    @x1e("authorization/v1/token/refresh")
    @AcNeedEncrypt
    @ob
    @AcIgnoreIntercept({AcOpenCoreTokenExpiredInterceptor.class, qd.class})
    bo2<AcSdkNetResponse<AcRefreshTokenResponse, Object>> c(@xq8 Map<String, String> map, @gy1 AcRefreshTokenRequest acRefreshTokenRequest);

    @x1e("config/business-url-configurations")
    @AcNeedEncrypt(version = "V1")
    bo2<AcSdkNetResponse<AcVerifyUrlConfigResponse, Object>> d(@gy1 AcVerifyUrlConfigRequest acVerifyUrlConfigRequest);

    @x1e("uc/v1/user-info/query-detail")
    @AcNeedEncrypt
    @ob
    bo2<AcSdkNetResponse<AcOpenAccountInfoResponse, Object>> e(@xq8 Map<String, String> map);

    @x1e("authorization/v1/token/refresh-no-service")
    @s9
    @ob
    bo2<AcSdkNetResponse<String, Object>> f();

    @x1e("oauth/v1/oauth2/auth")
    @pb
    @AcNeedEncrypt
    bo2<AcSdkNetResponse<AcOpenBizOAuthCodeResponse, Object>> g(@xq8 Map<String, String> map, @gy1 AcOpenBizOAuthCodeRequest acOpenBizOAuthCodeRequest);

    @x1e("authorization/v1/token/authorize")
    @pb
    @AcNeedEncrypt
    @ob
    bo2<AcSdkNetResponse<AcOpenBizAuthResponse, Object>> h(@xq8 Map<String, String> map, @gy1 AcOpenBizAuthRequest acOpenBizAuthRequest);

    @x1e("identity/v1/authn/logout")
    @AcNeedEncrypt(version = "V1")
    @ob
    bo2<AcSdkNetResponse<String, Object>> i(@xq8 Map<String, String> map, @gy1 AcOpenLogoutRequest acOpenLogoutRequest);
}
