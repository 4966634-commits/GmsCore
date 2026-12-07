package com.oplus.accountsdk.open.core.web.executor;

import android.content.Context;
import android.os.Build;
import androidx.annotation.Keep;
import com.heytap.health.band.cities.CityBean;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.accountsdk.open.core.config.AcOpenCoreConfig;
import com.oplus.accountsdk.open.core.storage.AcOpenStorageHelper;
import com.oplus.aiunit.vision.bd;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ke;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.qc;
import com.oplus.aiunit.vision.y9;
import com.platform.account.webview.constant.Constants;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import java.util.Calendar;
import java.util.Locale;
import org.json.JSONObject;

@mia(method = "getClientContext", product = Constants.JsbConstants.PRODUCT_VIP)
@Keep
/* loaded from: classes11.dex */
public class AcOpenGetClientContextExecutor extends BaseJsApiExecutor {
    private static final String TAG = "AcOpenGetClientContextExecutor";

    public static JSONObject getClientContextJsonObject(Context context, AcOpenCoreConfig acOpenCoreConfig) throws Exception {
        JSONObject jSONObject = new JSONObject();
        String packageName = context.getPackageName();
        String openId = AcOpenStorageHelper.getInstance(context).getOpenId(packageName);
        String country = acOpenCoreConfig.getCountry();
        String deviceId = AcOpenStorageHelper.getInstance(context).getDeviceId();
        jSONObject.put("GUID", openId);
        jSONObject.put("model", Build.MODEL);
        jSONObject.put("deviceId", deviceId);
        jSONObject.put("ColorOsVersion", "0");
        jSONObject.put("romBuildDisplay", Build.DISPLAY);
        jSONObject.put("packagename", packageName);
        jSONObject.put("appVersion", y9.e(context));
        jSONObject.put("openId", openId);
        jSONObject.put("fromPackageName", packageName);
        jSONObject.put("language", ke.a());
        jSONObject.put("languageTag", ke.b(context));
        jSONObject.put("payApkVersionCode", 0);
        jSONObject.put("deviceRegion", country);
        jSONObject.put("buzRegion", "");
        jSONObject.put(CityBean.LOCALE, Locale.getDefault().toString());
        jSONObject.put("timeZone", Calendar.getInstance().getTimeZone().getID());
        jSONObject.put("isHTExp", qc.h());
        return jSONObject;
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        try {
            if (ls9Var.getActivity() != null) {
                AcOpenCoreConfig acOpenCoreConfigA = bd.c().a();
                if (acOpenCoreConfigA == null) {
                    invokeFailed(js9Var, "config is null");
                } else {
                    invokeSuccess(js9Var, getClientContextJsonObject(ls9Var.getActivity(), acOpenCoreConfigA));
                }
            }
        } catch (Throwable th) {
            AcLogUtil.e(TAG, "handleJsApi failed! exception:" + th.getMessage());
            invokeFailed(js9Var, "json transform");
        }
    }
}
