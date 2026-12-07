package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import java.util.Base64;

/* loaded from: classes8.dex */
public class m31 {
    @SuppressLint({"NewApi"})
    public static byte[] a(String str) {
        return Base64.getDecoder().decode(str);
    }
}
