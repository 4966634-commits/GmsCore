package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.net.bean.AcOpenLogoutRequest;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class qf {
    public static AcSdkNetResponse<String, Object> a(Context context, String str, AcOpenCoreSourceInfo acOpenCoreSourceInfo) {
        AcLogUtil.i("AcOpenLogoutRequestImpl", "request invoke traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
        AcOpenLogoutRequest acOpenLogoutRequest = new AcOpenLogoutRequest("", "", "", str, false, 1);
        HashMap map = new HashMap();
        map.put("X-App-TraceId", acOpenCoreSourceInfo.getAppTraceId());
        map.put("X-Biz-TraceId", acOpenCoreSourceInfo.getBizTraceId());
        AcSdkNetResponse<String, Object> acSdkNetResponseRetrofitCallSync = AcOpenCoreNetworkUtil.getInstance(context).retrofitCallSync(((dc) AcOpenCoreNetworkUtil.getInstance(context).getAcNetRequestService(dc.class)).i(map, acOpenLogoutRequest));
        if (!acSdkNetResponseRetrofitCallSync.isSuccess()) {
            AcLogUtil.e("AcOpenLogoutRequestImpl", "request logout fail, code=" + acSdkNetResponseRetrofitCallSync.getCode(), true);
        }
        return acSdkNetResponseRetrofitCallSync;
    }
}
