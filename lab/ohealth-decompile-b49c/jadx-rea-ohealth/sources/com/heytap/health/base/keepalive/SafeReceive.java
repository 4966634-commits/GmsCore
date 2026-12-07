package com.heytap.health.base.keepalive;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.eka;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes8.dex */
public class SafeReceive extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("action_continue_safe".equals(intent.getAction())) {
            f2b.o("SafeReceive", "continue keep alive app");
            eka.a().b();
        }
    }
}
