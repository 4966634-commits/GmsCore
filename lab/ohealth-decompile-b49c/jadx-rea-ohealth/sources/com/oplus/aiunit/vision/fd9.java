package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* loaded from: classes8.dex */
public class fd9 {
    public static final String a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                f2b.g("HideStrUtils", "getHideStr str == null!!!");
                return "";
            }
            int length = str.length();
            int i = (int) (length / 3.0f);
            return str.substring(0, i) + "*********" + str.substring(i * 2, length);
        } catch (Exception e) {
            f2b.o("HideStrUtils", "getHideStr exception:" + e.getMessage());
            return "";
        }
    }
}
