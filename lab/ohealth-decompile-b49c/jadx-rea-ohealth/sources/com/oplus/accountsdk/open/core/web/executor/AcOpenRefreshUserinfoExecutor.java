package com.oplus.accountsdk.open.core.web.executor;

import android.app.Activity;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.constants.AcBaseConstants;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.net.bean.AcOpenAccountInfoResponse;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountInfo;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.web.executor.AcOpenRefreshUserinfoExecutor;
import com.oplus.aiunit.vision.gc;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.kh;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.me;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.pd;
import com.oplus.aiunit.vision.zj;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;

@mia(method = "refreshUserinfo", product = Constants.PRODUCT)
@Keep
/* loaded from: classes11.dex */
public class AcOpenRefreshUserinfoExecutor extends BaseJsApiExecutor {
    private static final String TAG = "AcOpenRefreshUserinfoExecutor";

    public static /* synthetic */ void a(final AcOpenRefreshUserinfoExecutor acOpenRefreshUserinfoExecutor, Activity activity, AcOpenCoreSourceInfo acOpenCoreSourceInfo, final js9 js9Var) {
        acOpenRefreshUserinfoExecutor.getClass();
        AcSdkNetResponse<AcOpenAccountInfoResponse, Object> acSdkNetResponseA = gc.a(activity, acOpenCoreSourceInfo.getAppId(), acOpenCoreSourceInfo);
        AcLogUtil.i(TAG, "response " + acSdkNetResponseA.isSuccess() + "_" + acSdkNetResponseA.getErrorMessage(), true);
        if (activity.isFinishing() || activity.isDestroyed()) {
            acOpenRefreshUserinfoExecutor.invokeFailed(js9Var);
            return;
        }
        if (!acSdkNetResponseA.isSuccess()) {
            acOpenRefreshUserinfoExecutor.invokeFailed(js9Var);
            return;
        }
        AcLogUtil.i(TAG, "transferBean ");
        AcOpenAccountInfoResponse data = acSdkNetResponseA.getData();
        AcOpenAccountInfo acOpenAccountInfoA = kh.a(data);
        acOpenAccountInfoA.setLastRequestTimestamp(System.currentTimeMillis());
        AcOpenStorageHelper.getInstance(activity).saveAcOpenAccountInfo(acOpenAccountInfoA);
        kh.b(acOpenAccountInfoA);
        pd.d(activity, String.valueOf(data.hashCode()), AcBaseConstants.b.c);
        AcLogUtil.i(TAG, "saveStringCache info hash");
        zj.a().f(new Runnable() { // from class: com.oplus.aiunit.vision.kg
            @Override // java.lang.Runnable
            public final void run() {
                this.i.invokeSuccess(js9Var);
            }
        });
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, final js9 js9Var) {
        final AcOpenCoreSourceInfo acOpenCoreSourceInfoA = me.a(ls9Var);
        final FragmentActivity activity = ls9Var.getActivity();
        if (activity == null || activity.getApplicationContext() == null) {
            AcLogUtil.e(TAG, "activity or application is null");
            invokeFailed(js9Var);
        } else if (AcOpenStorageHelper.getInstance(ls9Var.getActivity()).hasLoginState()) {
            zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.lg
                @Override // java.lang.Runnable
                public final void run() {
                    AcOpenRefreshUserinfoExecutor.a(this.i, activity, acOpenCoreSourceInfoA, js9Var);
                }
            });
        } else {
            AcLogUtil.e(TAG, "no login");
            invokeFailed(js9Var);
        }
    }
}
