package com.oplus.aiunit.vision;

import android.content.res.Resources;

/* loaded from: classes2.dex */
public class frf {
    public static void a(int i) {
        Resources resources = jf8.a().getResources();
        if (i == -1 || i == -2) {
            iin.e(resources.getString(com.heytap.health.watch0.watchface.R$string.watch_face_disconnect_error_retry));
        } else {
            iin.e(resources.getString(com.heytap.health.watch0.watchface.R$string.watch_face_communication_fail));
        }
    }
}
