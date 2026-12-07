package com.oplus.accountsdk.open.core.third.executor;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.heytap.webview.extension.jsapi.a;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import com.oplus.aiunit.vision.js9;
import com.oplus.aiunit.vision.ls9;
import com.oplus.aiunit.vision.mia;
import com.oplus.aiunit.vision.qc;
import com.platform.account.webview.executor.base.BaseJsApiExecutor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

@mia(method = "getThirdPartyConfig", product = "accountExternalSdk")
@Keep
/* loaded from: classes11.dex */
public class AcOpenThirdConfigExecutor extends BaseJsApiExecutor {
    private static final String CONFIG_KEY_APPID = "appid";
    private static final String REQ_KEY_TYPE = "type";
    private static final String TAG = "AcOpenThirdConfigExecutor";
    private static final String TYPE_GOOGLE = "GOOGLE";

    private JSONObject buildGoogleConfig(Context context) throws Exception {
        JSONObject jSONObject = new JSONObject();
        String googleAppId = getGoogleAppId(context);
        if (googleAppId == null) {
            googleAppId = "";
        }
        jSONObject.put(CONFIG_KEY_APPID, googleAppId);
        return jSONObject;
    }

    private JSONObject buildResponse(Context context, List<String> list) throws Exception {
        JSONObject jSONObject = new JSONObject();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (TYPE_GOOGLE.equalsIgnoreCase(it.next())) {
                jSONObject.put(TYPE_GOOGLE, buildGoogleConfig(context));
            }
        }
        return jSONObject;
    }

    @Nullable
    private String getGoogleAppId(Context context) {
        return qc.a(context, "google_app_key");
    }

    private List<String> parseRequestTypes(a aVar) {
        ArrayList arrayList = new ArrayList();
        if (aVar != null) {
            JSONObject jsonObject = aVar.getJsonObject();
            if (jsonObject.has("type")) {
                Object objOpt = jsonObject.opt("type");
                if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String strTrim = jSONArray.optString(i, "").trim();
                        if (!strTrim.isEmpty() && !arrayList.contains(strTrim)) {
                            arrayList.add(strTrim);
                        }
                    }
                } else {
                    String strTrim2 = jsonObject.optString("type", "").trim();
                    if (!strTrim2.isEmpty()) {
                        arrayList.add(strTrim2);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // com.platform.account.webview.executor.base.BaseJsApiExecutor
    public void handleJsApi(ls9 ls9Var, a aVar, js9 js9Var) {
        try {
            FragmentActivity activity = ls9Var.getActivity();
            if (activity != null && activity.getApplicationContext() != null) {
                List<String> requestTypes = parseRequestTypes(aVar);
                if (requestTypes.isEmpty()) {
                    AcLogUtil.e(TAG, "request type is empty or invalid");
                    invokeFailed(js9Var, "request type is empty or invalid");
                    return;
                }
                AcLogUtil.i(TAG, "getThirdPartyConfig types=" + requestTypes);
                invokeSuccess(js9Var, buildResponse(activity.getApplicationContext(), requestTypes));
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
