package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public abstract class sg8 {
    public static final Object a = new Object();
    public static int b = 9;

    @Nullable
    public static yts c = null;

    @Nullable
    @VisibleForTesting
    public static HandlerThread d = null;

    @Nullable
    public static Executor e = null;
    public static boolean f = false;

    public static int a() {
        return 4225;
    }

    @NonNull
    public static sg8 b(@NonNull Context context) {
        synchronized (a) {
            try {
                if (c == null) {
                    c = new yts(context.getApplicationContext(), f ? c().getLooper() : context.getMainLooper(), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    @NonNull
    public static HandlerThread c() {
        synchronized (a) {
            try {
                HandlerThread handlerThread = d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", b);
                d = handlerThread2;
                handlerThread2.start();
                return d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d() {
        synchronized (a) {
            try {
                yts ytsVar = c;
                if (ytsVar != null && !f) {
                    ytsVar.h(c().getLooper());
                }
                f = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract ConnectionResult e(zks zksVar, ServiceConnection serviceConnection, String str, @Nullable Executor executor);

    public final void f(@NonNull String str, @NonNull String str2, int i, @NonNull ServiceConnection serviceConnection, @NonNull String str3, boolean z) {
        g(new zks(str, str2, 4225, z), serviceConnection, str3);
    }

    public abstract void g(zks zksVar, ServiceConnection serviceConnection, String str);
}
