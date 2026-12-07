package com.heytap.mspsdk.util;

import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.heytap.mspsdk.constants.Constants;
import com.heytap.mspsdk.log.MspLog;
import java.io.IOException;

/* loaded from: classes9.dex */
public class d {
    public static String a() throws ClassNotFoundException {
        String strB = b(String.valueOf(Base64.decode(Constants.ROM_OS_VERSION, 0)), "");
        return TextUtils.isEmpty(strB) ? b("ro.build.version.oplusrom", "") : strB;
    }

    public static String b(String str, String str2) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            MspLog.e("DeviceUtils", "getProperty: " + e.getMessage());
            return str2;
        }
    }

    public static String c() {
        int i = 0;
        while (true) {
            String[] strArr = com.heytap.mspsdk.constants.a.a;
            if (i >= strArr.length) {
                return h.b("ro.boot.regionmark", "");
            }
            String strB = g.b(strArr[i]);
            if (!TextUtils.isEmpty(strB)) {
                String strB2 = h.b(strB, "");
                if (!TextUtils.isEmpty(strB2)) {
                    MspLog.d("DeviceUtils", String.format("==== getRegion:%s from %s", strB, strB2));
                    return strB2;
                }
            }
            i++;
        }
    }

    public static boolean d() {
        return TextUtils.isEmpty(a());
    }

    public static boolean e() {
        String strC = c();
        return ("CN".equalsIgnoreCase(strC) || "OC".equalsIgnoreCase(strC)) ? false : true;
    }

    public static boolean f() {
        try {
            String strC = com.heytap.mspsdk.util.md5.a.c(Build.BRAND.toUpperCase());
            if (TextUtils.equals("67843bc0e7e7b09cc369beabf05e9d30", strC) || TextUtils.equals("60c89617499cd5202c71062b5f22087d", strC)) {
                return true;
            }
            return TextUtils.equals("5836b6c1f251363d1ebc8e1c2e1fb9b9", strC);
        } catch (IOException e) {
            MspLog.e("Md5Util", "isOwnBrand: " + e.getMessage());
            return false;
        }
    }
}
