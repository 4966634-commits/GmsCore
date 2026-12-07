package com.oplus.aiunit.vision;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class a5h {
    public static final yx4 a = new ria().j(ww0.a).i();

    public static a5h a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject(str);
        return b(jSONObject.getString("rolloutId"), jSONObject.getString("parameterKey"), jSONObject.getString("parameterValue"), jSONObject.getString("variantId"), jSONObject.getLong("templateVersion"));
    }

    public static a5h b(String str, String str2, String str3, String str4, long j) {
        return new px0(str, str2, i(str3), str4, j);
    }

    public static String i(String str) {
        return str.length() > 256 ? str.substring(0, 256) : str;
    }

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract long f();

    public abstract String g();

    public CrashlyticsReport.e.d.AbstractC0244e h() {
        return CrashlyticsReport.e.d.AbstractC0244e.a().d(CrashlyticsReport.e.d.AbstractC0244e.b.a().c(g()).b(e()).a()).b(c()).c(d()).e(f()).a();
    }
}
