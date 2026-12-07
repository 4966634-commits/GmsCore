package com.oplus.aiunit.vision;

import androidx.media3.session.MediaSessionService;

/* loaded from: classes6.dex */
public class gbq {
    public String a;
    public long b;

    public gbq(String str, long j) {
        this.a = str;
        this.b = j;
    }

    public boolean a(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.b;
        if (jCurrentTimeMillis >= j - MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS) {
            hbq.a("invalid");
            return false;
        }
        if (Math.abs(j - jCurrentTimeMillis) <= abq.k(str) + MediaSessionService.DEFAULT_FOREGROUND_SERVICE_TIMEOUT_MS) {
            return true;
        }
        hbq.a("invalid");
        return false;
    }
}
