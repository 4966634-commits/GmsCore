package com.heytap.health.core.webservice.js.function;

import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.heytap.health.core.webservice.js.JsNameSpace;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

@JsNameSpace(namespace = "NearMeStatistics")
/* loaded from: classes10.dex */
public class JsStatistics {
    private static final String TAG = "JsStatistics";

    @JavascriptInterface
    public void onCommon(String str, String str2, String str3) {
        JSONObject jSONObject;
        f2b.c(TAG, String.format("onCommon:\neventTag = %s\neventId = %s\nlogMap = %s", str, str2, str3));
        HashMap map = null;
        if (TextUtils.isEmpty(str3)) {
            jSONObject = null;
        } else {
            try {
                jSONObject = new JSONObject(str3);
            } catch (JSONException e) {
                f2b.c(TAG, String.valueOf(e));
            }
        }
        if (jSONObject != null) {
            map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
        }
        if (map != null) {
            dxg.g(str2, map);
        } else {
            dxg.f(str2);
        }
    }
}
