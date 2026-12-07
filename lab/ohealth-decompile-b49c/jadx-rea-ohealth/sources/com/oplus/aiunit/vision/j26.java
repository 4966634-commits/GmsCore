package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.apps.common.proguard.SideEffectFree;

/* loaded from: classes3.dex */
public final class j26 {

    @Nullable
    public static Boolean a;

    @Nullable
    public static Boolean b;

    @Nullable
    public static Boolean c;

    @Nullable
    public static Boolean d;

    @Nullable
    public static Boolean e;

    @Nullable
    public static Boolean f;

    @Nullable
    public static Boolean g;

    @SideEffectFree
    public static boolean a(@NonNull Context context) {
        return l(context.getPackageManager());
    }

    public static boolean b(@NonNull Context context) {
        return j(context);
    }

    public static boolean c(@NonNull Resources resources) {
        if (resources == null) {
            return false;
        }
        if (a == null) {
            a = Boolean.valueOf((resources.getConfiguration().screenLayout & 15) > 3 || h(resources));
        }
        return a.booleanValue();
    }

    @SideEffectFree
    public static boolean d(@NonNull Context context) {
        return m(context.getPackageManager());
    }

    public static boolean e() {
        int i = com.google.android.gms.common.c.GOOGLE_PLAY_SERVICES_VERSION_CODE;
        return "user".equals(Build.TYPE);
    }

    @SideEffectFree
    public static boolean f(@NonNull Context context) {
        return i(context.getPackageManager());
    }

    @TargetApi(26)
    public static boolean g(@NonNull Context context) {
        if (f(context) && !zoe.d()) {
            return true;
        }
        if (j(context)) {
            return !zoe.e() || zoe.h();
        }
        return false;
    }

    public static boolean h(@NonNull Resources resources) {
        boolean z = false;
        if (resources == null) {
            return false;
        }
        if (b == null) {
            Configuration configuration = resources.getConfiguration();
            if ((configuration.screenLayout & 15) <= 3 && configuration.smallestScreenWidthDp >= 600) {
                z = true;
            }
            b = Boolean.valueOf(z);
        }
        return b.booleanValue();
    }

    @SideEffectFree
    public static boolean i(@NonNull PackageManager packageManager) {
        if (c == null) {
            c = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return c.booleanValue();
    }

    public static boolean j(@NonNull Context context) {
        if (d == null) {
            d = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return d.booleanValue();
    }

    public static boolean k(@NonNull Context context) {
        if (e == null) {
            e = Boolean.valueOf(zoe.e() ? context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") : context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return e.booleanValue();
    }

    @SideEffectFree
    public static boolean l(@NonNull PackageManager packageManager) {
        if (f == null) {
            boolean z = false;
            if (zoe.e() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z = true;
            }
            f = Boolean.valueOf(z);
        }
        return f.booleanValue();
    }

    @SideEffectFree
    public static boolean m(@NonNull PackageManager packageManager) {
        if (g == null) {
            boolean z = true;
            if (!packageManager.hasSystemFeature("com.google.android.tv") && !packageManager.hasSystemFeature("android.hardware.type.television") && !packageManager.hasSystemFeature("android.software.leanback") && !packageManager.hasSystemFeature("com.google.android.feature.AMATI_EXPERIENCE")) {
                z = false;
            }
            g = Boolean.valueOf(z);
        }
        return g.booleanValue();
    }
}
