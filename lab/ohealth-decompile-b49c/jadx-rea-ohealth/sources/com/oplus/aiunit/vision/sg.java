package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.net.bean.AcOpenSystemConfigData;
import com.oplus.accountsdk.open.core.net.bean.AcOpenSystemConfigRequest;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;

/* loaded from: classes11.dex */
public class sg {
    public static String a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            AcSdkNetResponse acSdkNetResponseRetrofitCallSync = AcOpenCoreNetworkUtil.getInstance(context).retrofitCallSync(((dc) AcOpenCoreNetworkUtil.getInstance(context).getAcNetRequestService(dc.class)).a(new AcOpenSystemConfigRequest("OPEN_SDK", tg.b(context))));
            if (acSdkNetResponseRetrofitCallSync != null && acSdkNetResponseRetrofitCallSync.isSuccess()) {
                AcOpenSystemConfigData acOpenSystemConfigData = (AcOpenSystemConfigData) acSdkNetResponseRetrofitCallSync.getData();
                if (acOpenSystemConfigData == null) {
                    return "{}";
                }
                tg.c(context, acOpenSystemConfigData.version);
                String strD = ib.d(acOpenSystemConfigData);
                return !TextUtils.isEmpty(strD) ? strD : "{}";
            }
        } catch (Exception e) {
            AcLogUtil.e("AcOpenSystemConfigNetApi", "fetch system config error: " + e.getMessage());
        }
        return null;
    }
}
