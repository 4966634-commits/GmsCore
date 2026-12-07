package com.glyphix.mas.api;

import com.glyphix.mas.callback.GlyphixResolver;
import com.glyphix.mas.common.b;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class GxSpeed {
    private static String moduleName = "GxSpeed";

    public static void speed(Integer num, GlyphixResolver glyphixResolver) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", num);
            b.a("speed_test_svc", jSONObject, moduleName, glyphixResolver);
        } catch (JSONException unused) {
        }
    }
}
