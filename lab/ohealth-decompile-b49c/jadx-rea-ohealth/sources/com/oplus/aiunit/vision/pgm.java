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
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.messaging.FirebaseMessaging;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public class pgm implements Runnable {
    public final long i;
    public final PowerManager.WakeLock j;
    public final FirebaseMessaging k;

    @SuppressLint({"ThreadPoolCreation"})
    @VisibleForTesting
    public ExecutorService l = new ThreadPoolExecutor(0, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new opc("firebase-iid-executor"));

    @VisibleForTesting
    public static class a extends BroadcastReceiver {

        @Nullable
        public pgm a;

        public a(pgm pgmVar) {
            this.a = pgmVar;
        }

        public void a() {
            if (pgm.c()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            this.a.b().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            pgm pgmVar = this.a;
            if (pgmVar != null && pgmVar.d()) {
                if (pgm.c()) {
                    Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                }
                this.a.k.r(this.a, 0L);
                this.a.b().unregisterReceiver(this);
                this.a = null;
            }
        }
    }

    @SuppressLint({"InvalidWakeLockTag"})
    @VisibleForTesting
    public pgm(FirebaseMessaging firebaseMessaging, long j) {
        this.k = firebaseMessaging;
        this.i = j;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) b().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.j = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    public static boolean c() {
        return Log.isLoggable("FirebaseMessaging", 3);
    }

    public Context b() {
        return this.k.s();
    }

    public boolean d() {
        ConnectivityManager connectivityManager = (ConnectivityManager) b().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    @VisibleForTesting
    public boolean e() throws IOException {
        try {
            if (this.k.p() == null) {
                Log.e("FirebaseMessaging", "Token retrieval failed: null");
                return false;
            }
            if (!Log.isLoggable("FirebaseMessaging", 3)) {
                return true;
            }
            Log.d("FirebaseMessaging", "Token successfully retrieved");
            return true;
        } catch (IOException e) {
            if (!xg8.i(e.getMessage())) {
                if (e.getMessage() != null) {
                    throw e;
                }
                Log.w("FirebaseMessaging", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            }
            Log.w("FirebaseMessaging", "Token retrieval failed: " + e.getMessage() + ". Will retry token retrieval");
            return false;
        } catch (SecurityException unused) {
            Log.w("FirebaseMessaging", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    @SuppressLint({"WakelockTimeout"})
    public void run() {
        if (o4i.b().e(b())) {
            this.j.acquire();
        }
        try {
            try {
                this.k.F(true);
                if (!this.k.D()) {
                    this.k.F(false);
                    if (!o4i.b().e(b())) {
                        return;
                    }
                } else if (!o4i.b().d(b()) || d()) {
                    if (e()) {
                        this.k.F(false);
                    } else {
                        this.k.K(this.i);
                    }
                    if (!o4i.b().e(b())) {
                        return;
                    }
                } else {
                    new a(this).a();
                    if (!o4i.b().e(b())) {
                        return;
                    }
                }
                this.j.release();
            } catch (IOException e) {
                Log.e("FirebaseMessaging", "Topic sync or token retrieval failed on hard failure exceptions: " + e.getMessage() + ". Won't retry the operation.");
                this.k.F(false);
                if (o4i.b().e(b())) {
                    this.j.release();
                }
            }
        } catch (Throwable th) {
            if (o4i.b().e(b())) {
                this.j.release();
            }
            throw th;
        }
    }
}
