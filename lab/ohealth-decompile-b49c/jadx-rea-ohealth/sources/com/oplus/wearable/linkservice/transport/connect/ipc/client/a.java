package com.oplus.wearable.linkservice.transport.connect.ipc.client;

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
import com.oplus.aiunit.vision.iw8;
import com.oplus.aiunit.vision.r6p;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes12.dex */
public class a<T extends IInterface> {
    public static final Handler r = new Handler(Looper.getMainLooper());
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
    public final f l;
    public int m;
    public int n;
    public final IBinder.DeathRecipient o;
    public final Runnable p;
    public final ServiceConnection q;

    /* renamed from: com.oplus.wearable.linkservice.transport.connect.ipc.client.a$a, reason: collision with other inner class name */
    public class C0603a implements IBinder.DeathRecipient {
        public C0603a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            synchronized (a.this.k) {
                try {
                    if (a.this.d != null) {
                        a.this.d.asBinder().unlinkToDeath(this, 0);
                        a.this.d = null;
                        if (a.this.c != null) {
                            a.this.c.countDown();
                        }
                        Iterator it = a.this.e.iterator();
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
            synchronized (a.this.k) {
                r6p.d(a.this.a, "mApiTimeout: timeout unbind");
                a.this.d = null;
                try {
                    a.this.g.unbindService(a.this.q);
                } catch (Exception e) {
                    r6p.d(a.this.a, "mApiTimeout: timeout failed " + e);
                }
            }
        }
    }

    public class c implements ServiceConnection {
        public c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x007f A[Catch: all -> 0x0056, TryCatch #0 {, blocks: (B:4:0x0021, B:6:0x004c, B:12:0x0077, B:14:0x007f, B:15:0x00a0, B:17:0x00a8, B:18:0x00b1, B:11:0x0059), top: B:22:0x0021, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x00a8 A[Catch: all -> 0x0056, TryCatch #0 {, blocks: (B:4:0x0021, B:6:0x004c, B:12:0x0077, B:14:0x007f, B:15:0x00a0, B:17:0x00a8, B:18:0x00b1, B:11:0x0059), top: B:22:0x0021, inners: #1 }] */
        @Override // android.content.ServiceConnection
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            r6p.d(a.this.a, "onServiceConnected: " + componentName);
            synchronized (a.this.k) {
                try {
                    a aVar = a.this;
                    aVar.d = (IInterface) aVar.h.a(iBinder);
                    a.this.d.asBinder().linkToDeath(a.this.o, 0);
                } catch (RemoteException e) {
                    r6p.b(a.this.a, "onServiceConnected: linkToDeath exception " + e.toString());
                }
                if (a.this.l != null) {
                    a.this.l.a(iBinder);
                    if (a.this.m > 0) {
                        a.r.removeCallbacks(a.this.p);
                        a.r.postDelayed(a.this.p, a.this.m);
                    }
                    if (a.this.c != null) {
                        a.this.c.countDown();
                    }
                } else {
                    if (a.this.m > 0) {
                    }
                    if (a.this.c != null) {
                    }
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            r6p.k(a.this.a, "onServiceDisconnected: " + componentName);
            synchronized (a.this.k) {
                if (a.this.d != null) {
                    try {
                        a.this.d.asBinder().unlinkToDeath(a.this.o, 0);
                    } catch (Exception unused) {
                    }
                    a.this.d = null;
                }
                if (a.this.c != null) {
                    a.this.c.countDown();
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
        void a(IBinder iBinder);
    }

    public a(String str, Context context, Intent intent, e<T> eVar, f fVar) {
        this(str, context, intent, 4, 500, eVar, fVar);
    }

    public void p(d dVar) {
        this.e.add(dVar);
    }

    public final boolean q() {
        return this.g.bindService(this.f, this.q, 1);
    }

    public final void r() throws InterruptedException {
        this.c = new CountDownLatch(1);
        if (!q()) {
            this.c.countDown();
        }
        try {
            this.c.await(this.j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e2) {
            r6p.b(this.a, "bindPartnerApiSync: await exception " + e2.toString());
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
        if (i != this.n) {
            synchronized (this.k) {
                this.d = null;
                try {
                    this.g.unbindService(this.q);
                } catch (Exception unused) {
                }
            }
            this.n = i;
        }
        if (this.d != null) {
            if (this.m > 0) {
                Handler handler = r;
                handler.removeCallbacks(this.p);
                handler.postDelayed(this.p, this.m);
            }
            return this.d;
        }
        if (Looper.getMainLooper() == Looper.myLooper() && this.d == null) {
            q();
            r6p.b(this.a, "getApiSync: called main thread and api is null");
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
                r6p.d(str2, sb2.toString());
                throw th4;
            } finally {
            }
            if (t != null) {
                return t;
            }
            z = true;
            if (Looper.getMainLooper() == Looper.myLooper()) {
                r6p.b(this.a, "getApiSync: can not run in main thread");
                this.g.bindService(this.f, this.q, 1);
                return null;
            }
            jUptimeMillis = SystemClock.uptimeMillis();
            this.b.submit(new Callable() { // from class: com.oplus.aiunit.vision.vf0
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
            r6p.d(str, string);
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
            r6p.d(str, sb.toString());
        }
        return t;
    }

    public a(String str, Context context, Intent intent, int i, int i2, e<T> eVar, f fVar) {
        this.c = null;
        this.e = new HashSet();
        this.k = new Object();
        this.n = 1;
        this.o = new C0603a();
        this.p = new b();
        this.q = new c();
        String str2 = "Api-" + str;
        this.a = str2;
        this.b = iw8.e(str2);
        this.g = context.getApplicationContext();
        this.f = intent;
        this.h = eVar;
        this.i = i;
        this.j = i2;
        this.l = fVar;
    }
}
