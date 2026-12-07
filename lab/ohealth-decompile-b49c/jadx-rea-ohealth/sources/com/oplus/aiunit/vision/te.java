package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.Nullable;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.storage.table.AcOldSecondaryTokenInfo;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class te extends yc {
    @Override // com.oplus.aiunit.vision.yc, com.oplus.aiunit.vision.io9
    public void a(Context context, AcBasicInfoBean acBasicInfoBean, @Nullable String str, @Nullable String str2, ResultReceiver resultReceiver) {
        super.a(context, acBasicInfoBean, str, str2, resultReceiver);
        AcOpenCoreSourceInfo acOpenCoreSourceInfo = new AcOpenCoreSourceInfo(acBasicInfoBean.getBizAppI(), str);
        ee.v(context).k(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), ki.a());
        HashMap map = new HashMap();
        AcOpenAccountToken acOpenAccountToken = AcOpenStorageHelper.getInstance(context.getApplicationContext()).getAcOpenAccountToken();
        ee eeVarV = ee.v(context);
        String str3 = acBasicInfoBean.bizAppId;
        String appTraceId = acOpenCoreSourceInfo.getAppTraceId();
        StringBuilder sb = new StringBuilder();
        sb.append(acOpenAccountToken != null);
        sb.append("");
        eeVarV.k(str3, appTraceId, ki.c(sb.toString()));
        if (acOpenAccountToken != null) {
            AcLogUtil.i("AcOpenGetV1TokenIpcExecutor", "getOldToken_has acOpenAccountToken" + acOpenCoreSourceInfo.getAppTraceId(), true);
            map.put(acBasicInfoBean.getPkgName(), acOpenAccountToken.getSecondaryToken());
        } else {
            AcOldSecondaryTokenInfo secondaryTokenBeforeH5 = AcOpenStorageHelper.getInstance(context.getApplicationContext()).getSecondaryTokenBeforeH5();
            if (secondaryTokenBeforeH5 != null) {
                AcLogUtil.i("AcOpenGetV1TokenIpcExecutor", "getOldToken_has accountInfoBeforeH5" + acOpenCoreSourceInfo.getAppTraceId(), true);
                map.put(acBasicInfoBean.getPkgName(), secondaryTokenBeforeH5.getSecondaryToken());
            }
        }
        if (!map.isEmpty()) {
            Bundle bundle = new Bundle();
            bundle.putString(AcResultHelper.KEY_RESULT, ib.d(map));
            yc.h(resultReceiver, bundle);
            AcLogUtil.i("AcOpenGetV1TokenIpcExecutor", "getOldToken end" + acOpenCoreSourceInfo.getAppTraceId(), true);
            ee.v(context).A(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), ki.b("success", "", ""));
            return;
        }
        AcLogUtil.i("AcOpenGetV1TokenIpcExecutor", "getOldToken map isEmpty" + acOpenCoreSourceInfo.getAppTraceId(), true);
        ee eeVarV2 = ee.v(context);
        String str4 = acBasicInfoBean.bizAppId;
        String appTraceId2 = acOpenCoreSourceInfo.getAppTraceId();
        StringBuilder sb2 = new StringBuilder();
        ResponseEnum responseEnum = ResponseEnum.ERROR_NOT_AUTH;
        sb2.append(responseEnum.code);
        sb2.append("");
        eeVarV2.A(str4, appTraceId2, ki.b("fail", sb2.toString(), responseEnum.remark));
        yc.g(resultReceiver, responseEnum.getCode(), responseEnum.remark + "_GetV1Token");
    }
}
