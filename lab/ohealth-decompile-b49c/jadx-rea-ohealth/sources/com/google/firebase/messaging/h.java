package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.messaging.h;
import com.oplus.aiunit.vision.lfd;
import com.oplus.aiunit.vision.nkm;
import com.oplus.aiunit.vision.nlm;
import com.oplus.aiunit.vision.opc;
import com.oplus.aiunit.vision.vy3;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class h implements ServiceConnection {
    public final Context i;
    public final Intent j;
    public final ScheduledExecutorService k;
    public final Queue<a> l;

    @Nullable
    public g m;

    @GuardedBy("this")
    public boolean n;

    public static class a {
        public final Intent a;
        public final nlm<Void> b = new nlm<>();

        public a(Intent intent) {
            this.a = intent;
        }

        public static /* synthetic */ void b(a aVar) {
            aVar.getClass();
            Log.w("FirebaseMessaging", "Service took too long to process intent: " + aVar.a.getAction() + " finishing.");
            aVar.d();
        }

        public void c(ScheduledExecutorService scheduledExecutorService) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: com.oplus.aiunit.vision.rup
                @Override // java.lang.Runnable
                public final void run() {
                    h.a.b(this.i);
                }
            }, 20L, TimeUnit.SECONDS);
            e().c(scheduledExecutorService, new lfd() { // from class: com.oplus.aiunit.vision.sup
                @Override // com.oplus.aiunit.vision.lfd
                public final void onComplete(nkm nkmVar) {
                    scheduledFutureSchedule.cancel(false);
                }
            });
        }

        public void d() {
            this.b.e(null);
        }

        public nkm<Void> e() {
            return this.b.a();
        }
    }

    @SuppressLint({"ThreadPoolCreation"})
    public h(Context context, String str) {
        this(context, str, new ScheduledThreadPoolExecutor(0, new opc("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    @GuardedBy("this")
    public final void a() {
        while (!this.l.isEmpty()) {
            this.l.poll().d();
        }
    }

    public final synchronized void b() {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "flush queue called");
            }
            while (!this.l.isEmpty()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "found intent to be delivered");
                }
                g gVar = this.m;
                if (gVar == null || !gVar.isBinderAlive()) {
                    d();
                    return;
                }
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.m.b(this.l.poll());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized nkm<Void> c(Intent intent) {
        a aVar;
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
            }
            aVar = new a(intent);
            aVar.c(this.k);
            this.l.add(aVar);
            b();
        } catch (Throwable th) {
            throw th;
        }
        return aVar.e();
    }

    @GuardedBy("this")
    public final void d() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("binder is dead. start connection? ");
            sb.append(!this.n);
            Log.d("FirebaseMessaging", sb.toString());
        }
        if (this.n) {
            return;
        }
        this.n = true;
        try {
        } catch (SecurityException e) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e);
        }
        if (vy3.b().a(this.i, this.j, this, 65)) {
            return;
        }
        Log.e("FirebaseMessaging", "binding to the service failed");
        this.n = false;
        a();
    }

    @Override // android.content.ServiceConnection
    public synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        try {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
            }
            this.n = false;
            if (iBinder instanceof g) {
                this.m = (g) iBinder;
                b();
                return;
            }
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            a();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        b();
    }

    @VisibleForTesting
    public h(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.l = new ArrayDeque();
        this.n = false;
        Context applicationContext = context.getApplicationContext();
        this.i = applicationContext;
        this.j = new Intent(str).setPackage(applicationContext.getPackageName());
        this.k = scheduledExecutorService;
    }
}
