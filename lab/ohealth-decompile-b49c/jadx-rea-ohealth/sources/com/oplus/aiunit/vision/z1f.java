package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* loaded from: classes10.dex */
public class z1f {
    public static String a(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        if (ml0.j()) {
            f2b.h("ProtoUtils", "Proto String Empty", new Exception("Proto String Empty"));
        }
        return "";
    }
}
