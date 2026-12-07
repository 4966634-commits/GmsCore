package com.heytap.health.band.reciver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.orf;
import com.oplus.aiunit.vision.to8;
import com.oplus.aiunit.vision.u11;
import com.oplus.aiunit.vision.ur5;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public class TimeChangedReceiver extends BroadcastReceiver {

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            u11.p().M();
        }
    }

    public static void b(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        orf.a(context, new TimeChangedReceiver(), intentFilter, 2);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (context == null || TextUtils.isEmpty(action)) {
            f2b.g("BAND_TimeChangedReceiver", "onReceive() error. return");
            return;
        }
        f2b.c("BAND_TimeChangedReceiver", "onReceive() action = " + action);
        if ("android.intent.action.TIMEZONE_CHANGED".equals(action)) {
            ip4 ip4Var = lo4.managerApi;
            if (((Boolean) ur5.d(ip4Var.getCurrentConnectId()).a(new Function1() { // from class: com.oplus.aiunit.vision.idn
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(((uv5) obj).G7());
                }
            })).booleanValue() && ip4Var.isCurrentConnected()) {
                f2b.c("BAND_TimeChangedReceiver", "onReceive() action time changed" + action);
                to8.c(new a(), 1000L);
            }
        }
    }
}
