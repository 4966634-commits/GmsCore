package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.util.Log;
import com.google.common.base.Optional;

/* loaded from: classes3.dex */
public final class pqr {
    public static volatile Optional<Boolean> a = Optional.absent();
    public static final Object b = new Object();

    public static boolean a(Context context) {
        return (context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0;
    }

    public static boolean b(Context context, Uri uri) {
        ProviderInfo providerInfoResolveContentProvider;
        String authority = uri.getAuthority();
        boolean z = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", authority + " is an unsupported authority. Only com.google.android.gms.phenotype authority is supported.");
            return false;
        }
        if (a.isPresent()) {
            return a.get().booleanValue();
        }
        synchronized (b) {
            try {
                if (a.isPresent()) {
                    return a.get().booleanValue();
                }
                if ("com.google.android.gms".equals(context.getPackageName()) || ((providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", 268435456)) != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName))) {
                    if (a(context)) {
                        z = true;
                    }
                }
                a = Optional.of(Boolean.valueOf(z));
                return a.get().booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
