package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public final class kro {
    public static final long a = TimeUnit.MINUTES.toMillis(1);
    public static final Object b = new Object();

    @GuardedBy("WakeLockHolder.syncObject")
    public static hro c;

    @GuardedBy("WakeLockHolder.syncObject")
    public static void b(Context context) {
        if (c == null) {
            hro hroVar = new hro(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            c = hroVar;
            hroVar.d(true);
        }
    }

    public static void c(@NonNull Intent intent) {
        synchronized (b) {
            try {
                if (c != null && d(intent)) {
                    f(intent, false);
                    c.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @VisibleForTesting
    public static boolean d(@NonNull Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    @SuppressLint({"TaskMainThread"})
    public static void e(Context context, com.google.firebase.messaging.h hVar, final Intent intent) {
        synchronized (b) {
            try {
                b(context);
                boolean zD = d(intent);
                f(intent, true);
                if (!zD) {
                    c.a(a);
                }
                hVar.c(intent).b(new lfd() { // from class: com.oplus.aiunit.vision.jro
                    @Override // com.oplus.aiunit.vision.lfd
                    public final void onComplete(nkm nkmVar) {
                        kro.c(intent);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void f(@NonNull Intent intent, boolean z) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z);
    }

    public static ComponentName g(@NonNull Context context, @NonNull Intent intent) {
        synchronized (b) {
            try {
                b(context);
                boolean zD = d(intent);
                f(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zD) {
                    c.a(a);
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
