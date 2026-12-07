package com.heytap.databaseengine.api;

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
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.km8;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class a<T extends IInterface> {
    public static final Handler r = new Handler(Looper.getMainLooper());
    public final String a;
    public T e;
    public final Intent g;
    public final Context h;
    public final e<T> i;
    public final int j;
    public final int k;
    public int m;
    public CountDownLatch d = null;
    public final Set<d> f = new HashSet();
    public final Object l = new Object();
    public int n = 1;
    public final IBinder.DeathRecipient o = new C0308a();
    public final Runnable p = new b();
    public final ServiceConnection q = new c();
    public final ExecutorService b = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.oplus.aiunit.vision.xf0
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return com.heytap.databaseengine.api.a.a(runnable);
        }
    });
    public final ExecutorService c = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.oplus.aiunit.vision.yf0
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return com.heytap.databaseengine.api.a.c(runnable);
        }
    });

    /* renamed from: com.heytap.databaseengine.api.a$a, reason: collision with other inner class name */
    public class C0308a implements IBinder.DeathRecipient {
        public C0308a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            km8.a(a.this.a, "binderDied");
            synchronized (a.this.l) {
                try {
                    if (a.this.e != null) {
                        a.this.e.asBinder().unlinkToDeath(this, 0);
                        a.this.e = null;
                        if (a.this.d != null) {
                            a.this.d.countDown();
                        }
                        Iterator it = a.this.f.iterator();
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
            synchronized (a.this.l) {
                km8.e(a.this.a, "mApiTimeout: timeout unbind");
                a.this.e = null;
                try {
                    a.this.h.unbindService(a.this.q);
                } catch (Exception e) {
                    km8.e(a.this.a, "mApiTimeout: timeout failed " + e);
                }
            }
        }
    }

    public class c implements ServiceConnection {
        public c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x007b A[Catch: all -> 0x0052, TryCatch #0 {, blocks: (B:4:0x0021, B:6:0x0038, B:12:0x0073, B:14:0x007b, B:15:0x009c, B:17:0x00a4, B:18:0x00ad, B:11:0x0055), top: B:22:0x0021, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x00a4 A[Catch: all -> 0x0052, TryCatch #0 {, blocks: (B:4:0x0021, B:6:0x0038, B:12:0x0073, B:14:0x007b, B:15:0x009c, B:17:0x00a4, B:18:0x00ad, B:11:0x0055), top: B:22:0x0021, inners: #1 }] */
        @Override // android.content.ServiceConnection
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            km8.e(a.this.a, "onServiceConnected: " + componentName);
            synchronized (a.this.l) {
                try {
                    a aVar = a.this;
                    aVar.e = (IInterface) aVar.i.a(iBinder);
                } catch (RemoteException e) {
                    km8.b(a.this.a, "onServiceConnected: linkToDeath exception " + e.toString());
                }
                if (a.this.e != null) {
                    a.this.e.asBinder().linkToDeath(a.this.o, 0);
                    a.m(a.this);
                    if (a.this.m > 0) {
                        a.r.removeCallbacks(a.this.p);
                        a.r.postDelayed(a.this.p, a.this.m);
                    }
                    if (a.this.d != null) {
                        a.this.d.countDown();
                    }
                } else {
                    if (a.this.m > 0) {
                    }
                    if (a.this.d != null) {
                    }
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            km8.i(a.this.a, "onServiceDisconnected: " + componentName);
            synchronized (a.this.l) {
                if (a.this.e != null) {
                    try {
                        a.this.e.asBinder().unlinkToDeath(a.this.o, 0);
                    } catch (Exception unused) {
                    }
                    a.this.e = null;
                }
                if (a.this.d != null) {
                    a.this.d.countDown();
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

    public a(String str, Context context, Intent intent, int i, int i2, e<T> eVar, f fVar) {
        this.a = "Api-" + str;
        this.h = context.getApplicationContext();
        this.g = intent;
        this.i = eVar;
        this.j = i;
        this.k = i2;
    }

    public static /* synthetic */ Thread a(Runnable runnable) {
        return new Thread(runnable, "DataApi-E");
    }

    public static /* synthetic */ Thread c(Runnable runnable) {
        return new Thread(runnable, "DataApi-B");
    }

    public static /* bridge */ /* synthetic */ f m(a aVar) {
        aVar.getClass();
        return null;
    }

    public final boolean r() {
        try {
            return this.h.bindService(this.g, this.n, this.c, this.q);
        } catch (Exception e2) {
            km8.i(this.a, "bind: " + e2);
            return false;
        }
    }

    public final void s() throws InterruptedException {
        this.d = new CountDownLatch(1);
        if (!r()) {
            this.d.countDown();
        }
        try {
            this.d.await(this.k, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            km8.b(this.a, "bindPartnerApiSync: await exception " + e2.toString());
        }
    }

    @Nullable
    public T t() {
        return (T) u(1);
    }

    @Nullable
    public T u(int i) {
        T t;
        final long jUptimeMillis;
        boolean z;
        Throwable th;
        String str;
        String string;
        Throwable th2;
        Throwable th3 = null;
        if (i != this.n) {
            synchronized (this.l) {
                this.e = null;
                try {
                    this.h.unbindService(this.q);
                } catch (Exception e2) {
                    km8.b(this.a, "getApiSync unbindService e:" + e2.getMessage());
                }
            }
            this.n = i;
        }
        if (this.e != null) {
            if (this.m > 0) {
                Handler handler = r;
                handler.removeCallbacks(this.p);
                handler.postDelayed(this.p, this.m);
            }
            return this.e;
        }
        if (Looper.getMainLooper() == Looper.myLooper() && this.e == null) {
            r();
            km8.b(this.a, "getApiSync: called main thread and api is null");
            return null;
        }
        synchronized (this) {
            try {
                t = this.e;
            } catch (Exception e3) {
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                if (jUptimeMillis2 > 4000) {
                    th3 = new Throwable("called in main thread time out" + jUptimeMillis2);
                }
                str = this.a;
                StringBuilder sb = new StringBuilder();
                sb.append("getApiSync: delay=");
                sb.append(jUptimeMillis2);
                sb.append(" mApi=");
                if (this.e == null) {
                    z = false;
                }
                sb.append(z);
                sb.append(" e=");
                sb.append(e3);
                sb.append(" caller=");
                sb.append(km8.d(th3));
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
                if (this.e == null) {
                    z = false;
                }
                sb2.append(z);
                sb2.append(" e=");
                sb2.append((Object) null);
                sb2.append(" caller=");
                sb2.append(km8.d(th));
                km8.e(str2, sb2.toString());
                throw th4;
            } finally {
            }
            if (t != null) {
                return t;
            }
            if (Looper.getMainLooper() == Looper.myLooper()) {
                km8.b(this.a, "getApiSync: can not run in main thread");
                r();
                return null;
            }
            jUptimeMillis = SystemClock.uptimeMillis();
            z = true;
            this.b.submit(new Callable() { // from class: com.oplus.aiunit.vision.wf0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.i.v(jUptimeMillis);
                }
            }).get((this.j + 1) * this.k, TimeUnit.MILLISECONDS);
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
            if (this.e == null) {
                z = false;
            }
            sb3.append(z);
            sb3.append(" e=");
            sb3.append((Object) null);
            sb3.append(" caller=");
            sb3.append(km8.d(th2));
            string = sb3.toString();
            km8.e(str, string);
            return this.e;
        }
    }

    public final /* synthetic */ IInterface v(long j) throws Exception {
        T t;
        int i = 0;
        while (true) {
            t = this.e;
            if (t != null || i >= this.j) {
                break;
            }
            s();
            i++;
            long jUptimeMillis = SystemClock.uptimeMillis() - j;
            String str = this.a;
            StringBuilder sb = new StringBuilder();
            sb.append("getApiSync: retryTime=");
            sb.append(i);
            sb.append(" delay=");
            sb.append(jUptimeMillis);
            sb.append(" mApi=");
            sb.append(this.e != null);
            km8.e(str, sb.toString());
        }
        return t;
    }

    public void w(int i) {
        if (this.m == 0) {
            r.removeCallbacks(this.p);
        } else {
            Handler handler = r;
            handler.removeCallbacks(this.p);
            handler.postDelayed(this.p, this.m);
        }
        this.m = i;
    }
}
