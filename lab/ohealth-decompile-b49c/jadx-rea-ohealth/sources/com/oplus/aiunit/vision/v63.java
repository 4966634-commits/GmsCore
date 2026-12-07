package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* loaded from: classes12.dex */
public class v63 {
    public static xp9 a = new t();
    public static xp9 b = new u();

    public static xp9 a(String str) {
        if (TextUtils.isEmpty(str)) {
            s6p.c("Cipher", "empty cipher name");
            return null;
        }
        xp9 xp9Var = a;
        str.getClass();
        return !str.equals("AES128") ? !str.equals("AES256") ? xp9Var : b : a;
    }
}
