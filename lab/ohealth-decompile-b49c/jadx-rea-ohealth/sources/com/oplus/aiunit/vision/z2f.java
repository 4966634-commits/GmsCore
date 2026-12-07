package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes7.dex */
public class z2f<T extends IInterface> {
    public final String a;
    public final ExecutorService b;
    public T c;
    public final b d;
    public final d<T> e;
    public final int f;
    public final int g;
    public final Object h;
    public final e<T> i;
    public final IBinder.DeathRecipient j;
    public final c<T> k;

    public class a implements IBinder.DeathRecipient {
        public a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            f2b.o(z2f.this.a, "binderDied: ");
            synchronized (z2f.this.h) {
                try {
                    if (z2f.this.c != null) {
                        z2f.this.c.asBinder().unlinkToDeath(this, 0);
                        z2f.this.c = null;
                    }
                    if (z2f.this.d != null) {
                        z2f.this.d.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public interface b {
        void a();
    }

    public interface c<T> {
        T a();
    }

    public interface d<T> {
    }

    public interface e<T extends IInterface> {
        void a(T t);
    }

    public z2f(String str, d<T> dVar, c<T> cVar, e<T> eVar, b bVar) {
        this(str, 2, 2000, dVar, cVar, eVar, bVar);
    }

    @Nullable
    public T h(Context context, boolean z, String str) {
        T t;
        Throwable th;
        final long jUptimeMillis;
        boolean z2;
        Throwable th2;
        Throwable th3;
        T t2 = this.c;
        if (t2 != null) {
            return t2;
        }
        boolean zB = jln.b();
        synchronized (this) {
            try {
                t = this.c;
            } catch (Exception e2) {
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                if (jUptimeMillis2 > 4000) {
                    th = new Throwable("called in main thread time out" + jUptimeMillis2);
                }
                String str2 = this.a;
                StringBuilder sb = new StringBuilder();
                sb.append("getApiSync: delay=");
                sb.append(jUptimeMillis2);
                sb.append(" mApi=");
                if (this.c == null) {
                    z2 = false;
                }
                sb.append(z2);
                sb.append(" e=");
                sb.append(e2);
                sb.append(" caller=");
                sb.append(f2b.m(th));
                f2b.o(str2, sb.toString());
            } catch (Throwable th4) {
                long jUptimeMillis3 = SystemClock.uptimeMillis() - jUptimeMillis;
                if (jUptimeMillis3 > 4000) {
                    th2 = new Throwable("called in main thread time out" + jUptimeMillis3);
                } else {
                    th2 = null;
                }
                String str3 = this.a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getApiSync: delay=");
                sb2.append(jUptimeMillis3);
                sb2.append(" mApi=");
                if (this.c == null) {
                    z2 = false;
                }
                sb2.append(z2);
                sb2.append(" e=");
                sb2.append((Object) null);
                sb2.append(" caller=");
                sb2.append(f2b.m(th2));
                f2b.o(str3, sb2.toString());
                throw th4;
            } finally {
            }
            if (t != null) {
                return t;
            }
            th = null;
            if (!zB) {
                f2b.o(this.a, "getApi: agreeProtocol false");
                return null;
            }
            if (!z && !c0f.e(context, str)) {
                f2b.o(this.a, "getApi: pName=" + str + " not running");
                return null;
            }
            jUptimeMillis = SystemClock.uptimeMillis();
            z2 = true;
            this.b.submit(new Callable() { // from class: com.oplus.aiunit.vision.x2f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.i.j(jUptimeMillis);
                }
            }).get((this.f + 1) * this.g, TimeUnit.MILLISECONDS);
            long jUptimeMillis4 = SystemClock.uptimeMillis() - jUptimeMillis;
            if (jUptimeMillis4 > 4000) {
                th3 = new Throwable("called in main thread time out" + jUptimeMillis4);
            } else {
                th3 = null;
            }
            String str4 = this.a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("getApiSync: delay=");
            sb3.append(jUptimeMillis4);
            sb3.append(" mApi=");
            if (this.c == null) {
                z2 = false;
            }
            sb3.append(z2);
            sb3.append(" e=");
            sb3.append((Object) null);
            sb3.append(" caller=");
            sb3.append(f2b.m(th3));
            f2b.o(str4, sb3.toString());
            return this.c;
        }
    }

    public final /* synthetic */ void i(IInterface iInterface) {
        this.i.a(iInterface);
    }

    public final /* synthetic */ IInterface j(long j) throws Exception {
        final T t;
        int i = 0;
        while (true) {
            t = this.c;
            if (t != null || i >= this.f) {
                break;
            }
            this.c = this.k.a();
            i++;
            long jUptimeMillis = SystemClock.uptimeMillis() - j;
            String str = this.a;
            StringBuilder sb = new StringBuilder();
            sb.append("getApiSync: retryTime=");
            sb.append(i);
            sb.append(" delay=");
            sb.append(jUptimeMillis);
            sb.append(" mApi=");
            sb.append(this.c != null);
            f2b.o(str, sb.toString());
        }
        if (t != null && this.i != null) {
            t.asBinder().linkToDeath(this.j, 0);
            this.b.submit(new Runnable() { // from class: com.oplus.aiunit.vision.y2f
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.i(t);
                }
            });
        }
        return this.c;
    }

    public z2f(String str, int i, int i2, d<T> dVar, c<T> cVar, e<T> eVar, b bVar) {
        this.h = new Object();
        this.j = new a();
        String str2 = "Api-" + str;
        this.a = str2;
        this.b = iw8.e(str2);
        this.k = cVar;
        this.e = dVar;
        this.f = i;
        this.g = i2;
        this.i = eVar;
        this.d = bVar;
    }
}
