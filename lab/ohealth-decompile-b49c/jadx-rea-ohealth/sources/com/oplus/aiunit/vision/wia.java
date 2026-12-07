package com.oplus.aiunit.vision;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class wia {
    public static boolean a(JSONObject jSONObject, String str) throws JSONException {
        return jSONObject == null || TextUtils.isEmpty(str) || jSONObject.isNull(str) || jSONObject.get(str) == JSONObject.NULL;
    }

    public static String b(JSONObject jSONObject, String str) throws JSONException {
        return a(jSONObject, str) ? "" : jSONObject.getString(str);
    }
}
