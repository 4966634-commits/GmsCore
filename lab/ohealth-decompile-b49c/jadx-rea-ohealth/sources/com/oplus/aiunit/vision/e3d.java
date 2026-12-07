package com.oplus.aiunit.vision;

import android.os.Looper;
import android.os.Process;
import android.util.Log;

/* loaded from: classes9.dex */
public class e3d extends Thread {
    public int i;
    public int j;
    public Looper k;

    public e3d(String str, int i) {
        super(str);
        this.j = -1;
        this.i = i;
    }

    public Looper a() {
        boolean z;
        if (!isAlive()) {
            return null;
        }
        synchronized (this) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            z = false;
            while (true) {
                if (!isAlive() || this.k != null) {
                    break;
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis > 1000) {
                    Log.e("numberThread", "numberPick Wait for looper timeout");
                    break;
                }
                try {
                    wait(10L);
                } catch (InterruptedException unused) {
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return this.k;
    }

    public void b() {
    }

    public boolean c() {
        Looper looperA = a();
        if (looperA == null) {
            return false;
        }
        looperA.quit();
        return true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        this.j = Process.myTid();
        Looper.prepare();
        synchronized (this) {
            this.k = Looper.myLooper();
            notifyAll();
        }
        Process.setThreadPriority(this.i);
        b();
        Looper.loop();
        this.j = -1;
    }
}
