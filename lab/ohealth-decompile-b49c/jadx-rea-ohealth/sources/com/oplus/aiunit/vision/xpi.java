package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.ef8;
import com.oplus.aiunit.vision.yy3;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public final class xpi {
    public static volatile xpi d;
    public final c a;

    @GuardedBy("this")
    public final Set<yy3.a> b = new HashSet();

    @GuardedBy("this")
    public boolean c;

    public class a implements ef8.b<ConnectivityManager> {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // com.oplus.aiunit.vision.ef8.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.a.getSystemService("connectivity");
        }
    }

    public class b implements yy3.a {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.yy3.a
        public void a(boolean z) {
            ArrayList arrayList;
            e9o.b();
            synchronized (xpi.this) {
                arrayList = new ArrayList(xpi.this.b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((yy3.a) it.next()).a(z);
            }
        }
    }

    public interface c {
        boolean a();

        void unregister();
    }

    @RequiresApi(24)
    public static final class d implements c {
        public boolean a;
        public final yy3.a b;
        public final ef8.b<ConnectivityManager> c;
        public final ConnectivityManager.NetworkCallback d = new a();

        public class a extends ConnectivityManager.NetworkCallback {

            /* renamed from: com.oplus.aiunit.vision.xpi$d$a$a, reason: collision with other inner class name */
            public class RunnableC0583a implements Runnable {
                public final /* synthetic */ boolean i;

                public RunnableC0583a(boolean z) {
                    this.i = z;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.i);
                }
            }

            public a() {
            }

            public void a(boolean z) {
                e9o.b();
                d dVar = d.this;
                boolean z2 = dVar.a;
                dVar.a = z;
                if (z2 != z) {
                    dVar.b.a(z);
                }
            }

            public final void b(boolean z) {
                e9o.w(new RunnableC0583a(z));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(@NonNull Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(@NonNull Network network) {
                b(false);
            }
        }

        public d(ef8.b<ConnectivityManager> bVar, yy3.a aVar) {
            this.c = bVar;
            this.b = aVar;
        }

        @Override // com.oplus.aiunit.vision.xpi.c
        @SuppressLint({"MissingPermission"})
        public boolean a() {
            this.a = this.c.get().getActiveNetwork() != null;
            try {
                this.c.get().registerDefaultNetworkCallback(this.d);
                return true;
            } catch (RuntimeException e) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e);
                }
                return false;
            }
        }

        @Override // com.oplus.aiunit.vision.xpi.c
        public void unregister() {
            this.c.get().unregisterNetworkCallback(this.d);
        }
    }

    public xpi(@NonNull Context context) {
        this.a = new d(ef8.a(new a(context)), new b());
    }

    public static xpi a(@NonNull Context context) {
        if (d == null) {
            synchronized (xpi.class) {
                try {
                    if (d == null) {
                        d = new xpi(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return d;
    }

    @GuardedBy("this")
    public final void b() {
        if (this.c || this.b.isEmpty()) {
            return;
        }
        this.c = this.a.a();
    }

    @GuardedBy("this")
    public final void c() {
        if (this.c && this.b.isEmpty()) {
            this.a.unregister();
            this.c = false;
        }
    }

    public synchronized void d(yy3.a aVar) {
        this.b.add(aVar);
        b();
    }

    public synchronized void e(yy3.a aVar) {
        this.b.remove(aVar);
        c();
    }
}
