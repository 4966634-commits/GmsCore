package com.google.android.clockwork.companion.partnerapi;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.clockwork.companion.partnerapi.PartnerApi;
import com.oplus.aiunit.vision.d9e;
import com.oplus.aiunit.vision.y6b;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public class a implements ServiceConnection {
    public static final a n = new a();
    public PartnerApi k;
    public CountDownLatch j = null;
    public Set<d9e> l = new HashSet();
    public IBinder.DeathRecipient m = new C0193a();
    public final ExecutorService i = new ThreadPoolExecutor(1, 1, 15, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* renamed from: com.google.android.clockwork.companion.partnerapi.a$a, reason: collision with other inner class name */
    public class C0193a implements IBinder.DeathRecipient {
        public C0193a() {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            if (a.this.k != null) {
                a.this.k.asBinder().unlinkToDeath(this, 0);
                a.this.k = null;
                Iterator it = a.this.l.iterator();
                while (it.hasNext()) {
                    ((d9e) it.next()).a();
                }
            }
        }
    }

    public class b implements Callable<PartnerApi> {
        public final /* synthetic */ Context i;

        public b(Context context) {
            this.i = context;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PartnerApi call() throws InterruptedException {
            long jUptimeMillis = SystemClock.uptimeMillis();
            int i = 0;
            while (a.this.k == null && i < 5) {
                a.this.e(this.i);
                i++;
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                StringBuilder sb = new StringBuilder();
                sb.append("getPartnerApi: retryTime=");
                sb.append(i);
                sb.append(" delay=");
                sb.append(jUptimeMillis2);
                sb.append(" mPartnerApi=");
                sb.append(a.this.k != null);
                y6b.a("PartnerApiHolder", sb.toString());
            }
            return a.this.k;
        }
    }

    public static a g() {
        return n;
    }

    public final void e(Context context) throws InterruptedException {
        Intent intent = new Intent();
        intent.setPackage("com.google.android.wearable.app");
        intent.setAction("com.google.android.wearable.app.action.INVOKE_PARTNER_API");
        Context applicationContext = context.getApplicationContext();
        this.j = new CountDownLatch(1);
        applicationContext.bindService(intent, this, 1);
        try {
            this.j.await(1L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            y6b.b("PartnerApiHolder", "bindPartnerApiSync: await exception " + e.toString());
        }
    }

    public final boolean f(Context context) throws PackageManager.NameNotFoundException {
        try {
            context.getPackageManager().getPackageInfo("com.google.android.wearable.app", 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    @Nullable
    public synchronized PartnerApi h(@NonNull Context context) {
        if (!f(context)) {
            return null;
        }
        PartnerApi partnerApi = this.k;
        if (partnerApi != null) {
            return partnerApi;
        }
        try {
            this.i.submit(new b(context)).get(2L, TimeUnit.SECONDS);
        } catch (Exception e) {
            y6b.b("PartnerApiHolder", "getPartnerApi: get exception " + e.toString());
        }
        return this.k;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
        y6b.a("PartnerApiHolder", "onServiceConnected: " + componentName);
        try {
            PartnerApi partnerApiAsInterface = PartnerApi.Stub.asInterface(iBinder);
            this.k = partnerApiAsInterface;
            partnerApiAsInterface.asBinder().linkToDeath(this.m, 0);
        } catch (RemoteException e) {
            y6b.b("PartnerApiHolder", "onServiceConnected: linkToDeath exception " + e.toString());
        }
        this.j.countDown();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        y6b.c("PartnerApiHolder", "onServiceDisconnected: " + componentName);
        PartnerApi partnerApi = this.k;
        if (partnerApi != null) {
            partnerApi.asBinder().unlinkToDeath(this.m, 0);
            this.k = null;
        }
        this.j.countDown();
    }
}
