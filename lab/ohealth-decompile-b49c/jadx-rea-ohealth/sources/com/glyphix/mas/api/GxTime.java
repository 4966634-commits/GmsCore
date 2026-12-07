package com.glyphix.mas.api;

import com.glyphix.mas.callback.GlyphixResolver;
import com.glyphix.mas.common.b;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class GxTime {
    private static String moduleName = "GxTime";

    public static void sync(Long l, Integer num, GlyphixResolver glyphixResolver) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timestamp", l);
            jSONObject.put("timezone", num.intValue() / 60);
            jSONObject.put("minute_offset", num.intValue() % 60);
            b.a("time_sync_svc", jSONObject, moduleName, glyphixResolver);
        } catch (Exception unused) {
        }
    }
}
