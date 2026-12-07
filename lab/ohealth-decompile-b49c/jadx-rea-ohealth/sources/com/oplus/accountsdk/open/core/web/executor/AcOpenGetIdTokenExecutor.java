package com.oplus.accountsdk.open.core.web.executor;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.me;
import com.oplus.aiunit.vision.mia;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import org.json.JSONException;
import org.json.JSONObject;

@mia(method = "getIdToken", product = Constants.PRODUCT)
@Keep
/* loaded from: classes11.dex */
public class AcOpenGetIdTokenExecutor extends BaseJsApiExecutor {
    private static final String KEY_ID_TOKEN = "idToken";
    private static final String TAG = "AcOpenGetIdTokenExecutor";

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) throws JSONException {
        AcLogUtil.i(TAG, "getIdToken", true);
        if (ls9Var == null || ls9Var.getActivity() == null) {
            invokeFailed(js9Var, "activity is null");
            return;
        }
        try {
            AcLogUtil.i(TAG, "getIdToken invoke traceId=" + me.a(ls9Var).getAppTraceId(), true);
            AcOpenAccountToken acOpenAccountToken = AcOpenStorageHelper.getInstance(ls9Var.getActivity()).getAcOpenAccountToken();
            if (acOpenAccountToken == null) {
                invokeFailed(js9Var, "user is not login");
                return;
            }
            String idToken = acOpenAccountToken.getIdToken();
            if (TextUtils.isEmpty(idToken)) {
                invokeFailed(js9Var, "user is not login");
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(KEY_ID_TOKEN, idToken);
            invokeSuccess(js9Var, jSONObject);
        } catch (Exception e) {
            AcLogUtil.e(TAG, "getIdToken error: " + e.getMessage());
            invokeFailed(js9Var, "error: " + e.getMessage());
        }
    }
}
