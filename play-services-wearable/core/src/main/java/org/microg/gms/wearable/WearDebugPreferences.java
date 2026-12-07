/*
 * SPDX-FileCopyrightText: 2026 microG Project Team
 * SPDX-License-Identifier: Apache-2.0
 */

package org.microg.gms.wearable;

import android.content.Context;
import android.content.SharedPreferences;

/** Debug-only Wear hardware toggles (debuggable GMS builds). */
public final class WearDebugPreferences {
    private static final String PREFS = "wear_debug_prefs";
    private static final String KEY_UKEY2_BEFORE_CONNECT = "ukey2_before_connect";

    private WearDebugPreferences() {}

    private static SharedPreferences prefs(Context context) {
        return context.getApplicationContext().getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static boolean isUkey2BeforeConnect(Context context) {
        return prefs(context).getBoolean(KEY_UKEY2_BEFORE_CONNECT, false);
    }

    public static void setUkey2BeforeConnect(Context context, boolean enabled) {
        prefs(context).edit().putBoolean(KEY_UKEY2_BEFORE_CONNECT, enabled).apply();
    }
}