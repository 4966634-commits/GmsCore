package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.net.bean.AcOpenBizOAuthCodeRequest;
import com.oplus.accountsdk.open.core.net.bean.AcOpenBizOAuthCodeResponse;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class uf {
    public static AcSdkNetResponse<AcOpenBizOAuthCodeResponse, Object> a(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo, String str, String str2, String str3) {
        AcLogUtil.i("AcOpenOAuthCodeApi", "request oauthCode, traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
        String strB = y9.b(context, "31288517", str, nd.a, "00e7ec6745698936072925f64fc2a3e8");
        if (str2 == null) {
            str2 = "";
        }
        if (str3 == null) {
            str3 = "";
        }
        AcOpenBizOAuthCodeRequest acOpenBizOAuthCodeRequest = new AcOpenBizOAuthCodeRequest(strB, str2, str3);
        HashMap map = new HashMap();
        map.put("X-App-TraceId", acOpenCoreSourceInfo.getAppTraceId());
        map.put("X-Biz-TraceId", acOpenCoreSourceInfo.getBizTraceId());
        bo2<AcSdkNetResponse<AcOpenBizOAuthCodeResponse, Object>> bo2VarG = ((dc) AcOpenCoreNetworkUtil.getInstance(context).getAcNetRequestService(dc.class)).g(map, acOpenBizOAuthCodeRequest);
        AcLogUtil.i("AcOpenOAuthCodeApi", "request oauthCode, traceId=" + acOpenCoreSourceInfo.getAppTraceId(), AcLogUtil.enableDebug());
        AcSdkNetResponse<AcOpenBizOAuthCodeResponse, Object> acSdkNetResponseRetrofitCallSync = AcOpenCoreNetworkUtil.getInstance(context).retrofitCallSync(bo2VarG);
        if (!acSdkNetResponseRetrofitCallSync.isSuccess()) {
            AcLogUtil.e("AcOpenOAuthCodeApi", "request oauthCode fail, code=" + acSdkNetResponseRetrofitCallSync.getCode(), true);
        }
        return acSdkNetResponseRetrofitCallSync;
    }
}
