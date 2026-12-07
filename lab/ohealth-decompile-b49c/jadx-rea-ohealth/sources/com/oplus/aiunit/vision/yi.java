package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.accountsdk.base.account.beans.AcApiResponse;
import com.oplus.accountsdk.base.account.refresh.api.bean.AcRefreshTokenRequest;
import com.oplus.accountsdk.base.account.refresh.api.bean.AcRefreshTokenResponse;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.feq.FreqStrategyType;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.platform.usercenter.account.ams.ipc.AcAuthResponse;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class yi {
    public fa a;
    public ho9 b;
    public po9 c;
    public jb d;
    public final lo9 e;

    public yi(ho9 ho9Var, po9 po9Var, jb jbVar, lo9 lo9Var) {
        this.b = ho9Var;
        this.c = po9Var;
        this.d = jbVar;
        this.e = lo9Var;
    }

    public final fa a(Context context) {
        return fa.c(context, "refreshApiControl", this.b, FreqStrategyType.SUCCESS, FreqStrategyType.FAIL);
    }

    public final fa b(Context context) {
        if (this.a == null) {
            this.a = a(context);
        }
        return this.a;
    }

    public AcApiResponse<AcAuthResponse> c(Context context, String str, String str2, String str3, String str4) {
        AcAuthResponse acAuthResponseG = this.d.g(context, str);
        if (acAuthResponseG == null) {
            AcLogUtil.e("AcRefreshV2TokenRepo", "request error: auth token is null", str3);
            return new AcApiResponse<>(ResponseEnum.ERROR_NOT_AUTH, null);
        }
        String strB = b(context).b(ea.e(str));
        if (strB == null) {
            return d(context, acAuthResponseG, str, str2, str4, str3);
        }
        AcLogUtil.e("AcRefreshV2TokenRepo", "request freq, interrupted by " + strB, str3);
        return TextUtils.equals(strB, FreqStrategyType.SUCCESS.getValue()) ? new AcApiResponse<>(ResponseEnum.SUCCESS.getCode(), "request success frequently", acAuthResponseG) : new AcApiResponse<>(ResponseEnum.REFRESH_FREQUENTLY_ERROR, null);
    }

    public AcApiResponse<AcAuthResponse> d(Context context, AcAuthResponse acAuthResponse, String str, String str2, String str3, String str4) {
        AcApiResponse<AcAuthResponse> acApiResponse;
        AcRefreshTokenRequest acRefreshTokenRequest = new AcRefreshTokenRequest(y9.a(context, str, str2, acAuthResponse.getPkgSign(), acAuthResponse.getDeviceId()));
        wi wiVar = (wi) this.e.a(context).getAcNetRequestService(wi.class);
        HashMap map = new HashMap();
        map.put("X-Sys-DUID", str3);
        map.put("X-Token", acAuthResponse.getAccessToken());
        map.put(AcBaseConstants.a.b, str);
        map.put(AcBaseConstants.a.a, str2);
        map.put("X-Biz-TraceId", str4);
        map.put("X-AcRefreshToken", acAuthResponse.getRefreshToken());
        this.c.a(context).k(str, str4, pj.a());
        bo2<AcSdkNetResponse<AcRefreshTokenResponse, Object>> bo2VarA = wiVar.a(map, acRefreshTokenRequest);
        AcLogUtil.i("AcRefreshV2TokenRepo", "refresh token by " + acRefreshTokenRequest, AcLogUtil.enableDebug());
        AcSdkNetResponse acSdkNetResponseRetrofitCallSync = this.e.a(context).retrofitCallSync(bo2VarA);
        this.c.a(context).k(str, str4, pj.b(acSdkNetResponseRetrofitCallSync.isSuccess() ? "success" : "fail", acSdkNetResponseRetrofitCallSync.getCode() + "", acSdkNetResponseRetrofitCallSync.getErrorMessage()));
        if (acSdkNetResponseRetrofitCallSync.getCode() == ResponseEnum.NET_ACCOUNT_EXPIRED.getCode() || acSdkNetResponseRetrofitCallSync.getCode() == ResponseEnum.NET_AUTH_EXPIRED.getCode()) {
            this.d.b(context);
            AcLogUtil.d("AcRefreshV2TokenRepo", "accountStateHandle NET_ACCOUNT_EXPIRED " + acSdkNetResponseRetrofitCallSync.getCode(), str4);
        }
        AcLogUtil.i("AcRefreshV2TokenRepo", "refresh token response " + ib.d(acSdkNetResponseRetrofitCallSync), AcLogUtil.enableDebug());
        StringBuilder sb = new StringBuilder();
        sb.append("refresh token response, code ");
        sb.append(acSdkNetResponseRetrofitCallSync.getCode());
        sb.append(", data is null? ");
        sb.append(acSdkNetResponseRetrofitCallSync.getData() == null);
        AcLogUtil.i("AcRefreshV2TokenRepo", sb.toString(), str4);
        AcAuthResponse acAuthResponse2 = null;
        if (!acSdkNetResponseRetrofitCallSync.isSuccess() || acSdkNetResponseRetrofitCallSync.getData() == null) {
            AcLogUtil.e("AcRefreshV2TokenRepo", "refresh token error", str4);
            acApiResponse = new AcApiResponse<>(acSdkNetResponseRetrofitCallSync.getCode(), acSdkNetResponseRetrofitCallSync.getErrorMessage(), null);
        } else {
            AcRefreshTokenResponse acRefreshTokenResponse = (AcRefreshTokenResponse) acSdkNetResponseRetrofitCallSync.getData();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("refresh token success, v3TokenResp is null? ");
            sb2.append(acRefreshTokenResponse.getV3TokenResp() == null);
            AcLogUtil.i("AcRefreshV2TokenRepo", sb2.toString(), str4);
            if (acRefreshTokenResponse.getV3TokenResp() != null) {
                acAuthResponse2 = new AcAuthResponse(acRefreshTokenResponse.getV3TokenResp().getIdToken() != null ? acRefreshTokenResponse.getV3TokenResp().getIdToken() : acAuthResponse.getIdToken(), acRefreshTokenResponse.getV3TokenResp().getAccessToken(), acRefreshTokenResponse.getV3TokenResp().getRefreshToken(), acAuthResponse.getPkgSign(), acAuthResponse.getDeviceId(), acAuthResponse.getHost(), acRefreshTokenResponse.getV3TokenResp().getAccessTokenExp(), acRefreshTokenResponse.getV3TokenResp().getRefreshTokenExp(), acRefreshTokenResponse.getV3TokenResp().getAccessTokenRfAdv(), acRefreshTokenResponse.getV3TokenResp().getRefreshTokenRfAdv());
            } else {
                AcLogUtil.i("AcRefreshV2TokenRepo", "Refresh token finish: Tokens are not expired!", str4);
            }
            acApiResponse = new AcApiResponse<>(ResponseEnum.SUCCESS, acAuthResponse2);
        }
        if (acAuthResponse2 != null) {
            this.d.p(context, acAuthResponse2, str);
        }
        return acApiResponse;
    }
}
