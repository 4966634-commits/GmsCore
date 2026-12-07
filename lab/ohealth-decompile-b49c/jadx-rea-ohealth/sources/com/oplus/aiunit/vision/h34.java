package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.health.watch.contactsync.ContactSyncPairReceiver;

/* loaded from: classes2.dex */
public class h34 {
    public static void a(Context context) {
        q44.d("ContactSyncApp", "initInMain: ", new Object[0]);
        ContactSyncPairReceiver.b(context);
    }

    public static void b(Context context) {
        q44.d("ContactSyncApp", "initInTransprot: ", new Object[0]);
        lo4.devicePrimary.nodeApi.b(com.heytap.health.watch.contactsync.a.t(context));
    }
}
