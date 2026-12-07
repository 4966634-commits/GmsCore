package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.net.bean.AcOpenAccountInfoResponse;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class gc {
    public static AcSdkNetResponse<AcOpenAccountInfoResponse, Object> a(Context context, String str, AcOpenCoreSourceInfo acOpenCoreSourceInfo) {
        AcLogUtil.i("AcOpenAccountInfoRequestImpl", "request invoke appId=" + str + " traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
        dc dcVar = (dc) AcOpenCoreNetworkUtil.getInstance(context).getAcNetRequestService(dc.class);
        HashMap map = new HashMap();
        map.put("X-App-TraceId", acOpenCoreSourceInfo.getAppTraceId());
        map.put("X-Biz-TraceId", acOpenCoreSourceInfo.getBizTraceId());
        return AcOpenCoreNetworkUtil.getInstance(context).retrofitCallSync(dcVar.e(map));
    }
}
