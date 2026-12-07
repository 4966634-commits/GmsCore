package com.lifesense.plugin.ble.device.ancs;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.lifesense.plugin.ble.b.a.a;
import com.oplus.aiunit.vision.raq;
import com.oplus.aiunit.vision.x5q;
import com.oplus.aiunit.vision.x9q;

/* loaded from: classes7.dex */
public class p extends BroadcastReceiver {
    public static x9q e;
    public static Handler f;
    public String a = "";
    public String b = "";
    public long c = 0;
    public static p d = new p();
    public static boolean g = false;

    public final void e(Context context, Intent intent) {
        Handler handler = f;
        if (handler == null) {
            return;
        }
        handler.post(new raq(this, intent, context));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (e != null && f != null && context != null && intent != null) {
            e(context, intent);
            return;
        }
        x5q.a().d(null, a.Message_Remind, false, "no permission to handle sms message,listener = " + e + "; handler =" + f + "; context =" + context + " ; intent=" + intent, null);
    }
}
