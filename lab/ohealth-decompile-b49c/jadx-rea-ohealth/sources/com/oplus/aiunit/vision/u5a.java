package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;

/* loaded from: classes9.dex */
public final class u5a {
    public final Context a;
    public Runnable e;
    public boolean f;
    public boolean c = false;
    public final BroadcastReceiver b = new b();
    public Handler d = new Handler();

    public final class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.BATTERY_CHANGED".equals(intent.getAction())) {
                final boolean z = intent.getIntExtra("plugged", -1) <= 0;
                u5a.this.d.post(new Runnable() { // from class: com.oplus.aiunit.vision.v5a
                    @Override // java.lang.Runnable
                    public final void run() {
                        u5a.this.f(z);
                    }
                });
            }
        }
    }

    public u5a(Context context, Runnable runnable) {
        this.a = context;
        this.e = runnable;
    }

    public void c() {
        e();
        if (this.f) {
            this.d.postDelayed(this.e, 300000L);
        }
    }

    public void d() {
        e();
        i();
    }

    public final void e() {
        this.d.removeCallbacksAndMessages(null);
    }

    public final void f(boolean z) {
        this.f = z;
        if (this.c) {
            c();
        }
    }

    public final void g() {
        if (this.c) {
            return;
        }
        this.a.registerReceiver(this.b, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.c = true;
    }

    public void h() {
        g();
        c();
    }

    public final void i() {
        if (this.c) {
            this.a.unregisterReceiver(this.b);
            this.c = false;
        }
    }
}
