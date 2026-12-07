package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import com.heytap.sporthealth.blib.Consistents;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes8.dex */
public class k9q {
    public static String a = "G0";

    public static boolean a(byte b) {
        if (b >= 48 && b <= 57) {
            return true;
        }
        if (b < 97 || b > 122) {
            return b >= 65 && b <= 90;
        }
        return true;
    }

    public static boolean b(String str) {
        if (str == null) {
            return true;
        }
        return "".equals(str.trim());
    }

    @SuppressLint({"DefaultLocale"})
    public static String c(String str) throws NoSuchAlgorithmException {
        if (b(str)) {
            return str;
        }
        byte[] bytes = str.getBytes();
        for (int i = 0; i < bytes.length; i++) {
            if (!a(bytes[i])) {
                bytes[i] = 48;
            }
        }
        String strB = n6b.b(Build.MODEL + new String(bytes));
        if (TextUtils.isEmpty(strB)) {
            strB = "";
        }
        return a + strB + Consistents.CONTACT_DOS + ci2.a(strB.getBytes());
    }
}
