package com.oplus.aiunit.vision;

import com.heytap.sporthealth.blib.Consistents;

/* loaded from: classes12.dex */
public class wpl {
    public static String a(String[] strArr) {
        StringBuilder sb = new StringBuilder();
        for (String str : strArr) {
            sb.append(str);
            sb.append(Consistents.CONTACT_DOS);
        }
        sb.delete(sb.length() - 1, sb.length());
        return sb.toString();
    }
}
