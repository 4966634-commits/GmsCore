package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class uz1 implements ca0, wz1 {

    @Nullable
    public vz1 a;

    @NonNull
    public static String b(@NonNull String str, @NonNull Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // com.oplus.aiunit.vision.wz1
    public void a(@Nullable vz1 vz1Var) {
        this.a = vz1Var;
        m2b.f().b("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // com.oplus.aiunit.vision.ca0
    public void onEvent(@NonNull String str, @NonNull Bundle bundle) {
        vz1 vz1Var = this.a;
        if (vz1Var != null) {
            try {
                vz1Var.a("$A$:" + b(str, bundle));
            } catch (JSONException unused) {
                m2b.f().k("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }
}
