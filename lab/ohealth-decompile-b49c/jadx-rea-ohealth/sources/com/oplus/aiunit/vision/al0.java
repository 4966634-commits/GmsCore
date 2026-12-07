package com.oplus.aiunit.vision;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes8.dex */
public class al0 {
    public static final String a = "com.oplus.aiunit.vision.al0";

    public static boolean a(String str) {
        f2b.c(a, "hasAppInstalled: " + str);
        try {
            return jf8.a().getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Exception e) {
            f2b.g(a, e.getMessage());
            return false;
        }
    }

    public static void b(String str) {
        f2b.c(a, "launchApp: " + str);
        Context contextA = jf8.a();
        contextA.startActivity(contextA.getPackageManager().getLaunchIntentForPackage(str));
    }

    public static void c() {
        String str = a;
        f2b.g(str, "openGoogleAppStore");
        Context contextA = jf8.a();
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            if (intent.resolveActivity(contextA.getPackageManager()) != null) {
                intent.setPackage("com.android.vending");
                intent.setData(Uri.parse("market://details?id=com.google.android.wearable.app"));
                f2b.g(str, "startActivity1");
                contextA.startActivity(intent);
                return;
            }
            intent.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.google.android.wearable.app"));
            if (intent.resolveActivity(contextA.getPackageManager()) == null) {
                f2b.g(str, "not install brower");
            } else {
                f2b.g(str, "startActivity2");
                contextA.startActivity(intent);
            }
        } catch (ActivityNotFoundException unused) {
            f2b.g(a, "googleMarket Intent not found");
        }
    }

    public static void d(Context context, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=" + str));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public static void e(Context context) {
        d(context, "com.google.android.gms");
    }

    public static void f(Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/category/ANDROID_WEAR"));
        intent.addFlags(268435456);
        context.startActivity(intent);
    }
}
