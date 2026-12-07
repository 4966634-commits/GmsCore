package com.oplus.aiunit.vision;

import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes10.dex */
public class r2o {
    public final int a;
    public final int b;
    public Timer c;
    public TimerTask d;

    public class a extends TimerTask {
        public final /* synthetic */ Runnable i;

        public a(Runnable runnable) {
            this.i = runnable;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            f2b.c("UpdateDeviceJob", "time update");
            this.i.run();
        }
    }

    public r2o(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public synchronized void a(Runnable runnable) {
        try {
            if (this.d == null) {
                this.d = new a(runnable);
            }
            if (this.c == null) {
                Timer timer = new Timer();
                this.c = timer;
                timer.schedule(this.d, this.a, this.b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        try {
            f2b.c("UpdateDeviceJob", "stop time update");
            TimerTask timerTask = this.d;
            if (timerTask != null) {
                timerTask.cancel();
                this.d = null;
            }
            Timer timer = this.c;
            if (timer != null) {
                timer.cancel();
                this.c = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
