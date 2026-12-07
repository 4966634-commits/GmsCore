package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.media3.common.C;

/* loaded from: classes2.dex */
public class fvo {
    public static String a = "test";
    public static long b;

    public static String a() {
        if ("test".equals(a)) {
            hnp.b("WatchFaceMacHolder", "[getConnectWatchFaceMacAddress] --> address=" + a);
        } else if (!b()) {
            hnp.a("WatchFaceMacHolder", "[getConnectWatchFaceMacAddress] --> address=" + a);
        }
        return a;
    }

    public static boolean b() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z = jElapsedRealtime - b < C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        b = jElapsedRealtime;
        return z;
    }

    public static void c(String str) {
        if (str == null) {
            hnp.b("WatchFaceMacHolder", "[setConnectWatchFaceMacAddress] --> error, address=null");
            return;
        }
        a = str.toUpperCase();
        hnp.a("WatchFaceMacHolder", "[setConnectWatchFaceMacAddress] --> address=" + a);
    }
}
