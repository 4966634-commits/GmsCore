package com.oplus.accountsdk.open.core.third.executor;

import android.app.Activity;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.third.executor.AcOpenGgLoginExecutor;
import com.oplus.aiunit.vision.ib;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.oo9;
import com.oplus.aiunit.vision.xe;
import com.platform.account.third.api.data.AuthorizedBean;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import org.json.JSONException;
import org.json.JSONObject;

@mia(method = "ggLoginAndAuth", product = "accountExternalSdk")
@Keep
/* loaded from: classes11.dex */
public class AcOpenGgLoginExecutor extends BaseJsApiExecutor {
    private static final String TAG = "AcOpenGgLoginExecutor";
    private final xe mAcOpenGgLoginWrapper = new xe();

    public static /* synthetic */ void a(AcSdkNetResponse acSdkNetResponse) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerLoginResult(Activity activity, js9 js9Var, String str, long j, AcSdkNetResponse<AuthorizedBean, Object> acSdkNetResponse) {
        if (acSdkNetResponse == null) {
            AcLogUtil.e(TAG, "gg auth resource is null");
            invokeFailed(js9Var, "gg auth resource is null");
            return;
        }
        if (!acSdkNetResponse.isSuccess()) {
            AcLogUtil.e(TAG, "gg auth error code = " + acSdkNetResponse.getCode() + "  msg = " + acSdkNetResponse.getErrorMessage());
            invokeFailed(js9Var, "gg auth error code = " + acSdkNetResponse.getCode() + "  msg = " + acSdkNetResponse.getErrorMessage());
            return;
        }
        AuthorizedBean data = acSdkNetResponse.getData();
        if (data == null || data.getAccessToken() == null) {
            AcLogUtil.e(TAG, "gg auth thirdPartyBean or authorizedBean is null");
            invokeFailed(js9Var, "gg auth thirdPartyBean or authorizedBean is null");
            return;
        }
        try {
            AcLogUtil.i(TAG, " gg auth status is succeed");
            invokeSuccess(js9Var, new JSONObject(ib.d(data)));
        } catch (JSONException e) {
            AcLogUtil.e(TAG, "JSONException error = " + e.getMessage());
            invokeFailed(js9Var, "JSONException error");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleJsApi(ls9 ls9Var, a aVar, final js9 js9Var) {
        AcOpenGgLoginExecutor acOpenGgLoginExecutor;
        js9 js9Var2;
        Throwable th;
        final String str;
        try {
            final FragmentActivity activity = ls9Var.getActivity();
            try {
                if (activity == null || activity.getApplicationContext() == null) {
                    AcLogUtil.e(TAG, "activity or application is null");
                    invokeFailed(js9Var, "activity or application is null");
                    return;
                }
                try {
                    if (!this.mAcOpenGgLoginWrapper.b(activity)) {
                        AcLogUtil.e(TAG, "gg auth not support");
                        invokeFailed(js9Var, "gg auth not support");
                        return;
                    }
                    if (activity.getIntent() != null) {
                        String stringExtra = activity.getIntent().getStringExtra(Constants.KEY_TRACE_ID);
                        str = !TextUtils.isEmpty(stringExtra) ? stringExtra : "";
                    }
                    AcLogUtil.i(TAG, "handleJsApi invoke traceId=" + str, true);
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    this.mAcOpenGgLoginWrapper.d(activity, new oo9() { // from class: com.oplus.aiunit.vision.ue
                        @Override // com.oplus.aiunit.vision.oo9
                        public final void a(AcSdkNetResponse acSdkNetResponse) {
                            AcOpenGgLoginExecutor.a(acSdkNetResponse);
                        }
                    });
                    this.mAcOpenGgLoginWrapper.c(activity, new oo9() { // from class: com.oplus.aiunit.vision.ve
                        @Override // com.oplus.aiunit.vision.oo9
                        public final void a(AcSdkNetResponse acSdkNetResponse) {
                            this.a.handlerLoginResult(activity, js9Var, str, jCurrentTimeMillis, acSdkNetResponse);
                        }
                    });
                } catch (Throwable th2) {
                    th = th2;
                    acOpenGgLoginExecutor = this;
                    js9Var2 = js9Var;
                    AcLogUtil.e(TAG, "handleJsApi failed! exception:" + th.getMessage());
                    acOpenGgLoginExecutor.invokeFailed(js9Var2, "handleJsApi failed! exception");
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                AcLogUtil.e(TAG, "handleJsApi failed! exception:" + th.getMessage());
                acOpenGgLoginExecutor.invokeFailed(js9Var2, "handleJsApi failed! exception");
            }
        } catch (Throwable th4) {
            th = th4;
            acOpenGgLoginExecutor = this;
            js9Var2 = js9Var;
        }
    }
}
