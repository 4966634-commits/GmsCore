package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.ResultReceiver;
import androidx.annotation.Nullable;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.constants.AcOpenResponseEnum;
import com.oplus.accountsdk.open.core.constants.AcOpenTraceConstant$AuthorizeNetScene;
import com.oplus.accountsdk.open.core.constants.AcOpenTraceConstant$OpenWebScene;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.platform.usercenter.account.ams.ipc.AcAuthLoginRequestBean;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;

/* loaded from: classes11.dex */
public class vc extends yc {
    public static /* synthetic */ void i(final AcOpenCoreSourceInfo acOpenCoreSourceInfo, Context context, final AcBasicInfoBean acBasicInfoBean, final ResultReceiver resultReceiver, AcSdkNetResponse acSdkNetResponse) {
        if (acSdkNetResponse.isSuccess()) {
            final Context applicationContext = context.getApplicationContext();
            zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.uc
                @Override // java.lang.Runnable
                public final void run() {
                    rc.a(applicationContext, acBasicInfoBean.bizAppId, acOpenCoreSourceInfo, resultReceiver, AcOpenTraceConstant$AuthorizeNetScene.LOGIN.scene);
                }
            });
            return;
        }
        AcLogUtil.i("AcOpenAuthIpcExecutor", "openLoginWeb response fail -" + acOpenCoreSourceInfo.getAppTraceId(), true);
        ee.v(context).A(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), gi.b("fail", acSdkNetResponse.getCode() + "", acSdkNetResponse.getErrorMessage()));
        yc.g(resultReceiver, acSdkNetResponse.getCode(), acSdkNetResponse.getErrorMessage());
    }

    @Override // com.oplus.aiunit.vision.yc, com.oplus.aiunit.vision.io9
    public void a(final Context context, final AcBasicInfoBean acBasicInfoBean, @Nullable String str, @Nullable String str2, final ResultReceiver resultReceiver) {
        super.a(context, acBasicInfoBean, str, str2, resultReceiver);
        final AcOpenCoreSourceInfo acOpenCoreSourceInfo = new AcOpenCoreSourceInfo(acBasicInfoBean.getBizAppI(), str);
        ee.v(context).k(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), gi.a());
        AcLogUtil.i("AcOpenAuthIpcExecutor", "convertSuccessExecute start-" + acOpenCoreSourceInfo.getAppTraceId(), true);
        AcAuthLoginRequestBean acAuthLoginRequestBean = (AcAuthLoginRequestBean) ib.c(str2, AcAuthLoginRequestBean.class);
        if (acAuthLoginRequestBean == null) {
            AcLogUtil.i("AcOpenAuthIpcExecutor", "sendJumpAuthIntent, requestBean = null-" + acOpenCoreSourceInfo.getAppTraceId(), true);
            int code = AcOpenResponseEnum.AUTH_IPC_PARAM_ERROR.getCode();
            ee.v(context).A(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), gi.b("fail", code + "", "requestBean = null"));
            yc.g(resultReceiver, code, "requestBean = null");
            return;
        }
        boolean zHasLoginState = AcOpenStorageHelper.getInstance(context).hasLoginState();
        if (zHasLoginState || acAuthLoginRequestBean.isShowPage()) {
            if (!zHasLoginState) {
                AcResultHelper.sendJumpAction(resultReceiver, ld.q().l(context, AcOpenTraceConstant$OpenWebScene.LOGIN.scene, acOpenCoreSourceInfo, new o9() { // from class: com.oplus.aiunit.vision.sc
                    @Override // com.oplus.aiunit.vision.o9
                    public final void call(Object obj) {
                        vc.i(acOpenCoreSourceInfo, context, acBasicInfoBean, resultReceiver, (AcSdkNetResponse) obj);
                    }
                }));
                return;
            } else {
                final Context applicationContext = context.getApplicationContext();
                zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.tc
                    @Override // java.lang.Runnable
                    public final void run() {
                        rc.a(applicationContext, acBasicInfoBean.bizAppId, acOpenCoreSourceInfo, resultReceiver, AcOpenTraceConstant$AuthorizeNetScene.SILENCE.scene);
                    }
                });
                return;
            }
        }
        AcLogUtil.i("AcOpenAuthIpcExecutor", "sendJumpAuthIntent, isShowPage = false-" + acOpenCoreSourceInfo.getAppTraceId(), true);
        ResponseEnum responseEnum = ResponseEnum.AUTH_NOT_SHOW_PAGE;
        int code2 = responseEnum.getCode();
        String str3 = "need , " + responseEnum.getRemark();
        ee.v(context).A(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), gi.b("fail", code2 + "", str3));
        yc.g(resultReceiver, code2, str3);
    }
}
