package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.sporthealth.blib.Consistents;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class vxe implements sr9 {
    @Override // com.oplus.aiunit.vision.sr9
    public void a(ls9 ls9Var, com.heytap.webview.extension.jsapi.a aVar, js9 js9Var, String str) {
        String strE = aVar.e("log", "");
        if (TextUtils.isEmpty(strE)) {
            js9Var.a(3, "param log is empty");
        } else {
            b(strE, str);
            js9Var.b(new JSONObject());
        }
    }

    public final void b(String str, String str2) {
        lm.f("PrintLogImpl", str2 + Consistents.SPLIT_DOS + str);
    }
}
