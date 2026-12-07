package com.heytap.health.watchpair.watchconnect.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watchpair.watchconnect.receiver.SimStateChangeReceiver;
import com.oplus.aiunit.vision.er5;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes2.dex */
public class SimStateChangeReceiver extends BroadcastReceiver {
    public static /* synthetic */ void a(Intent intent) {
        f2b.c("SimStateChangeReceiver", "onReceive:" + intent.getAction());
        if (TextUtils.equals("android.intent.action.SIM_STATE_CHANGED", intent.getAction())) {
            f2b.c("SimStateChangeReceiver", "sim_state_change");
            er5.a.i("sim_state_change");
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.ogi
            @Override // java.lang.Runnable
            public final void run() {
                SimStateChangeReceiver.a(intent);
            }
        });
    }
}
