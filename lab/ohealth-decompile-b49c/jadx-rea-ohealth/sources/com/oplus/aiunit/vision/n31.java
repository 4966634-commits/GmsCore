package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import java.util.Base64;

/* loaded from: classes12.dex */
public class n31 {
    @SuppressLint({"NewApi"})
    public static byte[] a(String str) {
        return Base64.getDecoder().decode(str);
    }
}
