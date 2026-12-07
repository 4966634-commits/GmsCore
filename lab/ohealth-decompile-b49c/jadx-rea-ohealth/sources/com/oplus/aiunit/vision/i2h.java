package com.oplus.aiunit.vision;

import android.util.Log;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class i2h {
    public int b;
    public String c;
    public String a = getClass().getSimpleName();
    public String d = a();

    public i2h(int i, String str) {
        this.b = i;
        this.c = str;
    }

    public String a() {
        try {
            this.d = new JSONObject(this.c).getJSONObject("data").optString("reportId");
        } catch (JSONException e) {
            Log.e(this.a, "json exception:" + e.toString());
        }
        return this.d;
    }
}
