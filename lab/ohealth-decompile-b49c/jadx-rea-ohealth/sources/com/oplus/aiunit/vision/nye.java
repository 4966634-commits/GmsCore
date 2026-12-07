package com.oplus.aiunit.vision;

import com.heytap.health.network.core.BaseResponse;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class nye {

    public interface a {
        @x1e("v1/c2s/survey/privacy")
        ocd<BaseResponse<Object>> a(@gy1 Object obj);
    }

    public static Map<String, String> a(String str, String str2) {
        HashMap map = new HashMap();
        map.put("androidId", xim.i());
        map.put("time", str2);
        map.put("appVersion", tg0.e + "");
        map.put("privacyVersion", str);
        return map;
    }

    public static ocd<BaseResponse<Object>> b(String str, String str2) {
        f2b.c("PrivacyReporter", "report() called with: code = [" + str + "], json = [" + str2 + "]");
        if (!"privacyApp".equals(str) && !"privacyWatch".equals(str)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("surveyCode", str);
        map.put("answer", str2);
        return ((a) k3h.d(a.class)).a(map).D0(mqh.d()).h0(mqh.d());
    }
}
