package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public class h46 {
    public static final h46 c = new h46();
    public static final long d = TimeUnit.HOURS.toMillis(1);
    public final gma a = new anh();
    public final Handler b = new a(Looper.getMainLooper());

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                String str = (String) message.obj;
                long jCurrentTimeMillis = System.currentTimeMillis();
                h46.this.o(str, jCurrentTimeMillis);
                h46.this.n(str, true);
                r6p.d("DeviceRecord", "record connect " + d7b.a(str) + " " + jCurrentTimeMillis);
                h46.this.b.sendMessageDelayed(h46.this.b.obtainMessage(1, str), h46.d);
                return;
            }
            if (i == 2) {
                String str2 = (String) message.obj;
                if (!h46.this.g(str2)) {
                    r6p.d("DeviceRecord", "record disconnect, last is dis ignore");
                    return;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                h46.this.n(str2, false);
                h46.this.p(str2, jCurrentTimeMillis2);
                r6p.d("DeviceRecord", "record disconnect " + d7b.a(str2) + " " + jCurrentTimeMillis2);
                h46.this.b.removeMessages(1, str2);
            }
        }
    }

    public static h46 h() {
        return c;
    }

    public final boolean g(String str) {
        return this.a.getBoolean("S_" + str, false);
    }

    public final long i(String str) {
        return this.a.getLong("C_" + str, 0L);
    }

    public long j(String str) {
        long jCurrentTimeMillis;
        long jI;
        boolean zG = g(str);
        if (zG) {
            jCurrentTimeMillis = System.currentTimeMillis();
            jI = i(str);
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
            jI = k(str);
        }
        long j = jCurrentTimeMillis - jI;
        r6p.d("DeviceRecord", "getLastDisConnectedDirection: conn=" + zG + " time=" + j + " " + d7b.a(str));
        return j;
    }

    public final long k(String str) {
        return this.a.getLong("D_" + str, 0L);
    }

    public synchronized void l(String str) {
        this.b.removeMessages(1, str);
        this.b.removeMessages(2, str);
        this.b.obtainMessage(1, str).sendToTarget();
    }

    public synchronized void m(String str) {
        this.b.removeMessages(1, str);
        this.b.removeMessages(2, str);
        this.b.obtainMessage(2, str).sendToTarget();
    }

    public final void n(String str, boolean z) {
        this.a.putBoolean("S_" + str, z);
    }

    public final void o(String str, long j) {
        this.a.putLong("D_" + str, j);
    }

    public final void p(String str, long j) {
        this.a.putLong("C_" + str, j);
    }
}
