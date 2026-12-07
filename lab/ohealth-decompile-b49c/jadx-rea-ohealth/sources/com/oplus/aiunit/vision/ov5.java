package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.base.ui.dialog.HealthAlertDialogBuilder;

/* loaded from: classes2.dex */
public class ov5 {
    public static boolean a(Context context, String str) {
        if (b(context, str)) {
            return jnc.G(str).v();
        }
        return false;
    }

    public static boolean b(Context context, String str) {
        return ulc.a(str).d0();
    }

    public static boolean c(Context context, String str) {
        boolean zW = jnc.G(str).w();
        if (!zW) {
            f2b.v("DeviceHelper", "checkStorage return false");
            new HealthAlertDialogBuilder(context).setTitle(ulc.a(str).M4()).setMessage(com.heytap.health.watch.music.R$string.watch_music_storage_low_tip).setPositiveButton(com.heytap.health.watch.music.R$string.watch_music_got_it, null).create().show();
        }
        return zW;
    }
}
