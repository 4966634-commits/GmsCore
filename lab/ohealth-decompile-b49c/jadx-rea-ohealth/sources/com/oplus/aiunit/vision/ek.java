package com.oplus.aiunit.vision;

import com.oplus.accountsdk.base.account.trace.bean.AcTraceConfigRequest;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceConfigResponse;
import com.oplus.accountsdk.base.account.trace.bean.AcTraceUploadBean;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;

/* loaded from: classes11.dex */
public interface ek {
    @x1e("/track/v1/config")
    bo2<AcSdkNetResponse<AcTraceConfigResponse, Object>> a(@uq8("X-Sys-DUID") String str, @gy1 AcTraceConfigRequest acTraceConfigRequest);

    @x1e("/track/v1/track")
    bo2<AcSdkNetResponse<String, Object>> b(@uq8("X-Dynamic-Host") String str, @gy1 AcTraceUploadBean acTraceUploadBean);
}
