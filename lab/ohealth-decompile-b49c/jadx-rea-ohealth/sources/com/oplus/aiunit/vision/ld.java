package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.beans.AcRefreshTokenResponse;
import com.oplus.accountsdk.open.core.beans.AcTokenBean;
import com.oplus.accountsdk.open.core.config.AcOpenCoreConfig;
import com.oplus.accountsdk.open.core.constants.AcOpenResponseEnum;
import com.oplus.accountsdk.open.core.constants.AcOpenTraceConstant$RefreshTokenNetScene;
import com.oplus.accountsdk.open.core.net.bean.AcOpenAccountInfoResponse;
import com.oplus.accountsdk.open.core.net.bean.AcOpenBizAuthResponse;
import com.oplus.accountsdk.open.core.net.bean.AcOpenBizOAuthCodeResponse;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountInfo;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;
import com.oplus.accountsdk.open.core.web.IOpenWebViewCallback;
import com.oplus.accountsdk.open.core.web.WebViewOpenResultReceiver;
import com.oplus.aiunit.vision.rd;
import com.platform.account.webview.api.IWebViewCallback;
import com.platform.account.webview.api.config.WebViewConfig;
import com.platform.usercenter.ac.env.AccountUrlManager;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.AcAuthResponse;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import java.security.cert.CertificateException;
import java.util.List;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes11.dex */
public class ld {
    public final rd a;

    public class a implements IWebViewCallback {
        public a() {
        }

        @Override // com.platform.account.webview.api.IWebViewCallback
        public void onError(int i, String str) {
        }

        @Override // com.platform.account.webview.api.IWebViewCallback
        public void onSuccess(String str) {
        }
    }

    public class b implements IOpenWebViewCallback {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ AcOpenCoreSourceInfo c;

        public b(Context context, String str, AcOpenCoreSourceInfo acOpenCoreSourceInfo) {
            this.a = context;
            this.b = str;
            this.c = acOpenCoreSourceInfo;
        }

        @Override // com.oplus.accountsdk.open.core.web.IOpenWebViewCallback
        public void onError(int i, String str, List<String> list) {
            AcLogUtil.e("AcOpenCoreAccountHelper", "openLoginWeb_onError, " + String.format("errorCode = %s, message = %s", Integer.valueOf(i), str));
            ee.v(this.a).A(this.b, this.c.getAppTraceId(), li.d("fail", i + "", str));
            for (String str2 : list) {
                di.f(this.a).i(this.b, str2, AcSdkNetResponse.createError(AcOpenResponseEnum.LOGIN_FAIL_ERROR.getCode(), "openLoginWeb_onError " + i + "_" + str, ""));
            }
        }

        @Override // com.oplus.accountsdk.open.core.web.IOpenWebViewCallback
        public void onSuccess(String str) {
            ee.v(this.a).A(this.b, this.c.getAppTraceId(), li.d("success", "", ""));
            AcLogUtil.i("AcOpenCoreAccountHelper", "data= " + str, AcLogUtil.enableDebug());
            AcLogUtil.d("AcOpenCoreAccountHelper", "openLoginWeb_onSuccess data is null= " + TextUtils.isEmpty(str));
        }
    }

    public static class c {
        public static final ld a = new ld(null);
    }

    public /* synthetic */ ld(a aVar) {
        this();
    }

    public static ld q() {
        return c.a;
    }

    public AcSdkNetResponse<AcAuthResponse, Object> i(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo, String str) {
        try {
            AcLogUtil.i("AcOpenCoreAccountHelper", "authTokenNet invoke appId=" + acOpenCoreSourceInfo.getAppId() + " traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
            AcSdkNetResponse<AcAuthResponse, Object> acSdkNetResponseK = k(context, acOpenCoreSourceInfo, str);
            if (acSdkNetResponseK.isSuccess()) {
                AcLogUtil.i("AcOpenCoreAccountHelper", "authToken_authTokenRequestCommon is Success");
                return acSdkNetResponseK;
            }
            AcLogUtil.d("AcOpenCoreAccountHelper", "authToken_authTokenRequestCommon fail, code= " + acSdkNetResponseK.getCode());
            return AcSdkNetResponse.createError(acSdkNetResponseK.getCode(), "authToken_authTokenRequestCommon fail," + acSdkNetResponseK.getErrorMessage(), acSdkNetResponseK.getNetMessage() != null ? acSdkNetResponseK.getNetMessage() : "");
        } catch (Exception e) {
            AcLogUtil.e("AcOpenCoreAccountHelper", "authToken_exception == " + e.getMessage());
            AcOpenResponseEnum acOpenResponseEnum = AcOpenResponseEnum.AUTH_FAIL_ERROR;
            return AcSdkNetResponse.createError(acOpenResponseEnum.getCode(), "authToken_exception," + acOpenResponseEnum.getRemark(), "");
        }
    }

    public final AcSdkNetResponse<AcAuthResponse, Object> j(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo) throws PackageManager.NameNotFoundException, CertificateException {
        AcLogUtil.i("AcOpenCoreAccountHelper", "authTokenRequestCommon invoke traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
        AcSdkNetResponse<AcOpenBizAuthResponse, Object> acSdkNetResponseA = wc.a(context, acOpenCoreSourceInfo);
        if (!acSdkNetResponseA.isSuccess()) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "authTokenRequestCommon_authApi acApiResponse is fail");
            return AcSdkNetResponse.createError(acSdkNetResponseA.getCode(), "authTokenRequestCommon_authApi acApiResponse is fail, msg = " + acSdkNetResponseA.getErrorMessage(), acSdkNetResponseA.getNetMessage() != null ? acSdkNetResponseA.getNetMessage() : "");
        }
        if (acSdkNetResponseA.getData() == null) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "authTokenRequestCommon_authApi acApiResponse_getData is null");
            return AcSdkNetResponse.createError(AcOpenResponseEnum.AUTH_RESULT_DATE_IS_NULL.getCode(), "authTokenRequestCommon_authApi acApiResponse data is null", "");
        }
        AcTokenBean bizToken = acSdkNetResponseA.getData().getBizToken();
        if (bizToken == null) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "authTokenRequestCommon_authApi_data bizToken is null");
            return AcSdkNetResponse.createError(AcOpenResponseEnum.CODE_PARAMS_ERROR.getCode(), "authTokenRequestCommon_authApi_data bizToken is null", "");
        }
        AcLogUtil.i("AcOpenCoreAccountHelper", "authTokenRequestCommon_authApi_data has bizToken");
        String strF = dg.f(context, context.getPackageName());
        AcLogUtil.i("AcOpenCoreAccountHelper", "authTokenRequestCommon_saveAuthToken finish");
        return AcSdkNetResponse.createSuccess(new AcAuthResponse(bizToken.getIdToken(), bizToken.getAccessToken(), bizToken.getRefreshToken(), strF, AcOpenStorageHelper.getInstance(context).getDeviceId(), "", bizToken.getAccessTokenExp(), bizToken.getRefreshTokenExp(), bizToken.getAccessTokenRfAdv(), bizToken.getRefreshTokenRfAdv()));
    }

    public final AcSdkNetResponse<AcAuthResponse, Object> k(final Context context, final AcOpenCoreSourceInfo acOpenCoreSourceInfo, String str) {
        return (AcSdkNetResponse) this.a.a(acOpenCoreSourceInfo.getAppId(), acOpenCoreSourceInfo.getAppTraceId(), context, fi.b(str), new rd.a() { // from class: com.oplus.aiunit.vision.hd
            @Override // com.oplus.aiunit.vision.rd.a
            public final Map a(Object obj, long j) {
                AcSdkNetResponse acSdkNetResponse = (AcSdkNetResponse) obj;
                return fi.a((acSdkNetResponse == null || !acSdkNetResponse.isSuccess()) ? "fail" : "success", acSdkNetResponse != null ? String.valueOf(acSdkNetResponse.getCode()) : "", acSdkNetResponse != null ? acSdkNetResponse.getErrorMessage() : "");
            }
        }, new rd.b() { // from class: com.oplus.aiunit.vision.id
            @Override // com.oplus.aiunit.vision.rd.b
            public final Object execute() {
                return this.a.j(context, acOpenCoreSourceInfo);
            }
        });
    }

    public synchronized Intent l(Context context, String str, AcOpenCoreSourceInfo acOpenCoreSourceInfo, o9<AcSdkNetResponse<AcAuthResponse, Object>> o9Var) {
        Intent intentG;
        ee.v(context).k(acOpenCoreSourceInfo.getAppId(), acOpenCoreSourceInfo.getAppTraceId(), li.c(str));
        String appId = acOpenCoreSourceInfo.getAppId();
        String str2 = AccountUrlManager.getH5StaticUrl() + "v3/sdk/login";
        w(context, appId, acOpenCoreSourceInfo.getBizTraceId(), o9Var);
        WebViewConfig webViewConfig = new WebViewConfig();
        webViewConfig.setIsPanel(false);
        webViewConfig.setUrl(str2);
        AcLogUtil.i("AcOpenCoreAccountHelper", "buildLoginWebIntent _traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
        Bundle bundle = new Bundle();
        bundle.putString("extra_source_info", ib.d(acOpenCoreSourceInfo));
        bundle.putString("extra_web_scene", str);
        webViewConfig.setExtras(bundle);
        Context applicationContext = context.getApplicationContext();
        intentG = di.f(applicationContext).g(appId, acOpenCoreSourceInfo.getBizTraceId(), webViewConfig, null, new a());
        intentG.setComponent(null);
        intentG.setAction("com.usercenter.action.activity.SDK_CORE_LOGIN");
        intentG.setPackage(applicationContext.getPackageName());
        intentG.addFlags(536870912);
        intentG.putExtra("TRACEID_CALLBACK_KEY", acOpenCoreSourceInfo.getBizTraceId());
        intentG.putExtra(AcResultHelper.KEY_SDK_RESULT_RECEIVER, new WebViewOpenResultReceiver(new b(context, appId, acOpenCoreSourceInfo), null));
        return intentG;
    }

    public void m(Context context) {
        AcLogUtil.d("AcOpenCoreAccountHelper", "cleanAccountAndNetCache");
        AcOpenStorageHelper.getInstance(context).cleanAllDB();
        AcOpenCoreConfig acOpenCoreConfigA = bd.c().a();
        AcOpenCoreNetworkUtil.getInstance(context).setUserRegion((acOpenCoreConfigA == null || TextUtils.isEmpty(acOpenCoreConfigA.getCountry())) ? "" : acOpenCoreConfigA.getCountry());
        pd.a(context);
    }

    public AcSdkNetResponse<AcAccountInfo, Object> n(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo, boolean z) {
        AcSdkNetResponse<AcAccountInfo, Object> acSdkNetResponseP = p(context, acOpenCoreSourceInfo, z);
        if (acSdkNetResponseP.isSuccess()) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "getAccountInfo_ getAccountInfoRequestCommon isSuccess");
            return acSdkNetResponseP;
        }
        AcLogUtil.i("AcOpenCoreAccountHelper", "getAccountInfo_ getAccountInfoRequestCommon is fail ");
        return AcSdkNetResponse.createError(acSdkNetResponseP.getCode(), "getAccountInfo fail," + acSdkNetResponseP.getErrorMessage(), acSdkNetResponseP.getNetMessage() != null ? acSdkNetResponseP.getNetMessage() : "");
    }

    public final AcSdkNetResponse<AcAccountInfo, Object> o(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo, boolean z) {
        String appId = acOpenCoreSourceInfo.getAppId();
        AcLogUtil.i("AcOpenCoreAccountHelper", "getAccountInfoRequestCommon invoke appId=" + appId + " traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
        if (!AcOpenStorageHelper.getInstance(context).hasLoginState()) {
            AcLogUtil.e("AcOpenCoreAccountHelper", "refreshAccountToken_acOpenAccountToken is null");
            return AcSdkNetResponse.createError(ResponseEnum.ERROR_NOT_AUTH.getCode(), "refreshAccountToken_ acOpenAccountToken = null", "");
        }
        if (!z) {
            AcOpenAccountInfo acOpenAccountInfo = AcOpenStorageHelper.getInstance(context).getAcOpenAccountInfo();
            if (acOpenAccountInfo != null && !TextUtils.isEmpty(acOpenAccountInfo.getClassifyByAge())) {
                AcLogUtil.i("AcOpenCoreAccountHelper", "getAccountInfoRequestCommon_ return local db");
                return AcSdkNetResponse.createSuccess(kh.b(acOpenAccountInfo));
            }
            AcLogUtil.i("AcOpenCoreAccountHelper", "getAccountInfoRequestCommon_ forceRefresh is false,but not return local");
        }
        AcLogUtil.i("AcOpenCoreAccountHelper", "getAccountInfoRequestCommon_ forceRefresh start net request");
        AcSdkNetResponse<AcOpenAccountInfoResponse, Object> acSdkNetResponseA = gc.a(context, appId, acOpenCoreSourceInfo);
        if (!acSdkNetResponseA.isSuccess()) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "getAccountInfoRequestCommon_infoApi userProfileInfo is Fail");
            return AcSdkNetResponse.createError(acSdkNetResponseA.getCode(), "getAccountInfoRequestCommon_infoApi userProfileInfo is Fail", acSdkNetResponseA.getNetMessage() != null ? acSdkNetResponseA.getNetMessage() : "");
        }
        if (acSdkNetResponseA.getData() == null) {
            AcLogUtil.e("AcOpenCoreAccountHelper", "getAccountInfoRequestCommon_ AcOpenAccountInfoRequestImpl getData null");
            return AcSdkNetResponse.createError(AcOpenResponseEnum.INFO_RESULT_DATE_IS_NULL.getCode(), "getAccountInfoRequestCommon_infoApi userProfileInfo data is null", "");
        }
        AcOpenAccountInfo acOpenAccountInfoA = kh.a(acSdkNetResponseA.getData());
        acOpenAccountInfoA.setLastRequestTimestamp(System.currentTimeMillis());
        AcOpenStorageHelper.getInstance(context).saveAcOpenAccountInfo(acOpenAccountInfoA);
        AcAccountInfo acAccountInfoB = kh.b(acOpenAccountInfoA);
        pd.d(context, String.valueOf(acAccountInfoB.hashCode()), AcBaseConstants.b.c);
        AcLogUtil.i("AcOpenCoreAccountHelper", "getAccountInfoRequestCommon_ AcOpenAccountInfoRequestImpl saveAcOpenAccountInfo finish");
        return AcSdkNetResponse.createSuccess(acAccountInfoB);
    }

    public final AcSdkNetResponse<AcAccountInfo, Object> p(final Context context, final AcOpenCoreSourceInfo acOpenCoreSourceInfo, final boolean z) {
        return (AcSdkNetResponse) this.a.a(acOpenCoreSourceInfo.getAppId(), acOpenCoreSourceInfo.getAppTraceId(), context, ii.b(), new rd.a() { // from class: com.oplus.aiunit.vision.jd
            @Override // com.oplus.aiunit.vision.rd.a
            public final Map a(Object obj, long j) {
                AcSdkNetResponse acSdkNetResponse = (AcSdkNetResponse) obj;
                return ii.a((acSdkNetResponse == null || !acSdkNetResponse.isSuccess()) ? "fail" : "success", acSdkNetResponse != null ? String.valueOf(acSdkNetResponse.getCode()) : "", acSdkNetResponse != null ? acSdkNetResponse.getErrorMessage() : "");
            }
        }, new rd.b() { // from class: com.oplus.aiunit.vision.kd
            @Override // com.oplus.aiunit.vision.rd.b
            public final Object execute() {
                return this.a.o(context, acOpenCoreSourceInfo, z);
            }
        });
    }

    public AcSdkNetResponse<AcOpenBizOAuthCodeResponse, Object> r(final Context context, final AcOpenCoreSourceInfo acOpenCoreSourceInfo, final String str, final String str2, final String str3) {
        return (AcSdkNetResponse) this.a.a(acOpenCoreSourceInfo.getAppId(), acOpenCoreSourceInfo.getAppTraceId(), context, ni.b(str2), new rd.a() { // from class: com.oplus.aiunit.vision.fd
            @Override // com.oplus.aiunit.vision.rd.a
            public final Map a(Object obj, long j) {
                AcSdkNetResponse acSdkNetResponse = (AcSdkNetResponse) obj;
                return ni.a((acSdkNetResponse == null || !acSdkNetResponse.isSuccess()) ? "fail" : "success", acSdkNetResponse != null ? String.valueOf(acSdkNetResponse.getCode()) : "", acSdkNetResponse != null ? acSdkNetResponse.getErrorMessage() : "");
            }
        }, new rd.b() { // from class: com.oplus.aiunit.vision.gd
            @Override // com.oplus.aiunit.vision.rd.b
            public final Object execute() {
                return this.a.v(context, acOpenCoreSourceInfo, str, str2, str3);
            }
        });
    }

    public void s(Context context, String str) {
        m(context);
        x(context, str);
    }

    public final AcSdkNetResponse<AcOpenAccountToken, Object> t(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo, String str) {
        String str2;
        AcLogUtil.i("AcOpenCoreAccountHelper", "refreshAccountToken invoke  traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
        if (!AcOpenStorageHelper.getInstance(context).hasLoginState()) {
            AcLogUtil.e("AcOpenCoreAccountHelper", "refreshAccountToken_acOpenAccountToken is null");
            return AcSdkNetResponse.createError(ResponseEnum.ERROR_NOT_AUTH.getCode(), "refreshAccountToken_ acOpenAccountToken = null", "");
        }
        AcOpenStorageHelper acOpenStorageHelper = AcOpenStorageHelper.getInstance(context);
        String deviceId = acOpenStorageHelper.getDeviceId();
        String ssoid = acOpenStorageHelper.getSsoid();
        String primaryToken = acOpenStorageHelper.getPrimaryToken();
        String refreshTicket = acOpenStorageHelper.getRefreshTicket();
        AcSdkNetResponse<AcRefreshTokenResponse, Object> acSdkNetResponseA = jg.a(context, acOpenCoreSourceInfo, deviceId, ssoid, str);
        if (TextUtils.equals(str, AcOpenTraceConstant$RefreshTokenNetScene.CONVERT.scene)) {
            AcOpenStorageHelper.getInstance(context).deleteOldAccountTokenAndInfo(ssoid);
            AcLogUtil.i("AcOpenCoreAccountHelper", "convertAccountToken_deleteOldAccountTokenAndInfo finish");
        }
        if (!acSdkNetResponseA.isSuccess()) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "refreshAccountToken_AcOpenRefreshTokenRequestImpl is fail,code=" + acSdkNetResponseA.getCode());
            return AcSdkNetResponse.createError(acSdkNetResponseA.getCode(), "refreshAccountToken_AcOpenRefreshTokenRequestImpl_fail " + acSdkNetResponseA.getErrorMessage(), acSdkNetResponseA.getNetMessage() != null ? acSdkNetResponseA.getNetMessage() : "");
        }
        if (acSdkNetResponseA.getData() == null) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "convertAccountToken_convertApi_fail  data is null");
            return AcSdkNetResponse.createError(AcOpenResponseEnum.CONVERT_RESULT_DATE_IS_NULL.getCode(), "convertAccountToken_convertApi_fail data is null", "");
        }
        AcLogUtil.i("AcOpenCoreAccountHelper", "refreshAccountToken_AcOpenRefreshTokenRequestImpl token success");
        AcOpenAccountToken acOpenAccountToken = AcOpenStorageHelper.getInstance(context).getAcOpenAccountToken();
        AcTokenBean acTokenBean = acOpenAccountToken != null ? new AcTokenBean(acOpenAccountToken.getIdToken(), acOpenAccountToken.getAccessToken(), acOpenAccountToken.getRefreshToken(), null, null, null, null) : null;
        AcTokenBean acTokenBean2 = acSdkNetResponseA.getData().v3TokenResp;
        if (acTokenBean2 != null) {
            acTokenBean = acTokenBean2;
        }
        if (acTokenBean == null) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "convertAccountToken_convertApi_fail v3TokenResp and accountToken is null");
            return AcSdkNetResponse.createError(AcOpenResponseEnum.CONVERT_RESULT_DATE_IS_NULL.getCode(), "convertAccountToken_convertApi_fail v3TokenResp and accountToken is null", "");
        }
        String idToken = acTokenBean.getIdToken();
        String accessToken = acTokenBean.getAccessToken();
        String refreshToken = acTokenBean.getRefreshToken();
        if (acSdkNetResponseA.getData().secondaryTokenMap != null) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "refreshAccountToken_AcOpenRefreshTokenRequestImpl secondaryTokenMap is not null");
            str2 = acSdkNetResponseA.getData().secondaryTokenMap.get(context.getPackageName());
        } else {
            str2 = "";
        }
        if (!TextUtils.isEmpty(acSdkNetResponseA.getData().deviceId)) {
            deviceId = acSdkNetResponseA.getData().deviceId;
        }
        String str3 = deviceId;
        if (TextUtils.isEmpty(idToken)) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "convertAccountToken_convertApi_fail idToken  is null");
            return AcSdkNetResponse.createError(AcOpenResponseEnum.CONVERT_RESULT_ID_TOKEN_ERROR.getCode(), "convertAccountToken_convertApi_fail idToken  is null", "");
        }
        if (TextUtils.isEmpty(accessToken)) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "convertAccountToken_convertApi_fail accessToken  is null");
            return AcSdkNetResponse.createError(AcOpenResponseEnum.CONVERT_RESULT_ACCESS_TOKEN_ERROR.getCode(), "convertAccountToken_convertApi_fail accessToken  is null", "");
        }
        if (TextUtils.isEmpty(refreshToken)) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "convertAccountToken_convertApi_fail refreshToken  is null");
            return AcSdkNetResponse.createError(AcOpenResponseEnum.CONVERT_RESULT_REFRESH_TOKEN_ERROR.getCode(), "convertAccountToken_convertApi_fail refreshToken  is null", "");
        }
        if (TextUtils.isEmpty(str3)) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "convertAccountToken_convertApi_fail deviceId  is null");
            return AcSdkNetResponse.createError(AcOpenResponseEnum.CONVERT_RESULT_DEVICE_ID_ERROR.getCode(), "convertAccountToken_convertApi_fail deviceId  is null", "");
        }
        if (TextUtils.isEmpty(str2)) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "convertAccountToken_convertApi_fail secondaryToken  is null");
            return AcSdkNetResponse.createError(AcOpenResponseEnum.CONVERT_RESULT_SECONDARY_TOKEN_ERROR.getCode(), "convertAccountToken_convertApi_fail secondaryToken  is null", "");
        }
        AcOpenAccountToken acOpenAccountToken2 = new AcOpenAccountToken(ssoid, idToken, accessToken, refreshToken, str2, primaryToken, refreshTicket, str3);
        AcOpenStorageHelper.getInstance(context).saveAccountToken(acOpenAccountToken2);
        AcLogUtil.i("AcOpenCoreAccountHelper", "refreshAccountToken_AcOpenRefreshTokenRequestImpl saveAccountToken finish");
        return AcSdkNetResponse.createSuccess(acOpenAccountToken2);
    }

    public AcSdkNetResponse<AcOpenAccountToken, Object> u(final Context context, final AcOpenCoreSourceInfo acOpenCoreSourceInfo, final String str) {
        return (AcSdkNetResponse) this.a.a(acOpenCoreSourceInfo.getAppId(), acOpenCoreSourceInfo.getAppTraceId(), context, pi.b(str), new rd.a() { // from class: com.oplus.aiunit.vision.dd
            @Override // com.oplus.aiunit.vision.rd.a
            public final Map a(Object obj, long j) {
                AcSdkNetResponse acSdkNetResponse = (AcSdkNetResponse) obj;
                return pi.a((acSdkNetResponse == null || !acSdkNetResponse.isSuccess()) ? "fail" : "success", acSdkNetResponse != null ? String.valueOf(acSdkNetResponse.getCode()) : "", acSdkNetResponse != null ? acSdkNetResponse.getErrorMessage() : "");
            }
        }, new rd.b() { // from class: com.oplus.aiunit.vision.ed
            @Override // com.oplus.aiunit.vision.rd.b
            public final Object execute() {
                return this.a.t(context, acOpenCoreSourceInfo, str);
            }
        });
    }

    public final AcSdkNetResponse<AcOpenBizOAuthCodeResponse, Object> v(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo, String str, String str2, String str3) {
        AcSdkNetResponse<AcOpenBizOAuthCodeResponse, Object> acSdkNetResponseA = uf.a(context, acOpenCoreSourceInfo, str, str2, str3);
        if (acSdkNetResponseA.isSuccess()) {
            AcLogUtil.i("AcOpenCoreAccountHelper", "getOauthCodeNet success");
            return acSdkNetResponseA;
        }
        return AcSdkNetResponse.createError(acSdkNetResponseA.getCode(), "getOauthCode fail," + acSdkNetResponseA.getErrorMessage(), acSdkNetResponseA.getNetMessage() != null ? acSdkNetResponseA.getNetMessage() : "");
    }

    public final void w(Context context, String str, String str2, o9<AcSdkNetResponse<AcAuthResponse, Object>> o9Var) {
        di.f(context).c(str, str2);
        di.f(context).d(str2, o9Var);
    }

    public final void x(Context context, String str) {
        Intent intent = new Intent(nd.a());
        intent.addFlags(268435456);
        intent.setPackage(context.getPackageName());
        intent.putExtra("traceId", str);
        context.sendBroadcast(intent);
    }

    public ld() {
        this.a = new rd(new de());
    }
}
