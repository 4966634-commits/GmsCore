package com.oplus.aiunit.vision.result.gesture;

import com.oplus.aiunit.vision.qng;
import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class GestureResult {
    public Integer a;
    public GestureType b;
    public qng c;
    public GestureLandmark d;
    public Float e;

    public GestureResult() {
    }

    public static GestureResult fromJson(String str) {
        GestureResult gestureResult = new GestureResult();
        try {
            JSONObject jSONObject = new JSONObject(str);
            gestureResult.a = Integer.valueOf(jSONObject.getInt("handId"));
            gestureResult.b = GestureType.find(jSONObject.getInt("label"));
            gestureResult.c = qng.a(jSONObject.getJSONObject("boundingBox").toString());
            gestureResult.d = GestureLandmark.fromJson(jSONObject.getJSONObject("landmark").toString());
            gestureResult.e = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("handScore")).floatValue());
            return gestureResult;
        } catch (Exception unused) {
            return null;
        }
    }

    public qng getBoundingBox() {
        return this.c;
    }

    public Integer getHandId() {
        return this.a;
    }

    public Float getHandScore() {
        return this.e;
    }

    public GestureType getLabel() {
        return this.b;
    }

    public GestureLandmark getLandmark() {
        return this.d;
    }

    public void setBoundingBox(qng qngVar) {
        this.c = qngVar;
    }

    public void setHandId(Integer num) {
        this.a = num;
    }

    public void setHandScore(Float f) {
        this.e = f;
    }

    public void setLabel(GestureType gestureType) {
        this.b = gestureType;
    }

    public void setLandmark(GestureLandmark gestureLandmark) {
        this.d = gestureLandmark;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("handId", this.a);
            jSONObject.put("label", this.b.value());
            jSONObject.put("boundingBox", this.c.b());
            jSONObject.put("landmark", this.d.toJson());
            jSONObject.put("handScore", this.e);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public GestureResult(Integer num, GestureType gestureType, qng qngVar, GestureLandmark gestureLandmark, Float f) {
        this.a = num;
        this.b = gestureType;
        this.c = qngVar;
        this.d = gestureLandmark;
        this.e = f;
    }
}
