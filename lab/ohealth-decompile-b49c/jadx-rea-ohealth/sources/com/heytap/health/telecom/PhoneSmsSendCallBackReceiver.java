package com.heytap.health.telecom;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.f2b;

/* loaded from: classes11.dex */
public class PhoneSmsSendCallBackReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        f2b.o("TelHealth.PhoneSmsSendCallBackReceiver", "onReceive() called with: context = [" + context + "], intent = [" + intent + "]");
    }
}
