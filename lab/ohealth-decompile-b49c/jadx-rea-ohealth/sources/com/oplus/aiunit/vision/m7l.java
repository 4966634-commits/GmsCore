package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Looper;
import android.util.Log;
import com.oplus.aiunit.vision.dbq;
import com.oplus.aiunit.vision.ebq;
import com.oplus.aiunit.vision.ibq;

/* loaded from: classes12.dex */
public class m7l {
    public static boolean a = false;
    public static boolean b = false;
    public static boolean c = false;

    public static void a(Context context) {
        if (c) {
            bbq.a(context.getPackageName() + " 2007");
            if (b()) {
                dbq.b.a.b(c(context));
                return;
            }
            return;
        }
        hbq.a(context.getPackageName() + " 2007");
        if (fbq.b()) {
            ebq.b.a.b(fbq.a(context));
        }
    }

    public static boolean b() {
        if (!a) {
            Log.e("StdIDHelper", "1001");
            return false;
        }
        if (!b) {
            Log.e("StdIDHelper", "1002");
            return false;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return true;
        }
        Log.e("StdIDHelper", "1003");
        return false;
    }

    public static Context c(Context context) {
        return (context == null || context.getApplicationContext() == null) ? context : context.getApplicationContext();
    }

    public static String d(Context context) {
        if (c) {
            bbq.a("2004");
            return !b() ? "" : x50.c.a().b(c(context), "DUID");
        }
        hbq.a("2004");
        return !fbq.b() ? "" : cbq.a().b(fbq.a(context), "DUID");
    }

    public static String e(Context context) {
        if (c) {
            bbq.a("2003");
            return null;
        }
        hbq.a("2003");
        return !fbq.b() ? "" : cbq.a().b(fbq.a(context), "OUID");
    }

    public static boolean f(Context context) {
        if (c) {
            bbq.a("2002");
            return false;
        }
        hbq.a("2002");
        if (fbq.b()) {
            return "TRUE".equalsIgnoreCase(cbq.a().b(fbq.a(context), "OUID_STATUS"));
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void g(Context context) throws PackageManager.NameNotFoundException {
        boolean z;
        boolean z2;
        PackageInfo packageInfo;
        PackageInfo packageInfo2;
        dbq dbqVar = dbq.b.a;
        Context contextC = c(context);
        dbqVar.getClass();
        bbq.a("2008");
        boolean z3 = false;
        try {
            packageInfo2 = contextC.getPackageManager().getPackageInfo("com.oplus.stdid", 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (packageInfo2 == null || packageInfo2.versionCode < 1) {
            z = false;
        } else if (abq.f(contextC, "com.oplus.stdid")) {
            z = true;
        }
        b = z;
        a = true;
        if (z) {
            c = true;
            return;
        }
        c = false;
        ebq ebqVar = ebq.b.a;
        Context contextA = fbq.a(context);
        ebqVar.getClass();
        String strD = abq.d("Y29tLmhleXRhcC5vcGVuaWQ=");
        hbq.a("2008:" + strD);
        try {
            packageInfo = contextA.getPackageManager().getPackageInfo(strD, 0);
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        if (packageInfo == null || packageInfo.versionCode < 1) {
            z2 = false;
        } else if (abq.f(contextA, strD)) {
            z2 = true;
        }
        fbq.b = z2;
        fbq.a = true;
        if (z2) {
            cbq.a().b = true;
            return;
        }
        cbq.a().b = false;
        ibq ibqVar = ibq.b.a;
        Context contextA2 = fbq.a(context);
        ibqVar.getClass();
        String strD2 = abq.d("Y29tLmNvbG9yb3MubWNz");
        hbq.a("2008:" + strD2);
        try {
            if (contextA2.getPackageManager().getPackageInfo(strD2, 0) != null) {
                z3 = true;
            }
        } catch (PackageManager.NameNotFoundException unused3) {
        }
        fbq.b = z3;
    }

    public static boolean h() {
        if (c) {
            if (!a) {
                Log.e("StdIDHelper", "1001");
            }
            return b;
        }
        if (!fbq.a) {
            Log.e("IDHelper", "1001");
        }
        return fbq.b;
    }
}
