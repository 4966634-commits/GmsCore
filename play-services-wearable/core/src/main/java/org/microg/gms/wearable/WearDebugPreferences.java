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
    private static final String KEY_SKIP_HANDSHAKE_PEEK = "skip_handshake_peek";
    private static final String KEY_INBOUND_LISTEN_MODE = "inbound_listen_mode";
    /** Fix #14: bypass #13 outbound defer during phone-switch OOBE (debug / field). */
    private static final String KEY_PHONE_SWITCH_OOBE_FORCE_OUTBOUND = "phone_switch_oobe_force_outbound";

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

    /** Skip the ≤100 ms inbound peek; first outbound write immediately after RFCOMM up. */
    public static boolean isSkipHandshakePeek(Context context) {
        return prefs(context).getBoolean(KEY_SKIP_HANDSHAKE_PEEK, false);
    }

    public static void setSkipHandshakePeek(Context context, boolean skip) {
        prefs(context).edit().putBoolean(KEY_SKIP_HANDSHAKE_PEEK, skip).apply();
    }

    /**
     * Retry connect starts RFCOMM server listen (watch-initiated) instead of outbound client.
     */
    public static boolean isInboundListenMode(Context context) {
        return prefs(context).getBoolean(KEY_INBOUND_LISTEN_MODE, false);
    }

    public static void setInboundListenMode(Context context, boolean enabled) {
        prefs(context).edit().putBoolean(KEY_INBOUND_LISTEN_MODE, enabled).apply();
    }

    public static boolean isPhoneSwitchOobeForceOutbound(Context context) {
        return prefs(context).getBoolean(KEY_PHONE_SWITCH_OOBE_FORCE_OUTBOUND, false);
    }

    public static void setPhoneSwitchOobeForceOutbound(Context context, boolean enabled) {
        prefs(context).edit().putBoolean(KEY_PHONE_SWITCH_OOBE_FORCE_OUTBOUND, enabled).apply();
    }
}