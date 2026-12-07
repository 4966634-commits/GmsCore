package com.oplus.aiunit.vision;

import com.heytap.webview.extension.jsapi.JsApiRegister;
import com.oplus.accountsdk.open.core.third.executor.AcOpenGgLoginExecutor;
import com.oplus.accountsdk.open.core.third.executor.AcOpenOpIsLoginExecutor;
import com.oplus.accountsdk.open.core.third.executor.AcOpenOpLoginExecutor;
import com.oplus.accountsdk.open.core.third.executor.AcOpenThirdConfigExecutor;
import com.oplus.accountsdk.open.core.third.executor.AcOpenThirdLoginSupportExecutor;
import com.oplus.accountsdk.open.core.web.executor.AcOpenCancelAccountExecutor;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetClientContextExecutor;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetCurrentDomainExecutor;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetEnvInfoExecutor;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetIdTokenExecutor;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTrustedDeviceSdkToken;
import com.oplus.accountsdk.open.core.web.executor.AcOpenInvalidTokenExecutor;
import com.oplus.accountsdk.open.core.web.executor.AcOpenRefreshTokenExecutor;
import com.oplus.accountsdk.open.core.web.executor.AcOpenRefreshUserinfoExecutor;
import com.oplus.accountsdk.open.core.web.executor.AcOpenScreenSecureExecutor;
import com.oplus.accountsdk.open.core.web.executor.AcOpenSetTokenExecutor;
import com.oplus.accountsdk.open.core.web.executor.GetClientHeaderV3Executor;
import com.oplus.accountsdk.open.core.web.executor.GetDUIDExecutor;

/* loaded from: classes11.dex */
public final class sc8 {
    public static final void a() {
        JsApiRegister jsApiRegister = JsApiRegister.INSTANCE;
        jsApiRegister.registerJsApiExecutor("accountExternalSdk.isOpLogin", AcOpenOpIsLoginExecutor.class);
        jsApiRegister.registerJsApiExecutor("accountExternalSdk.getSupportThirdLoginTypes", AcOpenThirdLoginSupportExecutor.class);
        jsApiRegister.registerJsApiExecutor("accountExternalSdk.ggLoginAndAuth", AcOpenGgLoginExecutor.class);
        jsApiRegister.registerJsApiExecutor("accountExternalSdk.getThirdPartyConfig", AcOpenThirdConfigExecutor.class);
        jsApiRegister.registerJsApiExecutor("accountExternalSdk.opLoginAndAuth", AcOpenOpLoginExecutor.class);
        jsApiRegister.registerJsApiExecutor("account.getTrustedDeviceSdkToken", AcOpenGetTrustedDeviceSdkToken.class);
        jsApiRegister.registerJsApiExecutor("account.getEnvInfo", AcOpenGetEnvInfoExecutor.class);
        jsApiRegister.registerJsApiExecutor("vip.forbidScreenShot", AcOpenScreenSecureExecutor.class);
        jsApiRegister.registerJsApiExecutor("vip.getClientContext", AcOpenGetClientContextExecutor.class);
        jsApiRegister.registerJsApiExecutor("vip.getToken", AcOpenGetTokenExecutor.class);
        jsApiRegister.registerJsApiExecutor("account.get_duid", GetDUIDExecutor.class);
        jsApiRegister.registerJsApiExecutor("accountExternalSdk.invalidToken", AcOpenInvalidTokenExecutor.class);
        jsApiRegister.registerJsApiExecutor("account.refreshToken", AcOpenRefreshTokenExecutor.class);
        jsApiRegister.registerJsApiExecutor("account.CancelAccount", AcOpenCancelAccountExecutor.class);
        jsApiRegister.registerJsApiExecutor("accountExternalSdk.setToken", AcOpenSetTokenExecutor.class);
        jsApiRegister.registerJsApiExecutor("account.refreshUserinfo", AcOpenRefreshUserinfoExecutor.class);
        jsApiRegister.registerJsApiExecutor("account.getClientHeader", GetClientHeaderV3Executor.class);
        jsApiRegister.registerJsApiExecutor("account.getIdToken", AcOpenGetIdTokenExecutor.class);
        jsApiRegister.registerJsApiExecutor("account.getCurrentDomain", AcOpenGetCurrentDomainExecutor.class);
    }
}
