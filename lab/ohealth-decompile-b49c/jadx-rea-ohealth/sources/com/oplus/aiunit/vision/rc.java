package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.constants.AcOpenResponseEnum;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.platform.usercenter.account.ams.ipc.AcAuthResponse;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;

/* loaded from: classes11.dex */
public final class rc {
    public static void a(Context context, String str, AcOpenCoreSourceInfo acOpenCoreSourceInfo, ResultReceiver resultReceiver, String str2) {
        AcLogUtil.i("AcOpenAuthIpcDelivery", "authTokenNetAndSend enter scene=" + str2 + " traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
        AcSdkNetResponse<AcAuthResponse, Object> acSdkNetResponseI = ld.q().i(context, acOpenCoreSourceInfo, str2);
        if (!acSdkNetResponseI.isSuccess()) {
            AcLogUtil.i("AcOpenAuthIpcDelivery", "authTokenNetAndSend fail scene=" + str2 + " code=" + acSdkNetResponseI.getCode() + " msg=" + acSdkNetResponseI.getErrorMessage() + " traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
            ee eeVarV = ee.v(context);
            String appTraceId = acOpenCoreSourceInfo.getAppTraceId();
            StringBuilder sb = new StringBuilder();
            sb.append(acSdkNetResponseI.getCode());
            sb.append("");
            eeVarV.A(str, appTraceId, gi.b("fail", sb.toString(), acSdkNetResponseI.getErrorMessage()));
            yc.g(resultReceiver, acSdkNetResponseI.getCode(), acSdkNetResponseI.getErrorMessage());
            return;
        }
        AcAuthResponse data = acSdkNetResponseI.getData();
        if (data != null) {
            pd.d(context, String.valueOf(data.getIdToken().hashCode()), AcBaseConstants.b.a);
            Bundle bundle = new Bundle();
            bundle.putString(AcResultHelper.KEY_RESULT, ib.d(data));
            yc.h(resultReceiver, bundle);
            AcLogUtil.i("AcOpenAuthIpcDelivery", "authTokenNetAndSend deliver ok scene=" + str2 + " traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
            ee.v(context).A(str, acOpenCoreSourceInfo.getAppTraceId(), gi.b("success", "", ""));
            return;
        }
        int code = AcOpenResponseEnum.LOGIN_AND_AUTH_ERROR.getCode();
        AcLogUtil.e("AcOpenAuthIpcDelivery", "authTokenNetAndSend success but data null scene=" + str2 + " traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
        ee.v(context).A(str, acOpenCoreSourceInfo.getAppTraceId(), gi.b("fail", code + "", "authTokenNet success but data null"));
        yc.g(resultReceiver, code, "authTokenNet success but data null");
    }
}
