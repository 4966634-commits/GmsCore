package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.database.SQLException;
import android.os.SystemClock;
import androidx.media3.exoplayer.ExoPlayer;
import com.google.android.datatransport.Priority;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class cxg {
    public final double a;
    public final double b;
    public final long c;
    public final long d;
    public final int e;
    public final BlockingQueue<Runnable> f;
    public final ThreadPoolExecutor g;
    public final bun<CrashlyticsReport> h;
    public final pfd i;
    public int j;
    public long k;

    public final class b implements Runnable {
        public final va4 i;
        public final nlm<va4> j;

        @Override // java.lang.Runnable
        public void run() throws InterruptedException {
            cxg.this.n(this.i, this.j);
            cxg.this.i.c();
            double dG = cxg.this.g();
            m2b.f().b("Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dG / 1000.0d)) + " s for report: " + this.i.d());
            cxg.o(dG);
        }

        public b(va4 va4Var, nlm<va4> nlmVar) {
            this.i = va4Var;
            this.j = nlmVar;
        }
    }

    public cxg(bun<CrashlyticsReport> bunVar, w7i w7iVar, pfd pfdVar) {
        this(w7iVar.f, w7iVar.g, w7iVar.h * 1000, bunVar, pfdVar);
    }

    public static /* synthetic */ void a(cxg cxgVar, nlm nlmVar, boolean z, va4 va4Var, Exception exc) {
        cxgVar.getClass();
        if (exc != null) {
            nlmVar.d(exc);
            return;
        }
        if (z) {
            cxgVar.j();
        }
        nlmVar.e(va4Var);
    }

    public static /* synthetic */ void b(cxg cxgVar, CountDownLatch countDownLatch) {
        cxgVar.getClass();
        try {
            j48.a(cxgVar.h, Priority.HIGHEST);
        } catch (SQLException unused) {
        }
        countDownLatch.countDown();
    }

    public static void o(double d) throws InterruptedException {
        try {
            Thread.sleep((long) d);
        } catch (InterruptedException unused) {
        }
    }

    public final double g() {
        return Math.min(3600000.0d, (60000.0d / this.a) * Math.pow(this.b, h()));
    }

    public final int h() {
        if (this.k == 0) {
            this.k = m();
        }
        int iM = (int) ((m() - this.k) / this.c);
        int iMin = l() ? Math.min(100, this.j + iM) : Math.max(0, this.j - iM);
        if (this.j != iMin) {
            this.j = iMin;
            this.k = m();
        }
        return iMin;
    }

    public nlm<va4> i(va4 va4Var, boolean z) {
        synchronized (this.f) {
            try {
                nlm<va4> nlmVar = new nlm<>();
                if (!z) {
                    n(va4Var, nlmVar);
                    return nlmVar;
                }
                this.i.b();
                if (!k()) {
                    h();
                    m2b.f().b("Dropping report due to queue being full: " + va4Var.d());
                    this.i.a();
                    nlmVar.e(va4Var);
                    return nlmVar;
                }
                m2b.f().b("Enqueueing report: " + va4Var.d());
                m2b.f().b("Queue size: " + this.f.size());
                this.g.execute(new b(va4Var, nlmVar));
                m2b.f().b("Closing task for report: " + va4Var.d());
                nlmVar.e(va4Var);
                return nlmVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"DiscouragedApi", "ThreadPoolCreation"})
    public void j() {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        new Thread(new Runnable() { // from class: com.oplus.aiunit.vision.bxg
            @Override // java.lang.Runnable
            public final void run() {
                cxg.b(this.i, countDownLatch);
            }
        }).start();
        y9o.g(countDownLatch, 2L, TimeUnit.SECONDS);
    }

    public final boolean k() {
        return this.f.size() < this.e;
    }

    public final boolean l() {
        return this.f.size() == this.e;
    }

    public final long m() {
        return System.currentTimeMillis();
    }

    public final void n(final va4 va4Var, final nlm<va4> nlmVar) {
        m2b.f().b("Sending report through Google DataTransport: " + va4Var.d());
        final boolean z = SystemClock.elapsedRealtime() - this.d < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        this.h.b(b07.h(va4Var.b()), new uun() { // from class: com.oplus.aiunit.vision.axg
            @Override // com.oplus.aiunit.vision.uun
            public final void a(Exception exc) {
                cxg.a(this.a, nlmVar, z, va4Var, exc);
            }
        });
    }

    @SuppressLint({"ThreadPoolCreation"})
    public cxg(double d, double d2, long j, bun<CrashlyticsReport> bunVar, pfd pfdVar) {
        this.a = d;
        this.b = d2;
        this.c = j;
        this.h = bunVar;
        this.i = pfdVar;
        this.d = SystemClock.elapsedRealtime();
        int i = (int) d;
        this.e = i;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i);
        this.f = arrayBlockingQueue;
        this.g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.j = 0;
        this.k = 0L;
    }
}
