package com.glyphix.mas.common;

import androidx.core.app.NotificationCompat;
import com.glyphix.mas.GxMas;
import com.glyphix.mas.callback.GlyphixResolver;
import com.glyphix.mas.utils.GxLogger;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class b {
    private static String a = "com.glyphix.mas.common.b";
    private static boolean b = false;

    public static String a(String str, JSONObject jSONObject, String str2, GlyphixResolver glyphixResolver) throws JSONException {
        Objects.requireNonNull(glyphixResolver);
        try {
            if (!a()) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 1000);
                jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, "mas is not initialized");
                jSONObject2.put("values", "");
                glyphixResolver.onFailed(jSONObject2);
                return "";
            }
            String str3 = str2 + "_" + System.identityHashCode(glyphixResolver);
            jSONObject.put("gx_mas_resolver_id", str3);
            jSONObject.put("gx_mas_rpc_timeout", glyphixResolver.timeout());
            jSONObject.put("gx_mas_rpc_retry", glyphixResolver.retry());
            com.glyphix.mas.callback.a.a(str2, glyphixResolver);
            GxMas.execLpc(str, jSONObject.toString());
            GxLogger.getInstance().debug("exec lpc ", str, " args ", jSONObject.toString());
            return str3;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static synchronized boolean a() {
        return b;
    }

    public static synchronized void a(boolean z) {
        b = z;
    }
}
