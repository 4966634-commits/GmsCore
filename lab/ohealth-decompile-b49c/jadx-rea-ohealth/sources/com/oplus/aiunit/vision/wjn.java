package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;

/* loaded from: classes4.dex */
public class wjn implements Runnable {
    public static final Object n = new Object();

    @GuardedBy("TOPIC_SYNC_TASK_LOCK")
    public static Boolean o;

    @GuardedBy("TOPIC_SYNC_TASK_LOCK")
    public static Boolean p;
    public final Context i;
    public final q6c j;
    public final PowerManager.WakeLock k;
    public final vjn l;
    public final long m;

    @VisibleForTesting
    public class a extends BroadcastReceiver {

        @Nullable
        @GuardedBy("this")
        public wjn a;

        public a(wjn wjnVar) {
            this.a = wjnVar;
        }

        public void a() {
            if (wjn.j()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            wjn.this.i.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            try {
                wjn wjnVar = this.a;
                if (wjnVar == null) {
                    return;
                }
                if (wjnVar.i()) {
                    if (wjn.j()) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    this.a.l.l(this.a, 0L);
                    context.unregisterReceiver(this);
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public wjn(vjn vjnVar, Context context, q6c q6cVar, long j) {
        this.l = vjnVar;
        this.i = context;
        this.m = j;
        this.j = q6cVar;
        this.k = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static String e(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    public static boolean f(Context context) {
        boolean zBooleanValue;
        synchronized (n) {
            try {
                Boolean bool = p;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                p = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public static boolean g(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = context.checkCallingOrSelfPermission(str) == 0;
        if (!z && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", e(str));
        }
        return z;
    }

    public static boolean h(Context context) {
        boolean zBooleanValue;
        synchronized (n) {
            try {
                Boolean bool = o;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                o = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    public static boolean j() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean i() {
        boolean z;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.i.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            if (activeNetworkInfo != null) {
                z = activeNetworkInfo.isConnected();
            }
        } catch (Throwable th) {
            throw th;
        }
        return z;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public void run() {
        PowerManager.WakeLock wakeLock;
        if (h(this.i)) {
            this.k.acquire(com.google.firebase.messaging.a.a);
        }
        try {
            try {
                try {
                    this.l.n(true);
                    if (!this.j.g()) {
                        this.l.n(false);
                        if (!h(this.i)) {
                            return;
                        } else {
                            wakeLock = this.k;
                        }
                    } else if (!f(this.i) || i()) {
                        if (this.l.r()) {
                            this.l.n(false);
                        } else {
                            this.l.s(this.m);
                        }
                        if (!h(this.i)) {
                            return;
                        } else {
                            wakeLock = this.k;
                        }
                    } else {
                        new a(this).a();
                        if (!h(this.i)) {
                            return;
                        } else {
                            wakeLock = this.k;
                        }
                    }
                    wakeLock.release();
                } catch (RuntimeException unused) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            } catch (IOException e) {
                Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e.getMessage());
                this.l.n(false);
                if (h(this.i)) {
                    this.k.release();
                }
            }
        } catch (Throwable th) {
            if (h(this.i)) {
                try {
                    this.k.release();
                } catch (RuntimeException unused2) {
                    Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                }
            }
            throw th;
        }
    }
}
