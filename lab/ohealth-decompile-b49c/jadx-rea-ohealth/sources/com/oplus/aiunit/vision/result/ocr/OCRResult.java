package com.oplus.aiunit.vision.result.ocr;

import com.oplus.aiunit.vision.o1;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class OCRResult {
    public int angle;
    public OCRItem[] items;

    public OCRResult() {
        this.angle = 0;
        this.items = null;
    }

    public List<OCRItem> getItems() {
        OCRItem[] oCRItemArr = this.items;
        if (oCRItemArr != null) {
            return Arrays.asList(oCRItemArr);
        }
        return null;
    }

    public String toJsonString() throws JSONException {
        if (this.items == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("angle", 0);
            JSONArray jSONArray = new JSONArray();
            for (OCRItem oCRItem : this.items) {
                if (oCRItem != null) {
                    jSONArray.put(oCRItem.toJson());
                }
            }
            jSONObject.put("items", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e) {
            o1.c("OcrResult", "toJsonString - convert to json string failed: " + e.toString());
            return "";
        }
    }

    public String toString(String str) {
        if (this.items == null) {
            o1.n("OcrResult", "items is empty");
        }
        StringBuilder sb = new StringBuilder();
        OCRItem[] oCRItemArr = this.items;
        if (oCRItemArr != null) {
            for (OCRItem oCRItem : oCRItemArr) {
                if (oCRItem != null) {
                    sb.append(oCRItem.toString(str));
                    sb.append("\n");
                }
            }
        }
        return sb.toString();
    }

    public OCRResult(String str) throws JSONException {
        this.angle = 0;
        this.items = null;
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("items");
            this.angle = jSONObject.getInt("angle");
            this.items = new OCRItem[jSONArray.length()];
            for (int i = 0; i < jSONArray.length(); i++) {
                this.items[i] = new OCRItem(jSONArray.getJSONObject(i));
            }
        } catch (JSONException unused) {
            o1.c("OcrResult", "parse json failed.");
            this.angle = -1;
            this.items = null;
        }
    }
}
