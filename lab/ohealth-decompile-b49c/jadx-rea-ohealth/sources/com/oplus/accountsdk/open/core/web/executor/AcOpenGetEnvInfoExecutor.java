package com.oplus.accountsdk.open.core.web.executor;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetEnvInfoExecutor;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.nd;
import com.oplus.aiunit.vision.y9;
import com.oplus.aiunit.vision.zj;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import org.json.JSONException;
import org.json.JSONObject;

@mia(method = "getEnvInfo", product = Constants.PRODUCT)
@Keep
/* loaded from: classes11.dex */
public class AcOpenGetEnvInfoExecutor extends BaseJsApiExecutor {
    private static final String KEY_ENV_INFO = "envInfo";
    private static final String TAG = "AcOpenGetEnvInfoExecutor";

    public static /* synthetic */ void a(AcOpenGetEnvInfoExecutor acOpenGetEnvInfoExecutor, ls9 ls9Var, js9 js9Var) throws JSONException {
        acOpenGetEnvInfoExecutor.getClass();
        try {
            FragmentActivity activity = ls9Var.getActivity();
            if (activity != null && activity.getApplicationContext() != null) {
                Context applicationContext = activity.getApplicationContext();
                AcOpenAccountToken acOpenAccountToken = AcOpenStorageHelper.getInstance(applicationContext).getAcOpenAccountToken();
                String str = "";
                String deviceId = acOpenAccountToken != null ? acOpenAccountToken.getDeviceId() : "";
                if (TextUtils.isEmpty(deviceId)) {
                    deviceId = AcOpenStorageHelper.getInstance(applicationContext).getOpenId(applicationContext.getPackageName());
                }
                if (deviceId != null) {
                    str = deviceId;
                }
                String strB = y9.b(applicationContext, "31288517", str, nd.a, "00e7ec6745698936072925f64fc2a3e8");
                if (TextUtils.isEmpty(strB)) {
                    acOpenGetEnvInfoExecutor.invokeFailed(js9Var, "envInfo is empty");
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(KEY_ENV_INFO, strB);
                acOpenGetEnvInfoExecutor.invokeSuccess(js9Var, jSONObject);
                return;
            }
            acOpenGetEnvInfoExecutor.invokeFailed(js9Var, "activity or context is null");
        } catch (Exception e) {
            AcLogUtil.e(TAG, "getEnvInfo error: " + e.getMessage());
            acOpenGetEnvInfoExecutor.invokeFailed(js9Var, "error: " + e.getMessage());
        }
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(final ls9 ls9Var, a aVar, final js9 js9Var) {
        AcLogUtil.i(TAG, "getEnvInfo", true);
        if (ls9Var == null || ls9Var.getActivity() == null) {
            invokeFailed(js9Var, "activity is null");
        } else {
            zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.ne
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    AcOpenGetEnvInfoExecutor.a(this.i, ls9Var, js9Var);
                }
            });
        }
    }
}
