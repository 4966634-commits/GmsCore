package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.telecom.TelecomPairReceiver;

/* loaded from: classes11.dex */
public class umm {
    public static void a(Context context) {
        f2b.o("TelHealth.TelecomApp", "initInMain: ");
        TelecomPairReceiver.a(context);
    }

    public static void b(Context context) {
        f2b.o("TelHealth.TelecomApp", "initInTransprot: ");
        lo4.deviceMultiple.nodeApi.f(nie.d(context));
    }
}
