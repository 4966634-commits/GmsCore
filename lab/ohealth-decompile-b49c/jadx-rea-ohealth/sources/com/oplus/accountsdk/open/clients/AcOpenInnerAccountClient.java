package com.oplus.accountsdk.open.clients;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.oplus.accountsdk.base.account.beans.AcAccountToken;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.account.config.AcAccountConfig;
import com.oplus.accountsdk.base.account.config.AcOpenAccountConfig;
import com.oplus.accountsdk.base.account.trace.AcBaseTraceHelper;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.AcOpenAccountManager;
import com.oplus.accountsdk.open.clients.AcOpenInnerAccountClient;
import com.oplus.aiunit.vision.ab;
import com.oplus.aiunit.vision.fo9;
import com.oplus.aiunit.vision.gh;
import com.oplus.aiunit.vision.ib;
import com.oplus.aiunit.vision.ij;
import com.oplus.aiunit.vision.jj;
import com.oplus.aiunit.vision.kj;
import com.oplus.aiunit.vision.lc;
import com.oplus.aiunit.vision.o9;
import com.oplus.aiunit.vision.oc;
import com.oplus.aiunit.vision.oj;
import com.oplus.aiunit.vision.pf;
import com.oplus.aiunit.vision.qg;
import com.oplus.aiunit.vision.qj;
import com.oplus.aiunit.vision.r9;
import com.oplus.aiunit.vision.si;
import com.oplus.aiunit.vision.zj;
import com.platform.usercenter.account.ams.bean.AcLoginParam;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.AcAuthResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public class AcOpenInnerAccountClient implements fo9 {
    private static final String TAG = "AcOpenInnerAccountClient";
    private final String appId;
    protected Context mContext;

    public AcOpenInnerAccountClient(Context context, String str) {
        this.mContext = context;
        this.appId = str;
    }

    public static /* synthetic */ void b(AcOpenInnerAccountClient acOpenInnerAccountClient, zj.d dVar, String str, AcApiResponse acApiResponse) {
        acOpenInnerAccountClient.getClass();
        dVar.a(acApiResponse);
        AcLogUtil.i(TAG, "silent auth response" + acApiResponse.getCode() + ", appI: " + acOpenInnerAccountClient.appId, str);
    }

    public static /* synthetic */ void d(AcOpenInnerAccountClient acOpenInnerAccountClient, o9 o9Var, String str, Context context, AcApiResponse acApiResponse) {
        acOpenInnerAccountClient.getClass();
        o9Var.call(acApiResponse);
        AcLogUtil.i(TAG, "login result = " + acApiResponse.isSuccess() + ", code = " + acApiResponse.getCode() + ", msg = " + acApiResponse.getMsg() + ",traceid=" + str);
        String str2 = acApiResponse.isSuccess() ? "success" : "fail";
        gh.w(context).C(acOpenInnerAccountClient.appId, str, oj.b(lc.f(context) + "", "", "", str2, acApiResponse.getCode() + "", acApiResponse.getMsg()));
    }

    private boolean innerIsLogin(String str) {
        if (lc.f(this.mContext) == 2) {
            AcLogUtil.i(TAG, "isLogin， ac logout, clear", str);
            pf.y().b(this.mContext);
            return false;
        }
        if (lc.f(this.mContext) != 1) {
            return false;
        }
        AcLogUtil.i(TAG, "isLogin， ac login", str);
        return true;
    }

    private AcApiResponse<AcAccountToken> refreshToken(Context context, String str) {
        AcAccountConfig acAccountConfigA = r9.a(this.appId);
        return oc.i().j(context, acAccountConfigA != null ? acAccountConfigA.getAppI() : "", acAccountConfigA != null ? acAccountConfigA.getAppK() : "", str, lc.g(context));
    }

    private void reportGetInfoExit(boolean z, AcApiResponse<AcAccountInfo> acApiResponse, String str) {
        String str2 = acApiResponse.isSuccess() ? "success" : "fail";
        gh.w(this.mContext).C(this.appId, str, ij.b(z + "", lc.f(this.mContext) + "", str2, acApiResponse.getCode() + "", acApiResponse.getMsg()));
        AcLogUtil.i(TAG, "getAccountInfo resultId=" + str2 + ", code = " + acApiResponse.getCode() + " msg = " + acApiResponse.getMsg(), str);
    }

    private void reportGetTokenExit(AcApiResponse<AcAccountToken> acApiResponse, boolean z, boolean z2, String str) {
        String str2 = acApiResponse.isSuccess() ? "success" : "fail";
        gh.w(this.mContext).C(this.appId, str, jj.b(lc.f(this.mContext) + "", z + "", z2 + "", str2, acApiResponse.getCode() + "", acApiResponse.getMsg()));
    }

    private AcApiResponse<AcAccountInfo> requestInfo(boolean z, String str) {
        AcAccountInfo acAccountInfoN = pf.y().n(this.mContext, str);
        if (acAccountInfoN != null && !z) {
            AcLogUtil.i(TAG, "getAccountInfo use local cache", str);
            return new AcApiResponse<>(ResponseEnum.SUCCESS, acAccountInfoN);
        }
        pf.y().o();
        StringBuilder sb = new StringBuilder();
        sb.append("getAccountInfo ipc get info localInfo == null?");
        sb.append(acAccountInfoN == null);
        sb.append(" isAccountInfoChanged=");
        sb.append(z);
        AcLogUtil.i(TAG, sb.toString(), str);
        AcApiResponse<AcAccountInfo> acApiResponseC = oc.i().c(ab.a(this.mContext, new WeakReference(this.mContext), str, this.appId, "3.0.7.1"));
        if (acApiResponseC.isSuccess()) {
            AcOpenAccountConfig config = AcOpenAccountManager.getInstance().getConfig();
            String country = config != null ? config.getCountry() : "";
            qg qgVarA = qg.a(this.mContext);
            Context context = this.mContext;
            if (!TextUtils.isEmpty(acApiResponseC.getData().getCountry())) {
                country = acApiResponseC.getData().getCountry();
            }
            qgVarA.b(context, country);
        }
        AcLogUtil.i(TAG, "get info code: " + acApiResponseC.getCode() + " msg: " + acApiResponseC.getMsg(), str);
        return acApiResponseC;
    }

    private AcApiResponse<AcAccountToken> requestSilentAuth(final String str, final AcBaseConstants.RequestApiType requestApiType) {
        AcApiResponse<AcAccountToken> acApiResponse = (AcApiResponse) zj.a().e(10000L, new o9() { // from class: com.oplus.aiunit.vision.jf
            @Override // com.oplus.aiunit.vision.o9
            public final void call(Object obj) {
                AcOpenInnerAccountClient acOpenInnerAccountClient = this.a;
                String str2 = str;
                oc.i().b(ab.a(acOpenInnerAccountClient.mContext, new WeakReference(acOpenInnerAccountClient.mContext), str2, acOpenInnerAccountClient.appId, "3.0.7.1"), false, null, requestApiType, new o9() { // from class: com.oplus.aiunit.vision.gf
                    @Override // com.oplus.aiunit.vision.o9
                    public final void call(Object obj2) {
                        AcOpenInnerAccountClient.b(this.a, dVar, str2, (AcApiResponse) obj2);
                    }
                });
            }
        });
        if (acApiResponse == null) {
            acApiResponse = new AcApiResponse<>(ResponseEnum.ERROR_REQUEST_TIMEOUT, null);
        }
        AcLogUtil.i(TAG, "silent auth code: " + acApiResponse.getCode() + " msg: " + acApiResponse.getMsg(), str);
        return acApiResponse;
    }

    private AcApiResponse<AcAccountToken> transferAuthResponse(AcApiResponse<AcAuthResponse> acApiResponse, String str) {
        if (!acApiResponse.isSuccess()) {
            return new AcApiResponse<>(acApiResponse.getCode(), acApiResponse.getMsg(), null);
        }
        AcAuthResponse data = acApiResponse.getData();
        if (data == null) {
            AcLogUtil.i(TAG, "transferAuthResponse but authResult = null", str);
            return new AcApiResponse<>(ResponseEnum.ERROR_UNKNOWN_INNER_ERROR, null);
        }
        return new AcApiResponse<>(acApiResponse.getCode(), acApiResponse.getMsg(), new AcAccountToken(data.getAccessToken(), data.getDeviceId(), si.b(data), data.getExtraDataJson()));
    }

    @Override // com.oplus.aiunit.vision.fo9
    public AcApiResponse<AcAccountInfo> getAccountInfo() {
        String strD = AcBaseTraceHelper.d(this.appId);
        AcLogUtil.i(TAG, "start getAccountInfo by " + this.appId, strD);
        gh.w(this.mContext).k(this.appId, strD, ij.a());
        if (zj.a().d()) {
            AcLogUtil.e(TAG, "getAccountInfo error: main thread", strD);
            AcApiResponse<AcAccountInfo> acApiResponse = new AcApiResponse<>(ResponseEnum.ERROR_RUN_IN_MAIN_THREAD, null);
            reportGetInfoExit(false, acApiResponse, strD);
            return acApiResponse;
        }
        if (!innerIsLogin(strD)) {
            AcLogUtil.i(TAG, "getAccountInfo but not login.", strD);
            AcApiResponse<AcAccountInfo> acApiResponse2 = new AcApiResponse<>(ResponseEnum.ERROR_NOT_AUTH, null);
            reportGetInfoExit(false, acApiResponse2, strD);
            return acApiResponse2;
        }
        AcAuthResponse acAuthResponseG = pf.y().g(this.mContext, this.appId);
        boolean zJ = lc.j(this.mContext);
        if (acAuthResponseG != null) {
            if (System.currentTimeMillis() - pf.y().z(this.mContext) > pf.g) {
                zJ = true;
            }
            AcApiResponse<AcAccountInfo> acApiResponseRequestInfo = requestInfo(zJ, strD);
            if (acApiResponseRequestInfo.isSuccess() && zJ) {
                pf.y().A(this.mContext, System.currentTimeMillis());
            }
            reportGetInfoExit(zJ, acApiResponseRequestInfo, strD);
            return acApiResponseRequestInfo;
        }
        AcLogUtil.i(TAG, "getAccountInfo has login, but authCache is null ", strD);
        AcApiResponse<AcAccountToken> acApiResponseRequestSilentAuth = requestSilentAuth(strD, AcBaseConstants.RequestApiType.AC_GET_ACCOUNT_INFO);
        if (acApiResponseRequestSilentAuth.isSuccess()) {
            AcApiResponse<AcAccountInfo> acApiResponseRequestInfo2 = requestInfo(zJ, strD);
            reportGetInfoExit(zJ, acApiResponseRequestInfo2, strD);
            return acApiResponseRequestInfo2;
        }
        AcLogUtil.e(TAG, "getAccountInfo silent auth failed code: " + acApiResponseRequestSilentAuth.getCode() + " msg: " + acApiResponseRequestSilentAuth.getMsg(), strD);
        AcApiResponse<AcAccountInfo> acApiResponse3 = new AcApiResponse<>(acApiResponseRequestSilentAuth.getCode(), acApiResponseRequestSilentAuth.getMsg(), null);
        reportGetInfoExit(zJ, acApiResponse3, strD);
        return acApiResponse3;
    }

    @Override // com.oplus.aiunit.vision.fo9
    @NonNull
    public AcApiResponse<AcAccountToken> getAccountToken() {
        String strD = AcBaseTraceHelper.d(this.appId);
        gh.w(this.mContext).k(this.appId, strD, jj.a(lc.f(this.mContext) + ""));
        boolean zI = lc.i(this.mContext);
        if (zj.a().d()) {
            AcApiResponse<AcAccountToken> acApiResponse = new AcApiResponse<>(ResponseEnum.ERROR_RUN_IN_MAIN_THREAD, null);
            reportGetTokenExit(acApiResponse, false, false, strD);
            AcLogUtil.e(TAG, "getAccountToken error: main thread", strD);
            return acApiResponse;
        }
        int iF = lc.f(this.mContext);
        AcAuthResponse acAuthResponseG = pf.y().g(this.mContext, this.appId);
        AcLogUtil.i(TAG, "getAccountTokenInner cache " + ib.d(acAuthResponseG) + ", appI: " + this.appId, AcLogUtil.enableDebug());
        StringBuilder sb = new StringBuilder();
        sb.append("loginStatus ");
        sb.append(iF);
        sb.append(", has cache? ");
        sb.append(acAuthResponseG != null);
        AcLogUtil.i(TAG, sb.toString(), strD);
        if (innerIsLogin(strD) && acAuthResponseG == null) {
            AcLogUtil.i(TAG, "getAccountTokenInner to login", strD);
            AcApiResponse<AcAccountToken> acApiResponseRequestSilentAuth = requestSilentAuth(strD, AcBaseConstants.RequestApiType.AC_GET_ACCOUNT_TOKEN);
            reportGetTokenExit(acApiResponseRequestSilentAuth, false, zI, strD);
            return acApiResponseRequestSilentAuth;
        }
        if (!innerIsLogin(strD) && acAuthResponseG != null) {
            AcLogUtil.i(TAG, "getAccountTokenInner， ac logout, clear", strD);
            pf.y().b(this.mContext);
            AcApiResponse<AcAccountToken> acApiResponse2 = new AcApiResponse<>(ResponseEnum.ERROR_NOT_AUTH, null);
            reportGetTokenExit(acApiResponse2, true, zI, strD);
            return acApiResponse2;
        }
        if (acAuthResponseG == null) {
            AcLogUtil.i(TAG, "getAccountTokenInner no cache", strD);
            AcApiResponse<AcAccountToken> acApiResponse3 = new AcApiResponse<>(ResponseEnum.ERROR_NOT_AUTH, null);
            reportGetTokenExit(acApiResponse3, false, zI, strD);
            return acApiResponse3;
        }
        if (zI) {
            AcLogUtil.i(TAG, "getAccountToken but account changed, clear authCache and login", strD);
            pf.y().b(this.mContext);
            AcApiResponse<AcAccountToken> acApiResponseRequestSilentAuth2 = requestSilentAuth(strD, AcBaseConstants.RequestApiType.AC_GET_ACCOUNT_TOKEN);
            reportGetTokenExit(acApiResponseRequestSilentAuth2, true, true, strD);
            return acApiResponseRequestSilentAuth2;
        }
        long jLongValue = acAuthResponseG.getRefreshTokenExp() != null ? acAuthResponseG.getRefreshTokenExp().longValue() : 0L;
        long jLongValue2 = (acAuthResponseG.getRefreshTokenRfAdv() != null ? acAuthResponseG.getRefreshTokenRfAdv().longValue() : 0L) * 1000;
        long jLongValue3 = acAuthResponseG.getAccessTokenExp() != null ? acAuthResponseG.getAccessTokenExp().longValue() : 0L;
        long j = jLongValue - jLongValue2;
        long jLongValue4 = jLongValue3 - ((acAuthResponseG.getAccessTokenRfAdv() != null ? acAuthResponseG.getAccessTokenRfAdv().longValue() : 0L) * 1000);
        if (j < 0 || jLongValue4 < 0) {
            AcLogUtil.i(TAG, "checkTokenCacheSync expTime is null, return", strD);
            AcApiResponse<AcAccountToken> acApiResponseTransferAuthResponse = transferAuthResponse(new AcApiResponse<>(ResponseEnum.SUCCESS, acAuthResponseG), strD);
            reportGetTokenExit(acApiResponseTransferAuthResponse, true, false, strD);
            return acApiResponseTransferAuthResponse;
        }
        if (jLongValue == 0 && jLongValue3 == 0) {
            AcLogUtil.i(TAG, "checkTokenCacheSync refreshTokenExp=0, to refresh", strD);
            AcApiResponse<AcAccountToken> acApiResponseRefreshToken = refreshToken(this.mContext, strD);
            reportGetTokenExit(acApiResponseRefreshToken, true, false, strD);
            return acApiResponseRefreshToken;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (oc.i().a() != 0) {
            jCurrentTimeMillis = SystemClock.elapsedRealtime() + oc.i().a();
        }
        if (jCurrentTimeMillis >= j) {
            AcLogUtil.i(TAG, "checkTokenCacheSync rf exp, to login", strD);
            AcApiResponse<AcAccountToken> acApiResponseRequestSilentAuth3 = requestSilentAuth(strD, AcBaseConstants.RequestApiType.AC_GET_ACCOUNT_TOKEN);
            reportGetTokenExit(acApiResponseRequestSilentAuth3, true, false, strD);
            return acApiResponseRequestSilentAuth3;
        }
        if (jCurrentTimeMillis >= jLongValue4) {
            AcLogUtil.i(TAG, "checkTokenCacheSync ac exp, to refresh", strD);
            AcApiResponse<AcAccountToken> acApiResponseRefreshToken2 = refreshToken(this.mContext, strD);
            reportGetTokenExit(acApiResponseRefreshToken2, true, false, strD);
            return acApiResponseRefreshToken2;
        }
        AcLogUtil.i(TAG, "checkTokenCacheSync token available", strD);
        AcApiResponse<AcAccountToken> acApiResponseTransferAuthResponse2 = transferAuthResponse(new AcApiResponse<>(ResponseEnum.SUCCESS, acAuthResponseG), strD);
        reportGetTokenExit(acApiResponseTransferAuthResponse2, true, false, strD);
        return acApiResponseTransferAuthResponse2;
    }

    @Override // com.oplus.aiunit.vision.fo9
    public AcApiResponse<AcAccountToken> getV1Token() {
        String strD = AcBaseTraceHelper.d(this.appId);
        gh.w(this.mContext).k(this.appId, strD, kj.a());
        if (zj.a().d()) {
            AcLogUtil.e(TAG, "getV1Token error: main thread", strD);
            AcApiResponse<AcAccountToken> acApiResponse = new AcApiResponse<>(ResponseEnum.ERROR_RUN_IN_MAIN_THREAD, null);
            gh.w(this.mContext).k(this.appId, strD, kj.b("fail", acApiResponse.getCode() + "", acApiResponse.getMsg()));
            return acApiResponse;
        }
        if (innerIsLogin(strD)) {
            AcApiResponse<AcAccountToken> acApiResponseK = oc.i().k(ab.a(this.mContext, new WeakReference(this.mContext), strD, this.appId, "3.0.7.1"));
            String str = acApiResponseK.isSuccess() ? "success" : "fail";
            gh.w(this.mContext).k(this.appId, strD, kj.b(str, acApiResponseK.getCode() + "", acApiResponseK.getMsg()));
            return acApiResponseK;
        }
        AcLogUtil.i(TAG, "getAccountInfo but not login.", strD);
        AcApiResponse<AcAccountToken> acApiResponse2 = new AcApiResponse<>(ResponseEnum.ERROR_NOT_AUTH, null);
        gh.w(this.mContext).k(this.appId, strD, kj.b("fail", acApiResponse2.getCode() + "", acApiResponse2.getMsg()));
        return acApiResponse2;
    }

    @Override // com.oplus.aiunit.vision.fo9
    public boolean isLogin() {
        return innerIsLogin(AcBaseTraceHelper.d(this.appId));
    }

    @Override // com.oplus.aiunit.vision.fo9
    public void login(Context context, o9<AcApiResponse<String>> o9Var) {
        login(context, null, o9Var);
    }

    @Override // com.oplus.aiunit.vision.fo9
    public AcApiResponse<String> refresh() {
        String strD = AcBaseTraceHelper.d(this.appId);
        AcLogUtil.i(TAG, "start refresh by " + this.appId, strD);
        gh.w(this.mContext).k(this.appId, strD, qj.a(lc.f(this.mContext) + ""));
        if (zj.a().d()) {
            AcApiResponse<String> acApiResponse = new AcApiResponse<>(ResponseEnum.ERROR_RUN_IN_MAIN_THREAD, null);
            gh.w(this.mContext).C(this.appId, strD, qj.b(lc.f(this.mContext) + "", "fail", acApiResponse.getCode() + "", acApiResponse.getMsg()));
            AcLogUtil.e(TAG, "refresh error: main thread", strD);
            return acApiResponse;
        }
        if (!innerIsLogin(strD)) {
            AcApiResponse<String> acApiResponse2 = new AcApiResponse<>(ResponseEnum.ERROR_NOT_AUTH, null);
            gh.w(this.mContext).C(this.appId, strD, qj.b(lc.f(this.mContext) + "", "fail", acApiResponse2.getCode() + "", acApiResponse2.getMsg()));
            AcLogUtil.i(TAG, "refresh but not login", strD);
            return acApiResponse2;
        }
        AcApiResponse<AcAccountToken> acApiResponseRequestSilentAuth = requestSilentAuth(strD, AcBaseConstants.RequestApiType.AC_REFRESH);
        String str = acApiResponseRequestSilentAuth.isSuccess() ? "success" : "fail";
        gh.w(this.mContext).C(this.appId, strD, qj.b(lc.f(this.mContext) + "", str, acApiResponseRequestSilentAuth.getCode() + "", acApiResponseRequestSilentAuth.getMsg()));
        AcLogUtil.i(TAG, "refresh finish, code = " + acApiResponseRequestSilentAuth.getCode() + ", msg = " + acApiResponseRequestSilentAuth.getMsg(), strD);
        return new AcApiResponse<>(acApiResponseRequestSilentAuth.getCode(), acApiResponseRequestSilentAuth.getMsg(), null);
    }

    @Override // com.oplus.aiunit.vision.fo9
    public void login(final Context context, AcLoginParam acLoginParam, final o9<AcApiResponse<String>> o9Var) {
        final String strD = AcBaseTraceHelper.d(this.appId);
        gh.w(this.mContext).k(this.appId, strD, oj.a(lc.f(this.mContext) + "", ib.d(acLoginParam)));
        final o9<AcApiResponse<String>> o9Var2 = new o9() { // from class: com.oplus.aiunit.vision.hf
            @Override // com.oplus.aiunit.vision.o9
            public final void call(Object obj) {
                AcOpenInnerAccountClient.d(this.a, o9Var, strD, context, (AcApiResponse) obj);
            }
        };
        ab abVarA = ab.a(this.mContext, new WeakReference(context), strD, this.appId, "3.0.7.1");
        if (!innerIsLogin(strD)) {
            oc.i().b(abVarA, true, null, AcBaseConstants.RequestApiType.AC_LOGIN, new o9() { // from class: com.oplus.aiunit.vision.if
                @Override // com.oplus.aiunit.vision.o9
                public final void call(Object obj) {
                    AcApiResponse acApiResponse = (AcApiResponse) obj;
                    o9Var2.call(new AcApiResponse(acApiResponse.getCode(), acApiResponse.getMsg(), null));
                }
            });
        } else {
            AcLogUtil.i(TAG, "requestRefreshV1", strD);
            oc.i().e(abVarA, true, acLoginParam, AcBaseConstants.RequestApiType.AC_LOGIN, o9Var2);
        }
    }
}
