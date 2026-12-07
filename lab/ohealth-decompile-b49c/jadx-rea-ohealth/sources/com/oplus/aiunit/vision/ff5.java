package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.w7i;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ff5 implements a8i {
    public static w7i b(id4 id4Var) {
        return new w7i(id4Var.a() + 3600000, new w7i.b(8, 4), new w7i.a(true, false, false), 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // com.oplus.aiunit.vision.a8i
    public w7i a(id4 id4Var, JSONObject jSONObject) {
        return b(id4Var);
    }
}
