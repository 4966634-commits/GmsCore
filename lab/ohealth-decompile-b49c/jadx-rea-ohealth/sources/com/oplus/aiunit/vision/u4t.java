package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes3.dex */
public final class u4t {
    public final zmm a;
    public final AtomicLong b = new AtomicLong(-1);

    @VisibleForTesting
    public u4t(Context context, String str) {
        this.a = ymm.b(context, anm.a().b("mlkit:vision").a());
    }

    public static u4t a(Context context) {
        return new u4t(context, "mlkit:vision");
    }

    public final /* synthetic */ void b(long j, Exception exc) {
        this.b.set(j);
    }

    public final synchronized void c(int i, int i2, long j, long j2) {
        AtomicLong atomicLong = this.b;
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (atomicLong.get() != -1 && jElapsedRealtime - this.b.get() <= TimeUnit.MINUTES.toMillis(30L)) {
            return;
        }
        this.a.b(new TelemetryData(0, Arrays.asList(new MethodInvocation(i, i2, 0, j, j2, null, null, 0, -1)))).d(new tfd() { // from class: com.oplus.aiunit.vision.t4t
            @Override // com.oplus.aiunit.vision.tfd
            public final void onFailure(Exception exc) {
                this.a.b(jElapsedRealtime, exc);
            }
        });
    }
}
