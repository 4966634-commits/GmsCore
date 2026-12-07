package com.oplus.accountsdk.open.core.third.executor;

import android.app.Activity;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.cg;
import com.oplus.aiunit.vision.ib;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.xe;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

@mia(method = "getSupportThirdLoginTypes", product = "accountExternalSdk")
@Keep
/* loaded from: classes11.dex */
public class AcOpenThirdLoginSupportExecutor extends BaseJsApiExecutor {
    private static final String JS_KEY_LOGIN_TYPES = "loginTypes";
    private static final String TAG = "AcOpenThirdLoginSupportExecutor";

    private List<String> getSupportThirdLoginTypes(Activity activity) {
        ArrayList arrayList = new ArrayList();
        if (new cg().c(activity)) {
            arrayList.add("OP_AUTH");
        }
        if (new xe().b(activity)) {
            arrayList.add("GG");
        }
        return arrayList;
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        try {
            String str = "";
            Activity activity = ls9Var.getActivity();
            if (activity != null && activity.getApplicationContext() != null) {
                if (activity.getIntent() != null) {
                    String stringExtra = activity.getIntent().getStringExtra(Constants.KEY_TRACE_ID);
                    if (!TextUtils.isEmpty(stringExtra)) {
                        str = stringExtra;
                    }
                }
                String strD = ib.d(getSupportThirdLoginTypes(activity));
                AcLogUtil.i(TAG, "handleJsApi invoke traceId=" + str + "----loginTypes =" + strD, true);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(JS_KEY_LOGIN_TYPES, strD);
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
