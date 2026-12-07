package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.watch.contactsync.CMDTransportIntentService;
import java.util.List;

/* loaded from: classes2.dex */
public class u34 {
    public static void a(Context context, List<String> list) {
        q44.d("ContactSyncPermUtils", "onPermGranted() called with: perms = [" + list + "]", new Object[0]);
        if (list.contains("android.permission.READ_CONTACTS") && zde.j(9, "android.permission.READ_CONTACTS")) {
            CMDTransportIntentService.b(context);
        }
        if (list.contains("android.permission.READ_CALL_LOG") && zde.j(9, "android.permission.READ_CALL_LOG")) {
            CMDTransportIntentService.a(context);
        }
    }
}
