package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.oplus.os.OplusBuild;

/* loaded from: classes8.dex */
public class l5d {
    public static final String a = c(new byte[]{79, 80, 80, 79});
    public static final String b = c(new byte[]{79, 110, 101, 80, 108, 117, 115});
    public static final String c = c(new byte[]{114, 101, 97, 108, 109, 101});
    public static String d = null;
    public static a e = new a();
    public static volatile String f = null;

    public static class a {
        public boolean a;
        public String b;

        public a() {
            this.a = false;
            this.b = "";
        }
    }

    public static String a(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b() {
        return !TextUtils.isEmpty(d) ? d : Build.BRAND;
    }

    public static String c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, "UTF-8");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String d() {
        try {
            e.b = a("");
            e.a = true;
        } catch (Exception e2) {
            e.b = "";
            e.a = false;
            f2b.g("DeviceUtil", e2.getMessage());
        }
        return e.b;
    }

    public static boolean e() {
        return Build.VERSION.SDK_INT >= 33 && xim.F() && OplusBuild.VERSION.SDK_VERSION >= 34;
    }

    public static boolean f() {
        return Build.VERSION.SDK_INT >= 35 && xim.F() && xim.o() >= 37;
    }

    public static boolean g() {
        if (Build.VERSION.SDK_INT < 35) {
            return false;
        }
        return TextUtils.isEmpty(mim.b("ro.build.version.oplusrom", ""));
    }

    public static boolean h() {
        if (Build.VERSION.SDK_INT < 35) {
            return false;
        }
        return TextUtils.isEmpty(mim.b("ro.build.version.oplusrom", "")) && TextUtils.isEmpty(mim.b("ro.build.version.opporom", ""));
    }

    public static boolean i(Context context) {
        if (h()) {
            return false;
        }
        String str = b;
        if (str.equalsIgnoreCase(d) || str.equalsIgnoreCase(b())) {
            return true;
        }
        try {
            return context.getPackageManager().hasSystemFeature("");
        } catch (Throwable th) {
            f2b.g("DeviceUtil", th.getMessage());
            return false;
        }
    }

    public static boolean j() {
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        return TextUtils.isEmpty(mim.b("ro.build.version.oplusrom", "")) && TextUtils.isEmpty(mim.b("ro.build.version.opporom", ""));
    }

    public static boolean k() {
        String str = c;
        if (str.equalsIgnoreCase(d)) {
            return !j();
        }
        return (str.equalsIgnoreCase(e.a ? e.b : d()) || str.equalsIgnoreCase(b())) && !j();
    }
}
