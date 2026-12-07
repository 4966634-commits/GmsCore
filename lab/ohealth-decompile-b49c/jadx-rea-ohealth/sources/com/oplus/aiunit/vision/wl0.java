package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes9.dex */
public final class wl0 {
    public static final ConcurrentMap<String, nka> a = new ConcurrentHashMap();

    @Nullable
    public static PackageInfo a(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("AppVersionSignature", "Cannot resolve info for" + context.getPackageName(), e);
            return null;
        }
    }

    @NonNull
    public static String b(@Nullable PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    @NonNull
    public static nka c(@NonNull Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, nka> concurrentMap = a;
        nka nkaVar = concurrentMap.get(packageName);
        if (nkaVar != null) {
            return nkaVar;
        }
        nka nkaVarD = d(context);
        nka nkaVarPutIfAbsent = concurrentMap.putIfAbsent(packageName, nkaVarD);
        return nkaVarPutIfAbsent == null ? nkaVarD : nkaVarPutIfAbsent;
    }

    @NonNull
    public static nka d(@NonNull Context context) {
        return new gcd(b(a(context)));
    }
}
