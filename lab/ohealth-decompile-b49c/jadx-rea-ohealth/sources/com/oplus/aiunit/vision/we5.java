package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.session.MediaSessionService;
import com.oplus.aiunit.vision.yv9;

/* loaded from: classes12.dex */
public class we5 implements yv9, Handler.Callback {
    public uv9 i;
    public volatile int m;
    public yv9.a n;
    public volatile boolean o;
    public Handler j = new Handler(Looper.getMainLooper(), this);
    public String k = "Retry";
    public volatile int l = 0;
    public volatile boolean p = false;

    public we5(String str) {
        this.k += "_" + str;
    }

    public final long a(int i) {
        return i > 7 ? MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS : 2000 << i;
    }

    public void b(rp5 rp5Var, int i) {
        yv9.a aVar;
        r6p.a(this.k, "handleOnDisconnected: " + rp5Var);
        if (this.o || this.m >= 3) {
            yv9.a aVar2 = this.n;
            if (aVar2 != null) {
                aVar2.a(rp5Var, i);
            }
        } else if (this.p) {
            r6p.a(this.k, "handleOnDisconnected: has stop");
            return;
        } else if (!e() && (aVar = this.n) != null) {
            aVar.a(rp5Var, i);
        }
        this.o = false;
    }

    public void c() {
        i();
        f(null);
        setOnConnectChangeHoldListener(null);
    }

    public final void d() {
        synchronized (this) {
            this.l = 0;
            this.m = 0;
            this.j.removeMessages(100);
        }
    }

    public final boolean e() {
        synchronized (this) {
            try {
                uv9 uv9Var = this.i;
                if (uv9Var == null) {
                    r6p.b(this.k, "sendRetryMsg: null");
                    return false;
                }
                boolean zC = uv9Var.c();
                boolean zB = uv9Var.b();
                r6p.a(this.k, "sendRetryMsg: needRetry=" + zC + " bonded=" + zB);
                if (zC && (zB || this.l == 0)) {
                    return h();
                }
                i();
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(uv9 uv9Var) {
        synchronized (this) {
            this.i = uv9Var;
        }
    }

    public void g() {
        r6p.d(this.k, "start: retry strategy");
        this.p = false;
        e();
    }

    public final boolean h() {
        synchronized (this) {
            try {
                if (this.i == null) {
                    i();
                    return false;
                }
                this.j.removeMessages(100);
                if (this.m < 3) {
                    this.m++;
                    this.j.sendEmptyMessage(100);
                    r6p.a(this.k, "startReconnecting: mRetryCount:" + this.m + ",mRetryGroupCount = " + this.l + " ,delay: reconnectingTime = 0");
                    return true;
                }
                if (!this.i.b()) {
                    i();
                    return false;
                }
                this.m = 0;
                long jA = a(this.l);
                this.j.sendEmptyMessageDelayed(100, jA);
                r6p.a(this.k, "startReconnecting: mRetryCount:" + this.m + ",mRetryGroupCount = " + this.l + " delay: reconnectingTime = " + jA);
                this.l = this.l + 1;
                this.m = this.m + 1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message == null || message.what != 100 || this.i == null) {
            return false;
        }
        r6p.a(this.k, "handleMessage: retry Group:" + this.l + " retryCount:" + this.m);
        this.i.retry();
        return false;
    }

    public void i() {
        r6p.d(this.k, "stop: retry strategy");
        this.p = true;
        d();
    }

    @Override // com.oplus.aiunit.vision.yv9
    public void setOnConnectChangeHoldListener(yv9.a aVar) {
        this.n = aVar;
    }
}
