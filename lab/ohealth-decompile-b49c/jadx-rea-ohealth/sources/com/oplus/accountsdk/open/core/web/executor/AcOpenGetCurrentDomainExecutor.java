package com.oplus.accountsdk.open.core.web.executor;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountInfo;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.me;
import com.oplus.aiunit.vision.mia;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import org.json.JSONException;
import org.json.JSONObject;

@mia(method = AcOpenGetCurrentDomainExecutor.TAG, product = Constants.PRODUCT)
@Keep
/* loaded from: classes11.dex */
public class AcOpenGetCurrentDomainExecutor extends BaseJsApiExecutor {
    private static final String TAG = "getCurrentDomain";

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) throws JSONException {
        try {
            AcOpenCoreSourceInfo acOpenCoreSourceInfoA = me.a(ls9Var);
            FragmentActivity activity = ls9Var.getActivity();
            if (activity != null && activity.getApplicationContext() != null) {
                AcLogUtil.i(TAG, "handleJsApi invoke traceId=" + acOpenCoreSourceInfoA.getAppTraceId(), true);
                JSONObject jSONObject = new JSONObject();
                String hostByCurrentRegion = AcOpenCoreNetworkUtil.getInstance(activity.getApplicationContext()).getHostByCurrentRegion();
                AcOpenAccountInfo acOpenAccountInfo = AcOpenStorageHelper.getInstance(activity.getApplicationContext()).getAcOpenAccountInfo();
                if (acOpenAccountInfo != null && acOpenAccountInfo.getCountry() != null) {
                    String regionAndGetHost = AcOpenCoreNetworkUtil.getInstance(activity.getApplicationContext()).setRegionAndGetHost(acOpenAccountInfo.getCountry());
                    if (!TextUtils.isEmpty(regionAndGetHost)) {
                        hostByCurrentRegion = regionAndGetHost;
                    }
                }
                jSONObject.put("domain", hostByCurrentRegion);
                invokeSuccess(js9Var, jSONObject);
                return;
            }
            AcLogUtil.e(TAG, "handleJsApi failed! activity or context is null **" + acOpenCoreSourceInfoA.getAppTraceId(), true);
            invokeFailed(js9Var);
        } catch (Exception e) {
            AcLogUtil.e(TAG, "error =" + e.getMessage());
            invokeFailed(js9Var);
        }
    }
}
