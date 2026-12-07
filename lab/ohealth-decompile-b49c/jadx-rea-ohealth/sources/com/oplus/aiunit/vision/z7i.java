package com.oplus.aiunit.vision;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class z7i {
    public final id4 a;

    public z7i(id4 id4Var) {
        this.a = id4Var;
    }

    public static a8i a(int i) {
        if (i == 3) {
            return new f8i();
        }
        m2b.f().d("Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.");
        return new ff5();
    }

    public w7i b(JSONObject jSONObject) throws JSONException {
        return a(jSONObject.getInt("settings_version")).a(this.a, jSONObject);
    }
}
