package com.oplus.aiunit.vision.result.ocr;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class OCRTextPreClassifyResult {
    public Integer a;

    public OCRTextPreClassifyResult() {
    }

    public static OCRTextPreClassifyResult fromJson(String str) {
        OCRTextPreClassifyResult oCRTextPreClassifyResult = new OCRTextPreClassifyResult();
        try {
            oCRTextPreClassifyResult.a = Integer.valueOf(new JSONObject(str).getInt("result"));
            return oCRTextPreClassifyResult;
        } catch (Exception unused) {
            return null;
        }
    }

    public Integer getResult() {
        return this.a;
    }

    public void setResult(Integer num) {
        this.a = num;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", this.a);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public OCRTextPreClassifyResult(Integer num) {
        this.a = num;
    }
}
