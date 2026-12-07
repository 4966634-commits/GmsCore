package com.oplus.aiunit.vision;

import android.os.PowerManager;

/* loaded from: classes12.dex */
public class iro {
    public static PowerManager.WakeLock a;

    public static void a(long j) {
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) jf8.a().getSystemService("power")).newWakeLock(1, "connect:auto");
        a = wakeLockNewWakeLock;
        if (wakeLockNewWakeLock != null) {
            wakeLockNewWakeLock.setReferenceCounted(false);
            a.acquire(j);
        }
    }

    public static void b() {
        PowerManager.WakeLock wakeLock = a;
        if (wakeLock != null) {
            wakeLock.release();
            a = null;
        }
    }
}
