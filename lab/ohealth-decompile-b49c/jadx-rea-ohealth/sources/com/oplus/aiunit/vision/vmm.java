package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.telecom.CMDIntentService;
import java.util.List;

/* loaded from: classes11.dex */
public class vmm {
    public static void a(Context context, List<String> list) {
        f2b.o("TelHealth.TelecomPermUtils", "onPermGranted() called with: perms = [" + list + "]");
        if (list.contains("android.permission.READ_PHONE_STATE") || list.contains("android.permission.READ_CALL_LOG") || list.contains("android.permission.CALL_PHONE") || list.contains("android.permission.ANSWER_PHONE_CALLS")) {
            if (zde.j(9, "android.permission.READ_PHONE_STATE") || zde.j(9, "android.permission.READ_CALL_LOG") || zde.j(9, "android.permission.CALL_PHONE") || zde.j(9, "android.permission.ANSWER_PHONE_CALLS")) {
                CMDIntentService.a(context);
                if (zde.j(9, "android.permission.SEND_SMS")) {
                    CMDIntentService.b(context);
                }
            }
        }
    }

    public static void b(Context context) {
        f2b.o("TelHealth.TelecomPermUtils", "onPermGrantedByPair: ");
        CMDIntentService.a(context);
        CMDIntentService.b(context);
    }
}
