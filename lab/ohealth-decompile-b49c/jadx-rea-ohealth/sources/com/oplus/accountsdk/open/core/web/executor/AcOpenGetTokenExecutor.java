package com.oplus.accountsdk.open.core.web.executor;

import android.app.Activity;
import android.util.ArrayMap;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.net.data.AcSdkNetResponse;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountInfo;
import com.oplus.accountsdk.open.core.storage.table.AcOpenAccountToken;
import com.oplus.accountsdk.open.core.trace.AcOpenCoreSourceInfo;
import com.oplus.accountsdk.open.core.utils.AcOpenCoreNetworkUtil;
import com.oplus.accountsdk.open.core.web.executor.AcOpenGetTokenExecutor;
import com.oplus.aiunit.vision.dc;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.me;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.zj;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import org.json.JSONObject;

@mia(method = "getToken", product = Constants.JsbConstants.PRODUCT_VIP)
@Keep
/* loaded from: classes11.dex */
public class AcOpenGetTokenExecutor extends BaseJsApiExecutor {
    public static final String ACCOUNT_NAME_KEY = "accountName";
    public static final String COUNTRY_KEY = "country";
    public static final String SSOID_KEY = "ssoid";
    private static final String TAG = "AcOpenGetTokenExecutor";

    public static /* synthetic */ void a(AcOpenGetTokenExecutor acOpenGetTokenExecutor, Activity activity, js9 js9Var, AcOpenStorageHelper acOpenStorageHelper) {
        AcSdkNetResponse<String, Object> acSdkNetResponseTriggerConvertOnly = acOpenGetTokenExecutor.triggerConvertOnly(activity);
        if (acSdkNetResponseTriggerConvertOnly.isSuccess()) {
            acOpenGetTokenExecutor.doGetTokenAndCallback(acOpenStorageHelper, js9Var);
            return;
        }
        AcLogUtil.i(TAG, "getToken convert fail_" + acSdkNetResponseTriggerConvertOnly.getErrorMessage());
        acOpenGetTokenExecutor.invokeFailed(js9Var, acSdkNetResponseTriggerConvertOnly.getCode(), "getToken convert fail");
    }

    private void doGetTokenAndCallback(AcOpenStorageHelper acOpenStorageHelper, js9 js9Var) {
        AcOpenAccountToken acOpenAccountToken = acOpenStorageHelper.getAcOpenAccountToken();
        AcOpenAccountInfo acOpenAccountInfo = acOpenStorageHelper.getAcOpenAccountInfo();
        if (acOpenAccountToken == null) {
            invokeFailed(js9Var);
            return;
        }
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put(zzfjs.zzad, acOpenAccountToken.getAccessToken());
        arrayMap.put("ssoid", acOpenAccountToken.getSsoid());
        arrayMap.put(ACCOUNT_NAME_KEY, acOpenAccountInfo != null ? acOpenAccountInfo.getAccountName() : "");
        arrayMap.put(COUNTRY_KEY, acOpenAccountInfo != null ? acOpenAccountInfo.getCountry() : "");
        invokeSuccess(js9Var, new JSONObject(arrayMap));
    }

    private AcSdkNetResponse<String, Object> triggerConvertOnly(Activity activity) {
        return AcOpenCoreNetworkUtil.getInstance(activity).retrofitCallSync(((dc) AcOpenCoreNetworkUtil.getInstance(activity).getAcNetRequestService(dc.class)).f());
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, final js9 js9Var) {
        final FragmentActivity activity = ls9Var.getActivity();
        if (activity == null) {
            AcLogUtil.e(TAG, "getToken activity is null");
            invokeFailed(js9Var);
            return;
        }
        AcOpenCoreSourceInfo acOpenCoreSourceInfoA = me.a(ls9Var);
        final AcOpenStorageHelper acOpenStorageHelper = AcOpenStorageHelper.getInstance(activity);
        AcLogUtil.i(TAG, "getToken handleJsApi invoke traceId=" + acOpenCoreSourceInfoA.getAppTraceId(), true);
        if (acOpenStorageHelper.needConvert()) {
            zj.a().g(new Runnable() { // from class: com.oplus.aiunit.vision.oe
                @Override // java.lang.Runnable
                public final void run() {
                    AcOpenGetTokenExecutor.a(this.i, activity, js9Var, acOpenStorageHelper);
                }
            });
        } else {
            doGetTokenAndCallback(acOpenStorageHelper, js9Var);
        }
    }
}
