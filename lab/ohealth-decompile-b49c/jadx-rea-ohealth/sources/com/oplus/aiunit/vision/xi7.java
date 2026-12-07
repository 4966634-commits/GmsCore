package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.GuardedBy;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* loaded from: classes4.dex */
public class xi7 {
    public static final Object c = new Object();

    @GuardedBy("lock")
    public static com.google.firebase.messaging.h d;
    public final Context a;
    public final Executor b = new wc5();

    public xi7(Context context) {
        this.a = context;
    }

    public static /* synthetic */ nkm a(Context context, Intent intent, boolean z, nkm nkmVar) {
        return (zoe.e() && ((Integer) nkmVar.l()).intValue() == 402) ? e(context, intent, z).i(new wc5(), new b74() { // from class: com.oplus.aiunit.vision.vi7
            @Override // com.oplus.aiunit.vision.b74
            public final Object a(nkm nkmVar2) {
                return xi7.d(nkmVar2);
            }
        }) : nkmVar;
    }

    public static /* synthetic */ Integer c(nkm nkmVar) {
        return -1;
    }

    public static /* synthetic */ Integer d(nkm nkmVar) {
        return 403;
    }

    public static nkm<Integer> e(Context context, Intent intent, boolean z) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Binding to service");
        }
        com.google.firebase.messaging.h hVarF = f(context, "com.google.firebase.MESSAGING_EVENT");
        if (!z) {
            return hVarF.c(intent).i(new wc5(), new b74() { // from class: com.oplus.aiunit.vision.wi7
                @Override // com.oplus.aiunit.vision.b74
                public final Object a(nkm nkmVar) {
                    return xi7.c(nkmVar);
                }
            });
        }
        if (o4i.b().e(context)) {
            kro.e(context, hVarF, intent);
        } else {
            hVarF.c(intent);
        }
        return mmm.f(-1);
    }

    public static com.google.firebase.messaging.h f(Context context, String str) {
        com.google.firebase.messaging.h hVar;
        synchronized (c) {
            try {
                if (d == null) {
                    d = new com.google.firebase.messaging.h(context, str);
                }
                hVar = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }

    public nkm<Integer> g(Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        return h(this.a, intent);
    }

    @SuppressLint({"InlinedApi"})
    public nkm<Integer> h(final Context context, final Intent intent) {
        boolean z = zoe.e() && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z2 = (intent.getFlags() & 268435456) != 0;
        return (!z || z2) ? mmm.c(this.b, new Callable() { // from class: com.oplus.aiunit.vision.ti7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Integer.valueOf(o4i.b().g(context, intent));
            }
        }).j(this.b, new b74() { // from class: com.oplus.aiunit.vision.ui7
            @Override // com.oplus.aiunit.vision.b74
            public final Object a(nkm nkmVar) {
                return xi7.a(context, intent, z2, nkmVar);
            }
        }) : e(context, intent, z2);
    }
}
