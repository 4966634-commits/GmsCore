package com.oplus.aiunit.vision;

import android.text.TextUtils;

/* loaded from: classes12.dex */
public class y0q {
    public static String a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        for (int i2 = 0; i2 < length; i2++) {
            bytes[i2] = (byte) (bytes[i2] ^ i);
        }
        return new String(bytes);
    }

    public static String b(String str) {
        return a(str, 8);
    }
}
