package com.oplus.aiunit.vision;

import android.text.TextUtils;
import java.io.File;

/* loaded from: classes2.dex */
public class jop extends m7 {
    @Override // com.oplus.aiunit.vision.m7
    public String a(String str, String str2) {
        yop yopVarA = c1q.a(new File(str2));
        if (yopVarA == null) {
            hnp.g("WfMultipleResParser", "xmlWfFileName = null.");
            return null;
        }
        if (yopVarA.a() != null && !TextUtils.isEmpty(yopVarA.a().get(str))) {
            return yopVarA.a().get(str);
        }
        hnp.g("WfMultipleResParser", "not file name list.");
        return null;
    }
}
