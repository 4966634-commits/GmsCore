package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* loaded from: classes8.dex */
public class koe {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (Character.isLowerCase(c) || Character.isUpperCase(c)) {
                sb.append(Character.toUpperCase(c));
            } else if (Character.isDigit(c)) {
                sb.append(c);
            } else if (c > 128) {
                sb.append(foe.d(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
