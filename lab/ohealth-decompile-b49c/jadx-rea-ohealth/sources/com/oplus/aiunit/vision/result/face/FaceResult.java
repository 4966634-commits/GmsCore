package com.oplus.aiunit.vision.result.face;

import com.oplus.aiunit.vision.qng;
import java.math.BigDecimal;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class FaceResult {
    public Integer a;
    public qng b;
    public FaceLandmark c;
    public FaceFeature d;
    public Float e;
    public String f;
    public String g;
    public String h;
    public String i;
    public Float j;
    public Float k;
    public Float l;
    public Float m;

    public FaceResult() {
    }

    public static FaceResult fromJson(String str) {
        FaceResult faceResult = new FaceResult();
        try {
            JSONObject jSONObject = new JSONObject(str);
            faceResult.a = Integer.valueOf(jSONObject.getInt("faceId"));
            faceResult.b = qng.a(jSONObject.getJSONObject("boundingBox").toString());
            faceResult.c = FaceLandmark.fromJson(jSONObject.getJSONObject("landmark").toString());
            faceResult.d = FaceFeature.fromJson(jSONObject.getJSONObject("faceFeature").toString());
            faceResult.e = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("faceScore")).floatValue());
            faceResult.f = jSONObject.getString("expression");
            faceResult.g = jSONObject.getString("age");
            faceResult.h = jSONObject.getString("gender");
            faceResult.i = jSONObject.getString("race");
            faceResult.j = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("roll")).floatValue());
            faceResult.k = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("yaw")).floatValue());
            faceResult.l = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("pitch")).floatValue());
            faceResult.m = Float.valueOf(BigDecimal.valueOf(jSONObject.getDouble("faceGraphicalScore")).floatValue());
            return faceResult;
        } catch (Exception unused) {
            return null;
        }
    }

    public String getAge() {
        return this.g;
    }

    public qng getBoundingBox() {
        return this.b;
    }

    public String getExpression() {
        return this.f;
    }

    public FaceFeature getFaceFeature() {
        return this.d;
    }

    public Float getFaceGraphicalScore() {
        return this.m;
    }

    public Integer getFaceId() {
        return this.a;
    }

    public Float getFaceScore() {
        return this.e;
    }

    public String getGender() {
        return this.h;
    }

    public FaceLandmark getLandmark() {
        return this.c;
    }

    public Float getPitch() {
        return this.l;
    }

    public String getRace() {
        return this.i;
    }

    public Float getRoll() {
        return this.j;
    }

    public Float getYaw() {
        return this.k;
    }

    public void setAge(String str) {
        this.g = str;
    }

    public void setBoundingBox(qng qngVar) {
        this.b = qngVar;
    }

    public void setExpression(String str) {
        this.f = str;
    }

    public void setFaceFeature(FaceFeature faceFeature) {
        this.d = faceFeature;
    }

    public void setFaceGraphicalScore(Float f) {
        this.m = f;
    }

    public void setFaceId(Integer num) {
        this.a = num;
    }

    public void setFaceScore(Float f) {
        this.e = f;
    }

    public void setGender(String str) {
        this.h = str;
    }

    public void setLandmark(FaceLandmark faceLandmark) {
        this.c = faceLandmark;
    }

    public void setPitch(Float f) {
        this.l = f;
    }

    public void setRace(String str) {
        this.i = str;
    }

    public void setRoll(Float f) {
        this.j = f;
    }

    public void setYaw(Float f) {
        this.k = f;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("faceId", this.a);
            jSONObject.put("boundingBox", this.b.b());
            jSONObject.put("landmark", this.c.toJson());
            jSONObject.put("faceFeature", this.d.toJson());
            jSONObject.put("faceScore", this.e);
            jSONObject.put("expression", this.f);
            jSONObject.put("age", this.g);
            jSONObject.put("gender", this.h);
            jSONObject.put("race", this.i);
            jSONObject.put("roll", this.j);
            jSONObject.put("yaw", this.k);
            jSONObject.put("pitch", this.l);
            jSONObject.put("faceGraphicalScore", this.m);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public FaceResult(Integer num, qng qngVar, FaceLandmark faceLandmark, FaceFeature faceFeature, Float f, String str, String str2, String str3, String str4, Float f2, Float f3, Float f4, Float f5) {
        this.a = num;
        this.b = qngVar;
        this.c = faceLandmark;
        this.d = faceFeature;
        this.e = f;
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.i = str4;
        this.j = f2;
        this.k = f3;
        this.l = f4;
        this.m = f5;
    }
}
