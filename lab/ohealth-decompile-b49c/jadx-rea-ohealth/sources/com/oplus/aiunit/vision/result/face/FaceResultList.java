package com.oplus.aiunit.vision.result.face;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class FaceResultList {
    public List<FaceResult> a;

    public FaceResultList() {
        this.a = new ArrayList();
    }

    public static FaceResultList fromJson(String str) {
        FaceResultList faceResultList = new FaceResultList();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("faceResultList");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    faceResultList.a.add(FaceResult.fromJson(jSONArrayOptJSONArray.getString(i)));
                }
            }
            return faceResultList;
        } catch (Exception unused) {
            return null;
        }
    }

    public List<FaceResult> getFaceResultList() {
        return this.a;
    }

    public void setFaceResultList(List<FaceResult> list) {
        this.a = list;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.a.size(); i++) {
                jSONArray.put(this.a.get(i).toJson());
            }
            jSONObject.put("faceResultList", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public FaceResultList(List<FaceResult> list) {
        new ArrayList();
        this.a = list;
    }
}
