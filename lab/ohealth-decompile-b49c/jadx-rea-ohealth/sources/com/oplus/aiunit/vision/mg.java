package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.accountsdk.base.common.util.AcLogUtil;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class mg implements ho9 {
    public volatile JSONObject a;
    public final Object b = new Object();

    @Override // com.oplus.aiunit.vision.ho9
    public wj a(JSONObject jSONObject, Context context) {
        return new wj(jSONObject, context, rg.e());
    }

    @Override // com.oplus.aiunit.vision.ho9
    public JSONObject c(Context context, String str) {
        JSONObject jSONObjectE = e(context);
        if (jSONObjectE != null && jSONObjectE.has(str)) {
            try {
                return jSONObjectE.getJSONObject(str);
            } catch (Exception e) {
                AcLogUtil.e("AcOpenSDKFreqProvider", "get config error for key: " + str, e);
            }
        }
        return new JSONObject();
    }

    @Override // com.oplus.aiunit.vision.ho9
    public ba d(JSONObject jSONObject, Context context) {
        return new ba(jSONObject, context, rg.e());
    }

    public final JSONObject e(Context context) {
        if (this.a == null) {
            synchronized (this.b) {
                try {
                    if (this.a == null) {
                        String strH = lc.h(context);
                        if (strH == null || strH.isEmpty()) {
                            this.a = new JSONObject();
                        } else {
                            this.a = new JSONObject(strH);
                            AcLogUtil.i("AcOpenSDKFreqProvider", "parse root config success");
                        }
                    }
                } catch (Exception e) {
                    AcLogUtil.e("AcOpenSDKFreqProvider", "parse root config error", e);
                    this.a = new JSONObject();
                } finally {
                }
            }
        }
        return this.a;
    }
}
