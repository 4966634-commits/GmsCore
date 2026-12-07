package com.heytap.health.band.reciver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.heytap.health.band.utils.Bandsp;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.u11;

/* loaded from: classes8.dex */
public class OOBEReceiver extends BroadcastReceiver {
    public static void a(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.op.smartwear.native.weather.RECEIVER");
        intentFilter.addAction("pair_success_action");
        LocalBroadcastManager.getInstance(context).registerReceiver(new OOBEReceiver(), intentFilter);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"pair_success_action".equals(intent.getAction())) {
            return;
        }
        try {
            f2b.o("OOBEReceiver", "[onReceive] --> PAIR_SUCCESS_ACTION, model = " + intent.getStringExtra("device_model"));
            u11.p().M();
        } catch (Exception unused) {
        }
        Bandsp.a();
    }
}
