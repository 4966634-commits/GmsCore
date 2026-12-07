package com.oplus.aiunit.vision;

import java.io.File;

/* loaded from: classes2.dex */
public class sop extends m7 {
    @Override // com.oplus.aiunit.vision.m7
    public String a(String str, String str2) {
        xop xopVarA = d1q.a(new File(str2));
        if (xopVarA == null) {
            hnp.g("WfMultipleResParser", "wfXmlConfigBean = null.");
            return null;
        }
        if (xopVarA.a() != null) {
            return xopVarA.a();
        }
        hnp.g("WfMultipleResParser", "not file exsit.");
        return null;
    }
}
