package com.heytap.health.account.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.c0f;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes8.dex */
public class PackageStateReciever extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent.getData() != null) {
            String schemeSpecificPart = intent.getData().getSchemeSpecificPart();
            f2b.c("PackageStateReciever", "install pck is " + schemeSpecificPart);
            if ("com.oppo.usercenter".equals(schemeSpecificPart)) {
                c0f.i(context, "PackageStateReciever");
            }
        }
    }
}
