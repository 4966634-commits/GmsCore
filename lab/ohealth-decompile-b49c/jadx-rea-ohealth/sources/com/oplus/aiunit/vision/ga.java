package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.net.bean.AcVerifyUrlConfigRequest;
import com.oplus.accountsdk.open.core.net.bean.AcVerifyUrlConfigResponse;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;

/* loaded from: classes11.dex */
public class ga {
    public static AcSdkNetResponse<AcVerifyUrlConfigResponse, Object> a(Context context, String str) {
        AcLogUtil.i("AcOpenVerifyUrlConfigApi", "request invoke, version=" + str, true);
        if (TextUtils.isEmpty(str)) {
            str = "-1";
        }
        AcSdkNetResponse<AcVerifyUrlConfigResponse, Object> acSdkNetResponseRetrofitCallSync = AcOpenCoreNetworkUtil.getInstance(context).retrofitCallSync(((dc) AcOpenCoreNetworkUtil.getInstance(context).getAcNetRequestService(dc.class)).d(new AcVerifyUrlConfigRequest(str)));
        if (!acSdkNetResponseRetrofitCallSync.isSuccess() || acSdkNetResponseRetrofitCallSync.getData() == null) {
            AcLogUtil.e("AcOpenVerifyUrlConfigApi", "request failed, response=" + acSdkNetResponseRetrofitCallSync);
            return acSdkNetResponseRetrofitCallSync;
        }
        AcLogUtil.i("AcOpenVerifyUrlConfigApi", "request success, data=" + acSdkNetResponseRetrofitCallSync.getData());
        return acSdkNetResponseRetrofitCallSync;
    }
}
