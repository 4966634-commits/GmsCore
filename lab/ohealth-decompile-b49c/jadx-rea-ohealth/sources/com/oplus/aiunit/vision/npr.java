package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.core.content.PermissionChecker;

/* loaded from: classes3.dex */
public final class npr implements ipr {

    @GuardedBy("GservicesLoader.class")
    public static npr c;
    public final Context a;
    public final ContentObserver b;

    public npr() {
        this.a = null;
        this.b = null;
    }

    public static npr a(Context context) {
        npr nprVar;
        synchronized (npr.class) {
            try {
                if (c == null) {
                    c = PermissionChecker.checkSelfPermission(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new npr(context) : new npr();
                }
                nprVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return nprVar;
    }

    public static synchronized void b() {
        Context context;
        try {
            npr nprVar = c;
            if (nprVar != null && (context = nprVar.a) != null && nprVar.b != null) {
                context.getContentResolver().unregisterContentObserver(c.b);
            }
            c = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final /* synthetic */ String c(String str) {
        return jkr.a(this.a.getContentResolver(), str, null);
    }

    @Override // com.oplus.aiunit.vision.ipr
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final String zza(final String str) {
        Context context = this.a;
        if (context != null && !hnr.b(context)) {
            try {
                return (String) dpr.a(new spr() { // from class: com.oplus.aiunit.vision.bqr
                    @Override // com.oplus.aiunit.vision.spr
                    public final Object zza() {
                        return this.a.c(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e) {
                Log.e("GservicesLoader", "Unable to read GServices for: " + str, e);
            }
        }
        return null;
    }

    public npr(Context context) {
        this.a = context;
        wpr wprVar = new wpr(this, null);
        this.b = wprVar;
        context.getContentResolver().registerContentObserver(dkr.a, true, wprVar);
    }
}
