package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.annotation.Nullable;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.constants.AcOpenTraceConstant$AuthorizeNetScene;
import com.oplus.accountsdk.open.core.constants.AcOpenTraceConstant$OpenWebScene;
import com.oplus.accountsdk.open.core.constants.AcOpenTraceConstant$RefreshTokenNetScene;
import com.oplus.accountsdk.open.core.interceptor.AcOpenTokenInvalidInterceptor;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.platform.usercenter.account.ams.ipc.AcBasicInfoBean;
import com.platform.usercenter.account.ams.ipc.AcResultHelper;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;

/* loaded from: classes11.dex */
public class hg extends yc {
    public static /* synthetic */ void i(final Context context, final AcOpenCoreSourceInfo acOpenCoreSourceInfo, final ResultReceiver resultReceiver, final AcBasicInfoBean acBasicInfoBean) {
        AcSdkNetResponse<AcOpenAccountToken, Object> acSdkNetResponseU = ld.q().u(context.getApplicationContext(), acOpenCoreSourceInfo, AcOpenTraceConstant$RefreshTokenNetScene.ACCOUNT.scene);
        if (acSdkNetResponseU != null && acSdkNetResponseU.isSuccess()) {
            AcLogUtil.i("AcOpenRefreshIpcExecutor", "refresh success-" + acOpenCoreSourceInfo.getAppTraceId(), true);
            yc.h(resultReceiver, new Bundle());
            ee.v(context).A(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), qi.b("success", "", ""));
            return;
        }
        if (acSdkNetResponseU != null && AcOpenTokenInvalidInterceptor.b(acSdkNetResponseU.getCode())) {
            AcLogUtil.i("AcOpenRefreshIpcExecutor", "refresh fail openLoginWeb-" + acOpenCoreSourceInfo.getAppTraceId(), true);
            ee.v(context).k(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), qi.c(acSdkNetResponseU.getCode() + ""));
            AcResultHelper.sendJumpAction(resultReceiver, ld.q().l(context, AcOpenTraceConstant$OpenWebScene.LOGIN.scene, acOpenCoreSourceInfo, new o9() { // from class: com.oplus.aiunit.vision.fg
                @Override // com.oplus.aiunit.vision.o9
                public final void call(Object obj) {
                    hg.k(acOpenCoreSourceInfo, context, acBasicInfoBean, resultReceiver, (AcSdkNetResponse) obj);
                }
            }));
            return;
        }
        AcLogUtil.i("AcOpenRefreshIpcExecutor", "refresh fail-" + acOpenCoreSourceInfo.getAppTraceId(), true);
        int code = acSdkNetResponseU != null ? acSdkNetResponseU.getCode() : ResponseEnum.ERROR_UNKNOWN_INNER_ERROR.getCode();
        String errorMessage = acSdkNetResponseU != null ? acSdkNetResponseU.getErrorMessage() : "refreshAccountToken response null";
        ee.v(context).A(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), qi.b("fail", code + "", errorMessage));
        yc.g(resultReceiver, code, errorMessage);
    }

    public static /* synthetic */ void k(final AcOpenCoreSourceInfo acOpenCoreSourceInfo, Context context, final AcBasicInfoBean acBasicInfoBean, final ResultReceiver resultReceiver, AcSdkNetResponse acSdkNetResponse) {
        if (acSdkNetResponse.isSuccess()) {
            AcLogUtil.i("AcOpenRefreshIpcExecutor", "refresh openLoginWeb login-only ok, post authTokenNet REFRESH traceId=" + acOpenCoreSourceInfo.getAppTraceId(), true);
            final Context applicationContext = context.getApplicationContext();
            zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.gg
                @Override // java.lang.Runnable
                public final void run() {
                    rc.a(applicationContext, acBasicInfoBean.bizAppId, acOpenCoreSourceInfo, resultReceiver, AcOpenTraceConstant$AuthorizeNetScene.REFRESH.scene);
                }
            });
            return;
        }
        AcLogUtil.i("AcOpenRefreshIpcExecutor", "openLoginWeb resp fail -" + acOpenCoreSourceInfo.getAppTraceId(), true);
        ee.v(context).A(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), gi.b("fail", acSdkNetResponse.getCode() + "", acSdkNetResponse.getErrorMessage()));
        yc.g(resultReceiver, acSdkNetResponse.getCode(), acSdkNetResponse.getErrorMessage());
    }

    @Override // com.oplus.aiunit.vision.yc, com.oplus.aiunit.vision.io9
    public void a(final Context context, final AcBasicInfoBean acBasicInfoBean, @Nullable String str, @Nullable String str2, final ResultReceiver resultReceiver) {
        super.a(context, acBasicInfoBean, str, str2, resultReceiver);
        final AcOpenCoreSourceInfo acOpenCoreSourceInfo = new AcOpenCoreSourceInfo(acBasicInfoBean.getBizAppI(), str);
        AcLogUtil.i("AcOpenRefreshIpcExecutor", "execute start-" + acOpenCoreSourceInfo.getAppTraceId(), true);
        ee.v(context).k(acBasicInfoBean.bizAppId, acOpenCoreSourceInfo.getAppTraceId(), qi.a());
        zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.eg
            @Override // java.lang.Runnable
            public final void run() {
                hg.i(context, acOpenCoreSourceInfo, resultReceiver, acBasicInfoBean);
            }
        });
    }
}
