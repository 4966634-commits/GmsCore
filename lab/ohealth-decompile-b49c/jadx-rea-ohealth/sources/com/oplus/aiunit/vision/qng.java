package com.oplus.aiunit.vision;

import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class qng {
    public Float a;
    public Float b;
    public Float c;
    public Float d;

    public static qng a(String str) {
        qng qngVar = new qng();
        try {
            JSONObject jSONObject = new JSONObject(str);
            qngVar.a = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("ymin")).floatValue());
            qngVar.b = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("xmin")).floatValue());
            qngVar.c = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("ymax")).floatValue());
            qngVar.d = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("xmax")).floatValue());
            return qngVar;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ymin", this.a);
            jSONObject.put("xmin", this.b);
            jSONObject.put("ymax", this.c);
            jSONObject.put("xmax", this.d);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }
}
