package com.oplus.aiunit.vision;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;

/* loaded from: classes3.dex */
public final class zoe {
    @ChecksSdkIntAtLeast(api = 14)
    @Deprecated
    public static boolean a() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 19)
    @Deprecated
    public static boolean b() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 21)
    @Deprecated
    public static boolean c() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 24)
    public static boolean d() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 26)
    public static boolean e() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 28)
    public static boolean f() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 29)
    public static boolean g() {
        return true;
    }

    @ChecksSdkIntAtLeast(api = 30)
    public static boolean h() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @ChecksSdkIntAtLeast(api = 31)
    public static boolean i() {
        return Build.VERSION.SDK_INT >= 31;
    }

    @ChecksSdkIntAtLeast(api = 34)
    public static boolean j() {
        return Build.VERSION.SDK_INT >= 34;
    }
}
