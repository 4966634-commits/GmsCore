package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class xm1 {
    public static final tg8 c = new tg8("StreamingFormatChecker", "");
    public final LinkedList a = new LinkedList();
    public long b = -1;

    public void a(@NonNull r7a r7aVar) {
        if (r7aVar.f() != -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.a.add(Long.valueOf(jElapsedRealtime));
        if (this.a.size() > 5) {
            this.a.removeFirst();
        }
        if (this.a.size() != 5 || jElapsedRealtime - ((Long) ise.l((Long) this.a.peekFirst())).longValue() >= 5000) {
            return;
        }
        long j = this.b;
        if (j == -1 || jElapsedRealtime - j >= TimeUnit.SECONDS.toMillis(5L)) {
            this.b = jElapsedRealtime;
            c.f("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
        }
    }
}
