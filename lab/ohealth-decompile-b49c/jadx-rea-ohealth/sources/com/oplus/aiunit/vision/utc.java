package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.provider.Settings;
import com.customer.feedback.sdk.util.NetworkUtil;

@SuppressLint({"MissingPermission"})
/* loaded from: classes12.dex */
public class utc {
    public static Context a(Context context) {
        return context instanceof Activity ? ((Activity) context).getApplicationContext() : context;
    }

    public static String b(Context context, int i) {
        if (context == null) {
            throw new RuntimeException("context is null");
        }
        Context contextA = a(context);
        if (i == 0) {
            return contextA.getString(com.platform.account.webview.R$string.ac_cord_network_status_tips_air_plane);
        }
        if (1 == i) {
            return contextA.getString(com.platform.account.webview.R$string.network_status_tips_open_connect);
        }
        if (2 != i && 3 != i) {
            return 5 == i ? contextA.getString(com.platform.account.webview.R$string.network_status_tips_server_error) : 4 == i ? contextA.getString(com.platform.account.webview.R$string.ac_cord_network_status_ssl_date_invalid) : contextA.getString(com.platform.account.webview.R$string.dialog_net_error_title);
        }
        return contextA.getString(com.platform.account.webview.R$string.network_status_tips_no_connect);
    }

    public static Boolean c(Context context) {
        Context contextA = a(context);
        try {
            boolean z = true;
            if (ubo.a()) {
                if (Settings.Global.getInt(contextA.getContentResolver(), "airplane_mode_on", 0) == 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            if (Settings.System.getInt(contextA.getContentResolver(), "airplane_mode_on", 0) == 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        } catch (Exception e) {
            lm.c(NetworkUtil.TAG, "isAirplaneMode error = " + e.getMessage());
            return Boolean.FALSE;
        }
    }

    public static boolean d(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) a(context).getSystemService("connectivity");
            if (connectivityManager.getActiveNetworkInfo() != null) {
                return connectivityManager.getActiveNetworkInfo().isAvailable();
            }
            return false;
        } catch (Exception e) {
            lm.c(NetworkUtil.TAG, "isConnectNet " + e);
            return false;
        }
    }
}
