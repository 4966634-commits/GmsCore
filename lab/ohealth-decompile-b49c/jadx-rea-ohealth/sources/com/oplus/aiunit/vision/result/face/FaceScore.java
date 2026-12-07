package com.oplus.aiunit.vision.result.face;

import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class FaceScore {
    public Float a;

    public FaceScore() {
    }

    public static FaceScore fromJson(String str) {
        FaceScore faceScore = new FaceScore();
        try {
            faceScore.a = Float.valueOf(BigDecimal.valueOf(new JSONObject(str).getDouble("score")).floatValue());
            return faceScore;
        } catch (Exception unused) {
            return null;
        }
    }

    public Float getScore() {
        return this.a;
    }

    public void setScore(Float f) {
        this.a = f;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("score", this.a);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public FaceScore(Float f) {
        this.a = f;
    }
}
