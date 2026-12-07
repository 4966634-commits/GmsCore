package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes2.dex */
public class rz1 {
    public static final String[] a = {null, null, null, null, null, null, null, null, null, null, "9.0", "9.5", "10.0", "10.5", null};

    public static class a {
        public static final String a = rz1.d("ro.rom.version");
    }

    public static int b() {
        Log.v("BrandPBuild", " getOSVERSION " + a.a);
        for (int length = a.length + (-2); length >= 0; length--) {
            StringBuilder sb = new StringBuilder();
            sb.append(" VERSIONS[ ");
            sb.append(length);
            sb.append("]");
            String[] strArr = a;
            sb.append(strArr[length]);
            Log.v("BrandPBuild", sb.toString());
            String str = a.a;
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strArr[length])) {
                if (!str.startsWith(strArr[length])) {
                    if (!str.startsWith(fz6.p + strArr[length])) {
                        if (str.startsWith(fz6.q + strArr[length])) {
                        }
                    }
                }
                return length + 1;
            }
        }
        return 0;
    }

    public static String c() {
        return d("ro.rom.version");
    }

    public static String d(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
        } catch (Exception unused) {
            return "unknown";
        }
    }
}
