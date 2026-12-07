package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.net.bean.AcOpenBizAuthRequest;
import com.oplus.accountsdk.open.core.net.bean.AcOpenBizAuthResponse;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class wc {
    public static AcSdkNetResponse<AcOpenBizAuthResponse, Object> a(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo) {
        AcLogUtil.i("AcOpenAuthRequestImpl", "request invoke traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
        AcOpenBizAuthRequest acOpenBizAuthRequest = new AcOpenBizAuthRequest(y9.b(context, "31288517", AcOpenStorageHelper.getInstance(context).getDeviceId(), nd.a, "00e7ec6745698936072925f64fc2a3e8"));
        HashMap map = new HashMap();
        map.put("X-App-TraceId", acOpenCoreSourceInfo.getAppTraceId());
        map.put("X-Biz-TraceId", acOpenCoreSourceInfo.getBizTraceId());
        bo2<AcSdkNetResponse<AcOpenBizAuthResponse, Object>> bo2VarH = ((dc) AcOpenCoreNetworkUtil.getInstance(context).getAcNetRequestService(dc.class)).h(map, acOpenBizAuthRequest);
        AcLogUtil.i("AcOpenAuthRequestImpl", "request OpenAuth by " + acOpenBizAuthRequest.toString() + " traceId: " + acOpenCoreSourceInfo.getAppTraceId(), AcLogUtil.enableDebug());
        return AcOpenCoreNetworkUtil.getInstance(context).retrofitCallSync(bo2VarH);
    }
}
