package com.oplus.aiunit.vision.result.face;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class FaceFeature {
    public List<Integer> a;
    public Float b;
    public Boolean c;

    public FaceFeature() {
        this.a = new ArrayList();
    }

    public static FaceFeature fromJson(String str) {
        FaceFeature faceFeature = new FaceFeature();
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("feat");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    faceFeature.a.add(Integer.valueOf(jSONArrayOptJSONArray.getInt(i)));
                }
            }
            faceFeature.b = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("score")).floatValue());
            faceFeature.c = Boolean.valueOf(jSONObject.getBoolean("valid"));
            return faceFeature;
        } catch (Exception unused) {
            return null;
        }
    }

    public List<Integer> getFeat() {
        return this.a;
    }

    public Float getScore() {
        return this.b;
    }

    public Boolean getValid() {
        return this.c;
    }

    public void setFeat(List<Integer> list) {
        this.a = list;
    }

    public void setScore(Float f) {
        this.b = f;
    }

    public void setValid(Boolean bool) {
        this.c = bool;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.a.size(); i++) {
                jSONArray.put(this.a.get(i));
            }
            jSONObject.put("feat", jSONArray);
            jSONObject.put("score", this.b);
            jSONObject.put("valid", this.c);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public FaceFeature(List<Integer> list, Float f, Boolean bool) {
        new ArrayList();
        this.a = list;
        this.b = f;
        this.c = bool;
    }
}
