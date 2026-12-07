package com.oplus.accountsdk.open.core.web.executor;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.web.executor.AcOpenInvalidTokenExecutor;
import com.oplus.aiunit.vision.ee;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ld;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.me;
import com.oplus.aiunit.vision.mi;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.qf;
import com.oplus.aiunit.vision.zj;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import com.platform.usercenter.account.ams.ipc.ResponseEnum;

@mia(method = AcOpenInvalidTokenExecutor.TAG, product = "accountExternalSdk")
@Keep
/* loaded from: classes11.dex */
public class AcOpenInvalidTokenExecutor extends BaseJsApiExecutor {
    private static final String TAG = "invalidToken";

    public static /* synthetic */ void a(AcOpenInvalidTokenExecutor acOpenInvalidTokenExecutor, ls9 ls9Var, AcOpenCoreSourceInfo acOpenCoreSourceInfo, Activity activity, js9 js9Var) {
        acOpenInvalidTokenExecutor.getClass();
        ee.v(ls9Var.getActivity()).k(acOpenCoreSourceInfo.getAppId(), acOpenCoreSourceInfo.getAppTraceId(), mi.b());
        AcSdkNetResponse<String, Object> acSdkNetResponseLogout = acOpenInvalidTokenExecutor.logout(activity.getApplicationContext(), acOpenCoreSourceInfo);
        if (acSdkNetResponseLogout.isSuccess()) {
            AcLogUtil.i(TAG, "isSuccess");
            acOpenInvalidTokenExecutor.invokeSuccess(js9Var);
            ee.v(ls9Var.getActivity()).k(acOpenCoreSourceInfo.getAppId(), acOpenCoreSourceInfo.getAppTraceId(), mi.a("success", "", ""));
            return;
        }
        acOpenInvalidTokenExecutor.invokeFailed(js9Var);
        ee.v(ls9Var.getActivity()).k(acOpenCoreSourceInfo.getAppId(), acOpenCoreSourceInfo.getAppTraceId(), mi.a("fail", acSdkNetResponseLogout.getCode() + "", acSdkNetResponseLogout.getErrorMessage()));
    }

    private AcSdkNetResponse<String, Object> logout(Context context, AcOpenCoreSourceInfo acOpenCoreSourceInfo) {
        AcOpenAccountToken acOpenAccountToken = AcOpenStorageHelper.getInstance(context).getAcOpenAccountToken();
        if (acOpenAccountToken == null) {
            return AcSdkNetResponse.createError(ResponseEnum.ERROR_NOT_AUTH.getCode(), "getAcOpenAccountToken is null", "");
        }
        AcSdkNetResponse<String, Object> acSdkNetResponseA = qf.a(context, acOpenAccountToken.getSecondaryToken(), acOpenCoreSourceInfo);
        if (!acSdkNetResponseA.isSuccess()) {
            return AcSdkNetResponse.createError(acSdkNetResponseA.getCode(), acSdkNetResponseA.getErrorMessage(), acSdkNetResponseA.getNetMessage() != null ? acSdkNetResponseA.getNetMessage() : "");
        }
        ld.q().s(context, acOpenCoreSourceInfo.getAppTraceId());
        AcLogUtil.e(TAG, TAG);
        return acSdkNetResponseA;
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(final ls9 ls9Var, a aVar, final js9 js9Var) {
        final AcOpenCoreSourceInfo acOpenCoreSourceInfoA = me.a(ls9Var);
        final FragmentActivity activity = ls9Var.getActivity();
        if (activity == null || activity.getApplicationContext() == null) {
            AcLogUtil.e(TAG, "activity or application is null");
            invokeFailed(js9Var);
            return;
        }
        AcLogUtil.i(TAG, "handleJsApi invoke traceId=" + acOpenCoreSourceInfoA.getAppTraceId(), true);
        zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.kf
            @Override // java.lang.Runnable
            public final void run() {
                AcOpenInvalidTokenExecutor.a(this.i, ls9Var, acOpenCoreSourceInfoA, activity, js9Var);
            }
        });
    }
}
