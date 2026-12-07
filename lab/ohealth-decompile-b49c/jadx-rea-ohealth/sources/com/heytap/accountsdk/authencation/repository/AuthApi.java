package com.heytap.accountsdk.authencation.repository;

import com.heytap.accountsdk.authencation.bean.AuthBean;
import com.heytap.accountsdk.authencation.bean.AuthType$Request;
import com.heytap.accountsdk.authencation.bean.AuthType$Response;
import com.heytap.accountsdk.authencation.bean.AuthUserInfo;
import com.oplus.aiunit.vision.bo2;
import com.oplus.aiunit.vision.gy1;
import com.oplus.aiunit.vision.x1e;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;

/* loaded from: classes8.dex */
public interface AuthApi {
    @x1e("business/authencation/valid")
    bo2<CoreResponse<AuthBean.Response>> auth(@gy1 AuthBean.Request request);

    @x1e("business/authencation/list")
    bo2<CoreResponse<AuthType$Response>> authType(@gy1 AuthType$Request authType$Request);

    @x1e("business/userinfo/mask")
    bo2<CoreResponse<AuthUserInfo.Response>> authUserInfo(@gy1 AuthUserInfo.Request request);
}
