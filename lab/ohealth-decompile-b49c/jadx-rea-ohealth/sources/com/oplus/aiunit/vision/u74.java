package com.oplus.aiunit.vision;

/* loaded from: classes2.dex */
public class u74 {
    public static String a(int i, boolean z) {
        String hexString = Integer.toHexString(i);
        if (!z) {
            hexString = hexString.substring(2);
        }
        return ("#" + hexString).toUpperCase();
    }
}
