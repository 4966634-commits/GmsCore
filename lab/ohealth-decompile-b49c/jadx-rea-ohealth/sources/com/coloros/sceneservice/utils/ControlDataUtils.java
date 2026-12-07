package com.coloros.sceneservice.utils;

import android.os.Bundle;

/* loaded from: classes9.dex */
public class ControlDataUtils {
    private static final String CARD_LIFE_TIME = "card_life_time";
    public static final String KEY_NOBIND = "no_bind";
    public static final String KEY_SERVICEID = "serviceId";
    public static final String SILENCE_SHOW = "silence_show";

    public static long getCardLifeTime(Bundle bundle) {
        if (bundle != null) {
            long j = bundle.getLong(CARD_LIFE_TIME, -1L);
            if (j > 0) {
                return j;
            }
        }
        return -1L;
    }

    public static String getServiceId(Bundle bundle) {
        return bundle != null ? bundle.getString("serviceId") : "";
    }

    public static boolean isNoBind(Bundle bundle) {
        return bundle.getBoolean(KEY_NOBIND, false);
    }

    public static boolean isSilenceShow(Bundle bundle) {
        return bundle.getBoolean(SILENCE_SHOW, false);
    }
}
