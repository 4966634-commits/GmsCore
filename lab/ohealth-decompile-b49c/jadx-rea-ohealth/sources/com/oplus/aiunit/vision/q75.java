package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* loaded from: classes7.dex */
public class q75 {
    public BroadcastReceiver a;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("heytap.intent.action.LOG_COLLECT".equals(intent.getAction())) {
                n75.e(intent.getIntExtra("collect", 0) != 0);
            }
        }
    }

    public static class b {
        public static final q75 a = new q75(null);
    }

    public /* synthetic */ q75(a aVar) {
        this();
    }

    public static q75 a() {
        return b.a;
    }

    public void b(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("heytap.intent.action.LOG_COLLECT");
        context.registerReceiver(this.a, intentFilter);
    }

    public q75() {
        this.a = new a();
    }
}
