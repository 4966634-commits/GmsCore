package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;

/* loaded from: classes3.dex */
public final class myn {
    public static boolean a(@NonNull Context context, int i) throws PackageManager.NameNotFoundException {
        if (!b(context, i, "com.google.android.gms")) {
            return false;
        }
        try {
            return com.google.android.gms.common.d.a(context).b(context.getPackageManager().getPackageInfo("com.google.android.gms", 64));
        } catch (PackageManager.NameNotFoundException unused) {
            if (!Log.isLoggable("UidVerifier", 3)) {
                return false;
            }
            Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
            return false;
        }
    }

    public static boolean b(@NonNull Context context, int i, @NonNull String str) {
        return gwp.a(context).g(i, str);
    }
}
