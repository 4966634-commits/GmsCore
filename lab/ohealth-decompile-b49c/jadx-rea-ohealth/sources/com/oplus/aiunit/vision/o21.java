package com.oplus.aiunit.vision;

import android.text.TextUtils;
import com.heytap.health.base.base.BaseActivity;

/* loaded from: classes8.dex */
public class o21 implements bp9 {
    public static final String a = "o21";

    @Override // com.oplus.aiunit.vision.bp9
    public void a(BaseActivity baseActivity, String str, yb1<Object> yb1Var) {
        if (!TextUtils.isEmpty(str)) {
            yb1Var.d(null);
        } else {
            yb1Var.onError(new Throwable());
            f2b.g(a, "respose error: mac is null");
        }
    }
}
