package com.oplus.accountsdk.open.core.web.executor;

import androidx.annotation.Keep;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.lm;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import org.json.JSONException;
import org.json.JSONObject;

@mia(method = "get_duid", product = Constants.PRODUCT)
@Keep
/* loaded from: classes11.dex */
public class GetDUIDExecutor extends BaseJsApiExecutor {
    private static String TAG = "GetDUIDExecutor";

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("X-Client-DUID", AcOpenStorageHelper.getInstance(ls9Var.getActivity()).getOpenId(ls9Var.getActivity().getPackageName()));
            invokeSuccess(js9Var, jSONObject);
        } catch (Exception e) {
            lm.c(TAG, e.getMessage());
            invokeFailed(js9Var);
        }
    }
}
