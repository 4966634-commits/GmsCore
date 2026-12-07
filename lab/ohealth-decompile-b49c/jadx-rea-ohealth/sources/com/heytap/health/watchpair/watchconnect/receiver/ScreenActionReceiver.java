package com.heytap.health.watchpair.watchconnect.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.watchpair.watchconnect.receiver.ScreenActionReceiver;
import com.oplus.aiunit.vision.er5;
import com.oplus.aiunit.vision.gp4;

/* loaded from: classes2.dex */
public class ScreenActionReceiver extends BroadcastReceiver {
    public static /* synthetic */ void a(Intent intent) {
        if (TextUtils.equals("android.intent.action.SCREEN_ON", intent.getAction())) {
            gp4.d("ScreenActionReceiver", "screen on");
            er5.a.i("screen on");
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, final Intent intent) {
        ThreadUtils.doInBackground(new Runnable() { // from class: com.oplus.aiunit.vision.ssh
            @Override // java.lang.Runnable
            public final void run() {
                ScreenActionReceiver.a(intent);
            }
        });
    }
}
