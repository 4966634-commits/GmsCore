package com.oplus.aiunit.vision.result.face;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class FaceLandmark {
    public List<Float> a;

    public FaceLandmark() {
        this.a = new ArrayList();
    }

    public static FaceLandmark fromJson(String str) {
        FaceLandmark faceLandmark = new FaceLandmark();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("lmk");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    faceLandmark.a.add(Float.valueOf(BigDecimal.valueOf(jSONArrayOptJSONArray.getDouble(i)).floatValue()));
                }
            }
            return faceLandmark;
        } catch (Exception unused) {
            return null;
        }
    }

    public List<Float> getLmk() {
        return this.a;
    }

    public void setLmk(List<Float> list) {
        this.a = list;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.a.size(); i++) {
                jSONArray.put(this.a.get(i));
            }
            jSONObject.put("lmk", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public FaceLandmark(List<Float> list) {
        new ArrayList();
        this.a = list;
    }
}
