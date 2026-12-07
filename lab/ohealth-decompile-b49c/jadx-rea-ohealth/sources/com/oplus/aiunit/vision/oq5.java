package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.File;

/* loaded from: classes10.dex */
public class oq5 {
    public static File a() {
        return new File(jf8.b().getExternalCacheDir(), "glyphix_log");
    }

    public static void b(Context context, String str, String str2) {
        u1.c().a("/device_app_store/WatchAppCenterActivity").withString("OPERATE_MAC_ADDRESS", str).withString("OPERATE_BLE_MAC_ADDRESS", str2).navigation(context);
    }
}
