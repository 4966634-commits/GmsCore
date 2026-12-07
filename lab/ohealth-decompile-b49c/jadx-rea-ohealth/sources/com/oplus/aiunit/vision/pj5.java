package com.oplus.aiunit.vision;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

@Deprecated
/* loaded from: classes8.dex */
public class pj5 {
    public static int a(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context != null) {
            f2b.c("DNetworkUtil", "getConnectedType() called with: context = [" + context + "]");
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable() && activeNetworkInfo.isConnected()) {
                return activeNetworkInfo.getType();
            }
        }
        return -1;
    }

    public static int b() {
        int iA = a(jf8.a());
        if (iA == 0) {
            return 2;
        }
        return iA == -1 ? 0 : 1;
    }
}
