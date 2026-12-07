package com.glyphix.mas.common;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;
import com.glyphix.mas.utils.GxLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public class c {
    private static String g = "NetConnectManager";
    public static c h;
    private ConnectivityManager a;
    private Context c;
    private b b = new b(100);
    private List<d> d = new ArrayList();
    private boolean e = false;
    private C0188c f = new C0188c();

    public class b {
        private Handler a = new Handler(Looper.getMainLooper());
        private Runnable b;
        private long c;

        public class a implements Runnable {
            final /* synthetic */ Runnable a;

            public a(Runnable runnable) {
                this.a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.run();
            }
        }

        public b(long j) {
            this.c = j;
        }

        public void a() {
            Runnable runnable = this.b;
            if (runnable != null) {
                this.a.removeCallbacks(runnable);
            }
        }

        public void a(Runnable runnable) {
            Runnable runnable2 = this.b;
            if (runnable2 != null) {
                this.a.removeCallbacks(runnable2);
            }
            a aVar = new a(runnable);
            this.b = aVar;
            this.a.postDelayed(aVar, this.c);
        }
    }

    /* renamed from: com.glyphix.mas.common.c$c, reason: collision with other inner class name */
    public class C0188c extends ConnectivityManager.NetworkCallback {
        private C0188c() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            super.onCapabilitiesChanged(network, networkCapabilities);
            final boolean zHasCapability = networkCapabilities.hasCapability(16);
            c.this.b.a(new Runnable() { // from class: com.glyphix.mas.common.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.a(zHasCapability);
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            c.this.b.a(new Runnable() { // from class: com.glyphix.mas.common.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.a();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(boolean z) {
            if (c.this.e != z) {
                c.this.e = z;
                Iterator it = c.this.d.iterator();
                while (it.hasNext()) {
                    ((d) it.next()).a(z);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            a(false);
        }
    }

    public interface d {
        void a(boolean z);
    }

    public c(Context context) {
        this.c = context;
        h = this;
        c();
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        this.a = connectivityManager;
        connectivityManager.registerDefaultNetworkCallback(this.f);
    }

    public boolean b() {
        GxLogger.getInstance().info("query network status ", this.e + "");
        return this.e;
    }

    public void c() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.c.getSystemService("connectivity");
        Network activeNetwork = connectivityManager.getActiveNetwork();
        boolean z = false;
        if (activeNetwork == null) {
            this.e = false;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16)) {
            z = true;
        }
        this.e = z;
    }

    public void a(d dVar) {
        this.d.add(dVar);
    }

    public void a() {
        this.a.unregisterNetworkCallback(this.f);
        this.d.clear();
    }
}
