package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.beans.AcRefreshTokenRequest;
import com.oplus.accountsdk.open.core.beans.AcRefreshTokenResponse;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class jg {
    public static AcSdkNetResponse<AcRefreshTokenResponse, Object> a(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo, String str, String str2, String str3) {
        AcLogUtil.i("AcOpenRefreshTokenRequestImpl", "requestAccount invoke traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
        AcRefreshTokenRequest acRefreshTokenRequest = new AcRefreshTokenRequest(str2, new String[]{context.getPackageName()}, y9.b(context, "31288517", str, nd.a, "00e7ec6745698936072925f64fc2a3e8"));
        dc dcVar = (dc) AcOpenCoreNetworkUtil.getInstance(context).getAcNetRequestService(dc.class);
        HashMap map = new HashMap();
        map.put("X-App-TraceId", acOpenCoreSourceInfo.getAppTraceId());
        map.put("X-Biz-TraceId", acOpenCoreSourceInfo.getBizTraceId());
        map.put("X-From-Source", str3);
        bo2<AcSdkNetResponse<AcRefreshTokenResponse, Object>> bo2VarC = dcVar.c(map, acRefreshTokenRequest);
        AcLogUtil.i("AcOpenRefreshTokenRequestImpl", "requestAccount token by " + acRefreshTokenRequest.toString() + ", traceId: " + acOpenCoreSourceInfo.getAppTraceId(), AcLogUtil.enableDebug());
        return AcOpenCoreNetworkUtil.getInstance(context).retrofitCallSync(bo2VarC);
    }
}
