package com.oplus.accountsdk.open.core.web.executor;

import android.app.Activity;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.constants.AcOpenTraceConstant$RefreshTokenNetScene;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.web.executor.AcOpenRefreshTokenExecutor;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ld;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.me;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.zj;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;

@mia(method = "refreshToken", product = Constants.PRODUCT)
@Keep
/* loaded from: classes11.dex */
public class AcOpenRefreshTokenExecutor extends BaseJsApiExecutor {
    private static final String TAG = "RefreshTokenExecutor";

    public static /* synthetic */ void a(AcOpenRefreshTokenExecutor acOpenRefreshTokenExecutor, Activity activity, AcOpenCoreSourceInfo acOpenCoreSourceInfo, js9 js9Var) {
        acOpenRefreshTokenExecutor.getClass();
        AcSdkNetResponse<AcOpenAccountToken, Object> acSdkNetResponseU = ld.q().u(activity.getApplicationContext(), acOpenCoreSourceInfo, AcOpenTraceConstant$RefreshTokenNetScene.H5.scene);
        if (acSdkNetResponseU == null || !acSdkNetResponseU.isSuccess()) {
            AcLogUtil.e(TAG, "tokenRefresh fail");
            acOpenRefreshTokenExecutor.invokeFailed(js9Var);
        } else {
            AcLogUtil.i(TAG, "tokenRefresh success");
            acOpenRefreshTokenExecutor.invokeSuccess(js9Var);
        }
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, final js9 js9Var) {
        try {
            final AcOpenCoreSourceInfo acOpenCoreSourceInfoA = me.a(ls9Var);
            final FragmentActivity activity = ls9Var.getActivity();
            if (activity != null && activity.getApplicationContext() != null) {
                AcLogUtil.i(TAG, "handleJsApi invoke traceId=" + acOpenCoreSourceInfoA.getAppTraceId(), true);
                zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.ig
                    @Override // java.lang.Runnable
                    public final void run() {
                        AcOpenRefreshTokenExecutor.a(this.i, activity, acOpenCoreSourceInfoA, js9Var);
                    }
                });
                return;
            }
            AcLogUtil.e(TAG, "activity or application is null", acOpenCoreSourceInfoA.getAppTraceId());
            invokeFailed(js9Var);
        } catch (Throwable th) {
            AcLogUtil.e(TAG, "handleJsApi failed! exception:" + th.getMessage());
            invokeFailed(js9Var, th.getMessage());
        }
    }
}
