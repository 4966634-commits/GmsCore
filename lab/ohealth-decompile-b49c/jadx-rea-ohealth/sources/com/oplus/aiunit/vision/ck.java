package com.oplus.aiunit.vision;

import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import java.util.Date;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes4.dex */
public class ck extends m9 {
    public static volatile long b = Long.MAX_VALUE;
    public static volatile long c = 0;
    public static volatile long d = 0;
    public static volatile boolean e = false;
    public final String a = "Date";

    public static long b() {
        return d;
    }

    public static long c() {
        return b;
    }

    public static synchronized long d() {
        if (e) {
            return c + SystemClock.elapsedRealtime();
        }
        vb.b("AcIntercept.TimeSync", "CloudTimeSyncInterceptor return localTime");
        return System.currentTimeMillis();
    }

    public static synchronized void e(long j, long j2) {
        boolean z = j2 <= c();
        boolean z2 = j - b() > 120000;
        vb.b("AcIntercept.TimeSync", "CloudTimeSyncInterceptor durationTime:" + j2 + ", isMoreAccurate:" + z + ", currServerTime:" + j + ", lastSavedServerTime: " + d + ", isExpired:" + z2);
        if (z2 || z) {
            c = j - SystemClock.elapsedRealtime();
            g(j);
            h(j2);
            f(true);
            vb.b("AcIntercept.TimeSync", "CloudTimeSyncInterceptor refresh Time");
        }
    }

    public static void f(boolean z) {
        e = z;
    }

    public static void g(long j) {
        d = j;
    }

    public static void h(long j) {
        if (j <= 0) {
            return;
        }
        b = j;
    }

    public final void a(long j, Date date) {
        if (date == null) {
            return;
        }
        e(date.getTime(), j);
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        long jNanoTime = System.nanoTime();
        Response responseProceed = chain.proceed(request);
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        Headers headers = responseProceed.headers();
        if (headers == null) {
            vb.b("AcIntercept.TimeSync", "heads is null, return response!");
            return responseProceed;
        }
        String str = headers.get("Date");
        if (TextUtils.isEmpty(str)) {
            vb.b("AcIntercept.TimeSync", "standardTime is empty, return response!");
            return responseProceed;
        }
        a(jNanoTime2, ra.a(str));
        return responseProceed;
    }
}
