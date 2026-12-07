package com.oplus.accountsdk.open.core.third.executor;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.cg;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import org.json.JSONObject;

@mia(method = AcOpenOpIsLoginExecutor.JS_KEY_IS_OP_LOGIN, product = "accountExternalSdk")
@Keep
/* loaded from: classes11.dex */
public class AcOpenOpIsLoginExecutor extends BaseJsApiExecutor {
    private static final String JS_KEY_IS_OP_LOGIN = "isOpLogin";
    private static final String TAG = "AcOpenOpIsLoginExecutor";
    private final cg mAcOpenOpLoginWrapper = new cg();

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        try {
            String str = "";
            FragmentActivity activity = ls9Var.getActivity();
            if (activity != null && activity.getApplicationContext() != null) {
                if (activity.getIntent() != null) {
                    String stringExtra = activity.getIntent().getStringExtra(Constants.KEY_TRACE_ID);
                    if (!TextUtils.isEmpty(stringExtra)) {
                        str = stringExtra;
                    }
                }
                boolean zB = this.mAcOpenOpLoginWrapper.b(activity);
                AcLogUtil.i(TAG, "handleJsApi invoke traceId=" + str + "----isLogin=" + zB, true);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(JS_KEY_IS_OP_LOGIN, zB);
                invokeSuccess(js9Var, jSONObject);
                return;
            }
            AcLogUtil.e(TAG, "activity or application is null");
            invokeFailed(js9Var, "activity or application is null");
        } catch (Throwable th) {
            AcLogUtil.e(TAG, "handleJsApi failed! exception:" + th.getMessage());
            invokeFailed(js9Var, "handleJsApi failed! exception");
        }
    }
}
