package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;
import java.util.List;

/* loaded from: classes11.dex */
public class le {
    public static AcSdkNetResponse<List<String>, Object> a(Context context, String str) {
        AcLogUtil.i("AcOpenDomainListRequestImpl", "request invoke traceId=" + str, true);
        AcSdkNetResponse<List<String>, Object> acSdkNetResponseRetrofitCallSync = AcOpenCoreNetworkUtil.getInstance(context).retrofitCallSync(((dc) AcOpenCoreNetworkUtil.getInstance(context).getAcNetRequestService(dc.class)).b());
        if (!acSdkNetResponseRetrofitCallSync.isSuccess()) {
            AcLogUtil.e("AcOpenDomainListRequestImpl", "request domain fail, code=" + acSdkNetResponseRetrofitCallSync.getCode(), true);
        }
        return acSdkNetResponseRetrofitCallSync;
    }
}
