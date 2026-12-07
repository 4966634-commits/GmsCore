package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Objects;

/* loaded from: classes8.dex */
public class rca {
    public static boolean a(Context context, String str, String str2) throws PackageManager.NameNotFoundException {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
            if (Build.VERSION.SDK_INT >= 33) {
                applicationInfo = context.getPackageManager().getApplicationInfo(str, PackageManager.ApplicationInfoFlags.of(128L));
            }
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null) {
                return false;
            }
            return bundle.getBoolean(str2);
        } catch (Exception e) {
            km8.a("InstallUtils", "checkBindOpService: e=" + e);
            return false;
        }
    }

    @SuppressLint({"PrivateApi"})
    public static String b(String str) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Exception e) {
            km8.b("InstallUtils", "Unable to read prop " + str + Consistents.CONTACT_DOS + e);
            return null;
        }
    }

    public static boolean c(Context context, String str) throws PackageManager.NameNotFoundException {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                context.getPackageManager().getApplicationInfo(str, 0);
                return true;
            } catch (PackageManager.NameNotFoundException e) {
                km8.b("InstallUtils", "Do not install Health app. e: " + e.getMessage());
            }
        }
        return false;
    }

    public static boolean d() {
        return Objects.equals(b("ro.oplus.nfc.tap_to_share_v2"), "true");
    }
}
