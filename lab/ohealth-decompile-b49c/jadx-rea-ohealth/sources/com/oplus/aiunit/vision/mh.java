package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.Nullable;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.platform.usercenter.account.ams.ipc.AcAccountInfo;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;

/* loaded from: classes11.dex */
public class mh extends yc {

    public static final class a {
        public Boolean a;
    }

    public static /* synthetic */ void i(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo, boolean z, AcBasicInfoBean acBasicInfoBean, ResultReceiver resultReceiver) {
        AcSdkNetResponse<AcAccountInfo, Object> acSdkNetResponseN = ld.q().n(context, acOpenCoreSourceInfo, z);
        String str = acSdkNetResponseN.isSuccess() ? "success" : "fail";
        ee.v(context).A(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), ji.b(str, acSdkNetResponseN.getCode() + "", acSdkNetResponseN.getErrorMessage()));
        if (!acSdkNetResponseN.isSuccess()) {
            AcLogUtil.i("AcOpenUserInfoIpcExecutor", "getAccountInfo response fail-" + acOpenCoreSourceInfo.getAppTraceId(), true);
            yc.g(resultReceiver, acSdkNetResponseN.getCode(), acSdkNetResponseN.getErrorMessage());
            return;
        }
        AcLogUtil.i("AcOpenUserInfoIpcExecutor", "getAccountInfo response success-" + acOpenCoreSourceInfo.getAppTraceId(), true);
        Bundle bundle = new Bundle();
        bundle.putString(AcResultHelper.KEY_RESULT, ib.d(acSdkNetResponseN.getData()));
        yc.h(resultReceiver, bundle);
    }

    @Override // com.oplus.aiunit.vision.yc, com.oplus.aiunit.vision.io9
    public void a(final Context context, final AcBasicInfoBean acBasicInfoBean, @Nullable String str, @Nullable String str2, final ResultReceiver resultReceiver) {
        super.a(context, acBasicInfoBean, str, str2, resultReceiver);
        final AcOpenCoreSourceInfo acOpenCoreSourceInfo = new AcOpenCoreSourceInfo(acBasicInfoBean.getBizAppI(), str);
        ee.v(context).k(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), ji.a());
        AcLogUtil.i("AcOpenUserInfoIpcExecutor", "getAccountInfo start-" + acOpenCoreSourceInfo.getAppTraceId(), true);
        a aVar = (a) ib.c(str2, a.class);
        final boolean z = aVar != null && Boolean.TRUE.equals(aVar.a);
        zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.lh
            @Override // java.lang.Runnable
            public final void run() {
                mh.i(context, acOpenCoreSourceInfo, z, acBasicInfoBean, resultReceiver);
            }
        });
    }
}
