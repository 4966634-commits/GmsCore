package com.oplus.aiunit.vision;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import androidx.core.app.AlarmManagerCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BuildCompat;
import androidx.media3.common.C;

/* loaded from: classes8.dex */
public class e00 {
    public final String a;
    public final Context b;
    public long c;
    public final int d;
    public final AlarmManager e;
    public volatile boolean f;
    public PendingIntent g;
    public final String h;
    public boolean i;
    public Runnable j;
    public final BroadcastReceiver k;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Runnable runnable = e00.this.j;
            if (runnable != null && e00.this.h.equals(intent.getAction())) {
                runnable.run();
            }
            synchronized (this) {
                try {
                    if (e00.this.f) {
                        e00.this.k();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public e00(Context context, long j) {
        this(context, "TAG", j, 2);
    }

    public void e(long j) {
        m();
        this.c = j;
    }

    public final void f() {
        int i = this.d;
        if (i == 0 || i == 1) {
            yz.a(this.e, i, System.currentTimeMillis() + this.c, g());
        } else if (i == 2 || i == 3) {
            AlarmManagerCompat.setAndAllowWhileIdle(this.e, i, SystemClock.elapsedRealtime() + this.c, g());
        } else {
            f2b.g("AlarmScheduler", "undefined alarm type");
        }
    }

    public final PendingIntent g() {
        if (this.g == null) {
            Intent intent = new Intent(this.h);
            intent.setPackage(jf8.a().getPackageName());
            this.g = PendingIntent.getBroadcast(this.b, 1001, intent, BuildCompat.isAtLeastS() ? 167772160 : C.BUFFER_FLAG_FIRST_SAMPLE);
        }
        return this.g;
    }

    public boolean h() {
        return this.f;
    }

    public final void i() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(this.h);
        orf.b(this.b, this.k, intentFilter, "com.heytap.health.DEFAULT_PERMISSION", null, 4);
        this.i = true;
    }

    public void j(Runnable runnable) {
        this.j = runnable;
    }

    public final void k() {
        try {
            this.e.cancel(g());
            f();
        } catch (Throwable th) {
            f2b.g("AlarmScheduler", "Set alarm occur exception:" + th.getMessage());
        }
    }

    public synchronized void l() {
        if (this.f) {
            return;
        }
        this.f = true;
        i();
        k();
    }

    public synchronized void m() {
        this.f = false;
        try {
            this.e.cancel(g());
        } catch (Throwable th) {
            f2b.g("AlarmScheduler", "Cancel alarm occur exception:" + th.getMessage());
        }
        if (this.i) {
            this.b.unregisterReceiver(this.k);
            this.i = false;
        }
    }

    public e00(Context context, String str, long j) {
        this(context, str, j, 2);
    }

    public e00(Context context, String str, long j, int i) {
        this.a = "AlarmScheduler";
        this.f = false;
        this.i = false;
        this.k = new a();
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = j;
        this.d = i;
        this.e = (AlarmManager) applicationContext.getSystemService(NotificationCompat.CATEGORY_ALARM);
        this.h = str + "-" + SystemClock.elapsedRealtime();
    }
}
