package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes10.dex */
public class vh0 {
    public static String a(int i) {
        Context contextA = jf8.a();
        if (contextA == null) {
            cro.g("AppInstallError", "[getTips] appContext = null,and return");
            return "";
        }
        switch (i) {
            case 102:
                return contextA.getString(com.heytap.health.device_app_store.impl.R$string.watch_app_error_download_exp_and_try);
            case 103:
                return contextA.getString(com.heytap.health.device_app_store.impl.R$string.watch_app_error_app_off);
            case 104:
                return contextA.getString(com.heytap.health.device_app_store.impl.R$string.watch_app_error_download_exp);
            case 105:
                return contextA.getString(com.heytap.health.device_app_store.impl.R$string.watch_app_store_device_no_network_tips);
            case 106:
                break;
            default:
                switch (i) {
                }
                return "";
        }
        return contextA.getString(com.heytap.health.device_app_store.impl.R$string.watch_app_error_end_space_is_full);
    }

    public static String b(int i) {
        Context contextA = jf8.a();
        if (contextA == null) {
            cro.g("AppInstallError", "[getTips] appContext = null,and return");
            return "";
        }
        if (i == 1) {
            return "";
        }
        if (i == 2) {
            return contextA.getString(com.heytap.health.device_app_store.impl.R$string.watch_app_error_had_installed);
        }
        if (i != 3) {
            if (i == 4) {
                return contextA.getString(com.heytap.health.device_app_store.impl.R$string.watch_app_error_not_in_list);
            }
            if (i != 5) {
                return i != 7 ? contextA.getString(com.heytap.health.device_app_store.impl.R$string.watch_app_error_install_failed) : contextA.getString(com.heytap.health.device_app_store.impl.R$string.watch_app_error_school_mode);
            }
        }
        return contextA.getString(com.heytap.health.device_app_store.impl.R$string.watch_app_error_installing_wait);
    }
}
