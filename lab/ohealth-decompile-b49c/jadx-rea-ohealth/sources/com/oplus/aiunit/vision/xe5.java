package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.session.MediaSessionService;
import com.oplus.aiunit.vision.xv9;
import java.io.PrintWriter;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public class xe5 implements xv9, Handler.Callback, Runnable {
    public final int i;
    public final boolean j;
    public final String k;
    public uv9 l;
    public volatile int p;
    public xv9.a q;
    public volatile boolean r;
    public Handler m = new Handler(Looper.getMainLooper(), this);
    public String n = "Retry";
    public volatile int o = 0;
    public boolean s = false;
    public e00 t = new e00(jf8.a(), "OAF_AUTO_RECONNECT", 60000, 0);

    public xe5(String str, int i, boolean z, String str2) {
        this.n += "_" + str;
        this.i = i;
        this.j = z;
        this.k = str2;
        this.t.j(this);
    }

    @Override // com.oplus.aiunit.vision.xv9
    public void a(rp5 rp5Var, int i) {
        xv9.a aVar;
        r6p.a(this.n, "handleOnDisconnected: " + rp5Var);
        if (this.r || this.p >= this.i) {
            xv9.a aVar2 = this.q;
            if (aVar2 != null) {
                aVar2.a(rp5Var, i);
            }
        } else if (!i() && (aVar = this.q) != null) {
            aVar.a(rp5Var, i);
        }
        this.r = false;
    }

    @Override // com.oplus.aiunit.vision.xv9
    public void b(rp5 rp5Var) {
        xv9.a aVar = this.q;
        if (aVar != null) {
            aVar.b(rp5Var);
        }
        this.r = true;
    }

    @Override // com.oplus.aiunit.vision.xv9
    public void c(uv9 uv9Var) {
        synchronized (this) {
            this.l = uv9Var;
        }
    }

    public void d() {
        synchronized (this) {
            try {
                uv9 uv9Var = this.l;
                if (uv9Var != null && uv9Var.c()) {
                    r6p.d(this.n, "handleMessage: retry Group:" + this.o + " retryCount:" + this.p);
                    this.l.retry();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final long e(int i) {
        long j = h46.h().j(this.k);
        TimeUnit timeUnit = TimeUnit.DAYS;
        if (j >= timeUnit.toMillis(360L)) {
            r6p.d(this.n, "getReconnectingTime: direction too long reset retry, " + j);
            j = 0;
        }
        if (j >= timeUnit.toMillis(30L)) {
            long millis = timeUnit.toMillis(10L);
            r6p.a(this.n, "getReconnectingTime: stop delta=" + j);
            return millis;
        }
        if (j >= timeUnit.toMillis(7L)) {
            long millis2 = TimeUnit.HOURS.toMillis(1L);
            r6p.a(this.n, "getReconnectingTime: 1h delta=" + j);
            return millis2;
        }
        if (j >= timeUnit.toMillis(3L)) {
            long millis3 = TimeUnit.MINUTES.toMillis(30L);
            r6p.a(this.n, "getReconnectingTime: 30min delta=" + j);
            return millis3;
        }
        if (i < 6) {
            return TimeUnit.SECONDS.toMillis(8L);
        }
        int i2 = i - 6;
        long millis4 = i2 > 7 ? MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS : 2000 << i2;
        if (this.j) {
            TimeUnit timeUnit2 = TimeUnit.SECONDS;
            if (millis4 < timeUnit2.toMillis(10L)) {
                millis4 = timeUnit2.toMillis(10L);
            }
        }
        r6p.a(this.n, "getReconnectingTime: group=" + i2 + " time=" + millis4);
        return millis4;
    }

    public int f() {
        return this.o;
    }

    public synchronized boolean g() {
        return this.m.hasMessages(100);
    }

    public final void h() {
        synchronized (this) {
            this.o = 0;
            this.p = 0;
            this.m.removeMessages(100);
            this.t.m();
            iro.b();
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 100) {
            return false;
        }
        d();
        return false;
    }

    public final boolean i() {
        synchronized (this) {
            try {
                uv9 uv9Var = this.l;
                if (uv9Var == null || !uv9Var.c() || (!this.l.b() && this.o != 0)) {
                    stop();
                    return false;
                }
                return k();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void j(PrintWriter printWriter, boolean z) {
        this.s = z;
        if (!z) {
            printWriter.println("  open auto connect retried");
            return;
        }
        printWriter.println("  close auto connect retried=" + f());
        stop();
    }

    public final boolean k() {
        if (this.s) {
            r6p.k(this.n, "startReconnecting: shield auto connect");
            return false;
        }
        synchronized (this) {
            try {
                if (this.l == null) {
                    stop();
                    return false;
                }
                this.m.removeMessages(100);
                if (this.p < this.i) {
                    this.p++;
                    l(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                    r6p.a(this.n, "startReconnecting: mRetryCount:" + this.p + ",mRetryGroupCount = " + this.o + " ,delay: reconnectingTime = 2000");
                    return true;
                }
                if (!this.l.b()) {
                    stop();
                    return false;
                }
                this.p = 0;
                long jE = e(this.o);
                if (jE == 0) {
                    this.l.retry();
                    stop();
                    return true;
                }
                l(jE);
                r6p.a(this.n, "startReconnecting: mRetryCount:" + this.p + ",mRetryGroupCount = " + this.o + " delay: reconnectingTime = " + jE);
                this.o = this.o + 1;
                this.p = this.p + 1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(long j) {
        if (j < 20000) {
            iro.a(1000 + j);
        } else {
            int i = Calendar.getInstance().get(11);
            if (i >= 6) {
                r6p.d(this.n, "updateRetryConnectTask: set alarm for retry interval:" + j + " sys time[hour]:" + i);
                this.t.e(j);
                this.t.l();
            }
        }
        this.m.sendEmptyMessageDelayed(100, j);
    }

    @Override // com.oplus.aiunit.vision.xv9
    public void release() {
        stop();
        c(null);
        setOnConnectChangeHoldListener(null);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.m.hasMessages(100)) {
            r6p.a(this.n, "alarm callback, handle msg not callback");
            this.m.removeMessages(100);
            d();
        }
    }

    @Override // com.oplus.aiunit.vision.xv9
    public void setOnConnectChangeHoldListener(xv9.a aVar) {
        this.q = aVar;
    }

    @Override // com.oplus.aiunit.vision.xv9
    public void start() {
        if (this.s) {
            r6p.k(this.n, "start: shield auto connect");
        } else {
            r6p.a(this.n, "start: ");
            i();
        }
    }

    @Override // com.oplus.aiunit.vision.xv9
    public void stop() {
        r6p.a(this.n, "stop: ");
        h();
    }
}
