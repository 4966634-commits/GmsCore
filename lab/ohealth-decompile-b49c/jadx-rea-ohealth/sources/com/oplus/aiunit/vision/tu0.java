package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class tu0 {
    @NonNull
    public static mu0 a(Context context, String str) {
        String strB = f70.e.b(context, str);
        if (!f(str) || !e(strB)) {
            return new mu0("", 1004, new byte[0], null);
        }
        try {
            Iterator<String> it = wim.c(strB, ";").iterator();
            while (it.hasNext()) {
                byte[][] bArrB = b(str, it.next(), context);
                if (bArrB[0][0] == 1) {
                    return new mu0(str, 1001, bArrB[1], strB);
                }
            }
            return new mu0(str, 1002, new byte[0], null);
        } catch (Exception e) {
            w1e.c("Check key get exception " + e.getMessage());
            return new mu0(str, 1002, new byte[0], null);
        }
    }

    public static byte[][] b(String str, String str2, Context context) {
        byte[][] bArr = {new byte[]{0}};
        try {
            if (g(str, str2, context)) {
                return new byte[][]{new byte[]{1}, d(str2), c(str2)};
            }
            w1e.d("Signature verify failed.");
            return bArr;
        } catch (Exception e) {
            w1e.c("Check key get exception " + e.getMessage());
            return bArr;
        }
    }

    public static byte[] c(String str) {
        byte[] bArrA = n31.a(str);
        return u8e.b(bArrA, wim.b(u8e.d(bArrA)));
    }

    public static byte[] d(String str) {
        byte[] bArrA = n31.a(str);
        return u8e.c(bArrA, wim.b(u8e.d(bArrA)));
    }

    public static boolean e(String str) {
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        w1e.c("Get target application authCode is empty");
        return false;
    }

    public static boolean f(String str) {
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        w1e.c("Get target packageName is empty");
        return false;
    }

    public static boolean g(String str, String str2, Context context) {
        byte[] bArrA = n31.a(str2);
        byte[] bArrE = u8e.e(bArrA);
        byte[] bArr = {8};
        int iB = wim.b(u8e.d(bArrA));
        return fgi.e(context, str, bArrE, iB, bArr, u8e.b(bArrA, iB), u8e.c(bArrA, iB), u8e.a(bArrA, iB));
    }
}
