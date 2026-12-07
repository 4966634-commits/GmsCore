package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

@Deprecated
/* loaded from: classes8.dex */
public class zf0<T extends IInterface> {
    public static final Handler q = new Handler(Looper.getMainLooper());
    public final String a;
    public final ExecutorService b;
    public CountDownLatch c;
    public T d;
    public final Set<d> e;
    public final Intent f;
    public final Context g;
    public final e<T> h;
    public final int i;
    public final int j;
    public final Object k;
    public int l;
    public int m;
    public final IBinder.DeathRecipient n;
    public final Runnable o;
    public final ServiceConnection p;

    public class a implements IBinder.DeathRecipient {
        public a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            f2b.c(zf0.this.a, "binderDied");
            synchronized (zf0.this.k) {
                try {
                    if (zf0.this.d != null) {
                        zf0.this.d.asBinder().unlinkToDeath(this, 0);
                        zf0.this.d = null;
                        if (zf0.this.c != null) {
                            zf0.this.c.countDown();
                        }
                        Iterator it = zf0.this.e.iterator();
                        while (it.hasNext()) {
                            ((d) it.next()).a();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (zf0.this.k) {
                f2b.o(zf0.this.a, "mApiTimeout: timeout unbind");
                zf0.this.d = null;
                try {
                    zf0.this.g.unbindService(zf0.this.p);
                } catch (Exception e) {
                    f2b.o(zf0.this.a, "mApiTimeout: timeout failed " + e);
                }
            }
        }
    }

    public class c implements ServiceConnection {
        public c() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            f2b.o(zf0.this.a, "onServiceConnected: " + componentName);
            synchronized (zf0.this.k) {
                try {
                    zf0 zf0Var = zf0.this;
                    zf0Var.d = (IInterface) zf0Var.h.a(iBinder);
                    zf0.this.d.asBinder().linkToDeath(zf0.this.n, 0);
                    zf0.k(zf0.this);
                } catch (RemoteException e) {
                    f2b.g(zf0.this.a, "onServiceConnected: linkToDeath exception " + e.toString());
                }
                if (zf0.this.l > 0) {
                    zf0.q.removeCallbacks(zf0.this.o);
                    zf0.q.postDelayed(zf0.this.o, zf0.this.l);
                }
                if (zf0.this.c != null) {
                    zf0.this.c.countDown();
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            f2b.v(zf0.this.a, "onServiceDisconnected: " + componentName);
            synchronized (zf0.this.k) {
                if (zf0.this.d != null) {
                    try {
                        zf0.this.d.asBinder().unlinkToDeath(zf0.this.n, 0);
                        zf0.l(zf0.this);
                    } catch (Exception unused) {
                    }
                    zf0.this.d = null;
                }
                if (zf0.this.c != null) {
                    zf0.this.c.countDown();
                }
            }
        }
    }

    public interface d {
        void a();
    }

    public interface e<T> {
        T a(IBinder iBinder);
    }

    public interface f {
    }

    public interface g {
    }

    public zf0(String str, Context context, Intent intent, e<T> eVar) {
        this(str, context, intent, 4, 500, eVar, null, null);
    }

    public static /* bridge */ /* synthetic */ f k(zf0 zf0Var) {
        zf0Var.getClass();
        return null;
    }

    public static /* bridge */ /* synthetic */ g l(zf0 zf0Var) {
        zf0Var.getClass();
        return null;
    }

    public final boolean q() {
        try {
            return this.g.bindService(this.f, this.p, 1);
        } catch (Exception e2) {
            f2b.v(this.a, "bind: " + e2);
            return false;
        }
    }

    public final void r() throws InterruptedException {
        this.c = new CountDownLatch(1);
        if (!q()) {
            this.c.countDown();
        }
        try {
            this.c.await(this.j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            f2b.g(this.a, "bindPartnerApiSync: await exception " + e2.toString());
        }
    }

    @Nullable
    public T s() {
        return (T) t(1);
    }

    @Nullable
    public T t(int i) {
        T t;
        boolean z;
        final long jUptimeMillis;
        Throwable th;
        String str;
        String string;
        Throwable th2;
        Throwable th3 = null;
        if (i != this.m) {
            synchronized (this.k) {
                this.d = null;
                try {
                    this.g.unbindService(this.p);
                } catch (Exception unused) {
                }
            }
            this.m = i;
        }
        if (this.d != null) {
            if (this.l > 0) {
                Handler handler = q;
                handler.removeCallbacks(this.o);
                handler.postDelayed(this.o, this.l);
            }
            return this.d;
        }
        if (Looper.getMainLooper() == Looper.myLooper() && this.d == null) {
            q();
            f2b.g(this.a, "getApiSync: called main thread and api is null");
            return null;
        }
        synchronized (this) {
            try {
                t = this.d;
            } catch (Exception e2) {
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                if (jUptimeMillis2 > 4000) {
                    th3 = new Throwable("called in main thread time out" + jUptimeMillis2);
                }
                str = this.a;
                StringBuilder sb = new StringBuilder();
                sb.append("getApiSync: delay=");
                sb.append(jUptimeMillis2);
                sb.append(" mApi=");
                if (this.d == null) {
                    z = false;
                }
                sb.append(z);
                sb.append(" e=");
                sb.append(e2);
                sb.append(" caller=");
                sb.append(Log.getStackTraceString(th3));
                string = sb.toString();
            } catch (Throwable th4) {
                long jUptimeMillis3 = SystemClock.uptimeMillis() - jUptimeMillis;
                if (jUptimeMillis3 > 4000) {
                    th = new Throwable("called in main thread time out" + jUptimeMillis3);
                } else {
                    th = null;
                }
                String str2 = this.a;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getApiSync: delay=");
                sb2.append(jUptimeMillis3);
                sb2.append(" mApi=");
                if (this.d == null) {
                    z = false;
                }
                sb2.append(z);
                sb2.append(" e=");
                sb2.append((Object) null);
                sb2.append(" caller=");
                sb2.append(Log.getStackTraceString(th));
                f2b.o(str2, sb2.toString());
                throw th4;
            } finally {
            }
            if (t != null) {
                return t;
            }
            z = true;
            if (Looper.getMainLooper() == Looper.myLooper()) {
                f2b.g(this.a, "getApiSync: can not run in main thread");
                this.g.bindService(this.f, this.p, 1);
                return null;
            }
            jUptimeMillis = SystemClock.uptimeMillis();
            this.b.submit(new Callable() { // from class: com.oplus.aiunit.vision.uf0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.i.u(jUptimeMillis);
                }
            }).get((this.i + 1) * this.j, TimeUnit.MILLISECONDS);
            long jUptimeMillis4 = SystemClock.uptimeMillis() - jUptimeMillis;
            if (jUptimeMillis4 > 4000) {
                th2 = new Throwable("called in main thread time out" + jUptimeMillis4);
            } else {
                th2 = null;
            }
            str = this.a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("getApiSync: delay=");
            sb3.append(jUptimeMillis4);
            sb3.append(" mApi=");
            if (this.d == null) {
                z = false;
            }
            sb3.append(z);
            sb3.append(" e=");
            sb3.append((Object) null);
            sb3.append(" caller=");
            sb3.append(Log.getStackTraceString(th2));
            string = sb3.toString();
            f2b.o(str, string);
            return this.d;
        }
    }

    public final /* synthetic */ IInterface u(long j) throws Exception {
        T t;
        int i = 0;
        while (true) {
            t = this.d;
            if (t != null || i >= this.i) {
                break;
            }
            r();
            i++;
            long jUptimeMillis = SystemClock.uptimeMillis() - j;
            String str = this.a;
            StringBuilder sb = new StringBuilder();
            sb.append("getApiSync: retryTime=");
            sb.append(i);
            sb.append(" delay=");
            sb.append(jUptimeMillis);
            sb.append(" mApi=");
            sb.append(this.d != null);
            f2b.o(str, sb.toString());
        }
        return t;
    }

    public void v(int i) {
        if (this.l == 0) {
            q.removeCallbacks(this.o);
        } else {
            Handler handler = q;
            handler.removeCallbacks(this.o);
            handler.postDelayed(this.o, this.l);
        }
        this.l = i;
    }

    public zf0(String str, Context context, Intent intent, int i, int i2, e<T> eVar, f fVar, g gVar) {
        this.c = null;
        this.e = new HashSet();
        this.k = new Object();
        this.m = 1;
        this.n = new a();
        this.o = new b();
        this.p = new c();
        String str2 = "Api-" + str;
        this.a = str2;
        this.b = iw8.e(str2);
        this.g = context.getApplicationContext();
        this.f = intent;
        this.h = eVar;
        this.i = i;
        this.j = i2;
    }
}
