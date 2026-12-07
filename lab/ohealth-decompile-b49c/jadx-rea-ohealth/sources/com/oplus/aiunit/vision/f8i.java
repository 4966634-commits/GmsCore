package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.w7i;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class f8i implements a8i {
    public static w7i.a b(JSONObject jSONObject) {
        return new w7i.a(jSONObject.optBoolean("collect_reports", true), jSONObject.optBoolean("collect_anrs", false), jSONObject.optBoolean("collect_build_ids", false));
    }

    public static w7i.b c(JSONObject jSONObject) {
        return new w7i.b(jSONObject.optInt("max_custom_exception_events", 8), 4);
    }

    public static long d(id4 id4Var, long j, JSONObject jSONObject) {
        return jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : id4Var.a() + (j * 1000);
    }

    @Override // com.oplus.aiunit.vision.a8i
    public w7i a(id4 id4Var, JSONObject jSONObject) throws JSONException {
        int iOptInt = jSONObject.optInt("settings_version", 0);
        int iOptInt2 = jSONObject.optInt("cache_duration", 3600);
        return new w7i(d(id4Var, iOptInt2, jSONObject), jSONObject.has("session") ? c(jSONObject.getJSONObject("session")) : c(new JSONObject()), b(jSONObject.getJSONObject("features")), iOptInt, iOptInt2, jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d), jSONObject.optDouble("on_demand_backoff_base", 1.2d), jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60));
    }
}
