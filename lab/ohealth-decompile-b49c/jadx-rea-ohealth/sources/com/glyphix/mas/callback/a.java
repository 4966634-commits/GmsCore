package com.glyphix.mas.callback;

import androidx.core.app.NotificationCompat;
import com.glyphix.mas.utils.GxLogger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class a {
    private static String a = "MasCallbackManager";
    private static Map<String, GlyphixResolver> b = new HashMap();

    public static void a(String str, String str2, String str3) throws JSONException {
        if (!b.containsKey(str)) {
            GxLogger.getInstance().warning(a, "not find callback by resolver_id: " + str);
            return;
        }
        GlyphixResolver glyphixResolver = b.get(str);
        try {
            JSONObject jSONObject = new JSONObject(str3);
            if (jSONObject.getInt("code") != 200) {
                glyphixResolver.onFailed(jSONObject);
            } else if (str2.equals("onComplete")) {
                glyphixResolver.onSuccess(jSONObject);
            } else if (str2.equals("onProgress")) {
                glyphixResolver.onProgress(jSONObject);
            }
        } catch (NullPointerException | JSONException e) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", 500);
                jSONObject2.put(NotificationCompat.CATEGORY_MESSAGE, e.getMessage() + " " + str3);
                glyphixResolver.onFailed(jSONObject2);
            } catch (NullPointerException | JSONException unused) {
            }
        }
    }

    public static void b(String str, GlyphixResolver glyphixResolver) {
        int iIdentityHashCode = System.identityHashCode(glyphixResolver);
        b.remove(str + "_" + iIdentityHashCode);
    }

    public static void a(String str, GlyphixResolver glyphixResolver) {
        a(str, Integer.toString(System.identityHashCode(glyphixResolver)), glyphixResolver);
    }

    public static void a(String str, String str2, GlyphixResolver glyphixResolver) {
        b.put(str + "_" + str2, glyphixResolver);
    }
}
