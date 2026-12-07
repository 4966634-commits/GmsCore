package com.oplus.aiunit.vision;

import java.util.Date;

/* loaded from: classes7.dex */
public final class k5q implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        if (com.lifesense.plugin.ble.a.a.f == 0 || com.lifesense.plugin.ble.a.a.b == null) {
            return;
        }
        String str = "delay callback:" + com.lifesense.plugin.ble.a.a.e + " >>time=" + z5q.a.format(new Date(System.currentTimeMillis()));
        m5q.c(this, str, 3);
        x5q.a().d(null, com.lifesense.plugin.ble.b.a.a.Broadcast_Message, true, str, null);
        long unused = com.lifesense.plugin.ble.a.a.f = 0L;
        com.lifesense.plugin.ble.a.a.b.onCallStateChanged(1, com.lifesense.plugin.ble.a.a.e);
    }
}
