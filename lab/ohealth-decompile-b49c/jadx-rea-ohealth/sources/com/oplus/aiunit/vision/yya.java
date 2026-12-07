package com.oplus.aiunit.vision;

import android.content.Context;
import android.telecom.TelecomManager;
import androidx.core.content.ContextCompat;
import com.heytap.health.telecom.proto.TelecomProto;

/* loaded from: classes11.dex */
public class yya {
    public static void a(Context context) {
        try {
            if (ContextCompat.checkSelfPermission(context, "android.permission.ANSWER_PHONE_CALLS") != 0) {
                f2b.g("TelHealth.LocalTelecomUtils", "endCall() permission denied");
                return;
            }
            TelecomManager telecomManager = (TelecomManager) context.getSystemService("telecom");
            if (telecomManager != null) {
                telecomManager.endCall();
            } else {
                f2b.g("TelHealth.LocalTelecomUtils", "endCall() telecomManager is null!");
            }
        } catch (Throwable th) {
            f2b.g("TelHealth.LocalTelecomUtils", "endCall() : " + th.getMessage());
        }
    }

    public static boolean b(Context context, TelecomProto.WatchCallChange watchCallChange) {
        f2b.o("TelHealth.LocalTelecomUtils", "onHandleWatchChange() called with: context = [" + context + "]");
        if (watchCallChange.getChangeStatus() != 5) {
            return false;
        }
        a(context);
        return true;
    }
}
