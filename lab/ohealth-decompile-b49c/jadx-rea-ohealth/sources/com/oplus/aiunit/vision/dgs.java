package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.camera.video.AudioStats;
import java.io.Closeable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes3.dex */
public class dgs implements Closeable, AutoCloseable {
    public static final Map p = new HashMap();
    public final String i;
    public int j;
    public double k;
    public long l;
    public long m;
    public long n;
    public long o;

    public dgs(String str) {
        this.n = 2147483647L;
        this.o = -2147483648L;
        this.i = str;
    }

    public static dgs S(String str) {
        fks.a();
        if (!fks.b()) {
            return vfs.q;
        }
        Map map = p;
        if (map.get("detectorTaskWithResource#run") == null) {
            map.put("detectorTaskWithResource#run", new dgs("detectorTaskWithResource#run"));
        }
        return (dgs) map.get("detectorTaskWithResource#run");
    }

    public void B(long j) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
        long j2 = this.m;
        if (j2 != 0 && jElapsedRealtimeNanos - j2 >= 1000000) {
            h();
        }
        this.m = jElapsedRealtimeNanos;
        this.j++;
        this.k += j;
        this.n = Math.min(this.n, j);
        this.o = Math.max(this.o, j);
        if (this.j % 50 == 0) {
            String.format(Locale.US, "[%s] cur=%dus, counts=%d, min=%dus, max=%dus, avg=%dus", this.i, Long.valueOf(j), Integer.valueOf(this.j), Long.valueOf(this.n), Long.valueOf(this.o), Integer.valueOf((int) (this.k / this.j)));
            fks.a();
        }
        if (this.j % 500 == 0) {
            h();
        }
    }

    public void C(long j) {
        B((SystemClock.elapsedRealtimeNanos() / 1000) - j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j = this.l;
        if (j == 0) {
            throw new IllegalStateException("Did you forget to call start()?");
        }
        C(j);
    }

    public final void h() {
        this.j = 0;
        this.k = AudioStats.AUDIO_AMPLITUDE_NONE;
        this.l = 0L;
        this.n = 2147483647L;
        this.o = -2147483648L;
    }

    public dgs v() {
        this.l = SystemClock.elapsedRealtimeNanos() / 1000;
        return this;
    }
}
