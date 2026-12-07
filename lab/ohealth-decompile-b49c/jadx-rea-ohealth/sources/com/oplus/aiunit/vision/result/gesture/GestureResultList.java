package com.oplus.aiunit.vision.result.gesture;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class GestureResultList {
    public List<GestureResult> a;

    public GestureResultList() {
        this.a = new ArrayList();
    }

    public static GestureResultList fromJson(String str) {
        GestureResultList gestureResultList = new GestureResultList();
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("list");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    gestureResultList.a.add(GestureResult.fromJson(jSONArrayOptJSONArray.getString(i)));
                }
            }
            return gestureResultList;
        } catch (Exception unused) {
            return null;
        }
    }

    public List<GestureResult> getList() {
        return this.a;
    }

    public void setList(List<GestureResult> list) {
        this.a = list;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < this.a.size(); i++) {
                jSONArray.put(this.a.get(i).toJson());
            }
            jSONObject.put("list", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public GestureResultList(List<GestureResult> list) {
        new ArrayList();
        this.a = list;
    }
}
