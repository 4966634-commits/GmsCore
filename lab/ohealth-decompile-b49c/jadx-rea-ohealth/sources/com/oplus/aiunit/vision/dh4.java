package com.oplus.aiunit.vision;

import android.content.Context;

/* loaded from: classes10.dex */
public class dh4 {
    public static void a(Context context, String str, String str2, String str3) {
        u1.c().a("/device_settings_impl/CustomizeListActivity").withString("bundle_from", str).withString("currentMac", str2).withString("settingsDeviceMacType", str3).navigation(context);
    }
}
