package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes3.dex */
public final class e2t {

    @Nullable
    public static e2t e;
    public final Context a;
    public final ScheduledExecutorService b;
    public brs c = new brs(this, null);
    public int d = 1;

    @VisibleForTesting
    public e2t(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.b = scheduledExecutorService;
        this.a = context.getApplicationContext();
    }

    public static synchronized e2t b(Context context) {
        try {
            if (e == null) {
                s9r.a();
                e = new e2t(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new opc("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    public final nkm c(int i, Bundle bundle) {
        return g(new tvs(f(), i, bundle));
    }

    public final nkm d(int i, Bundle bundle) {
        return g(new u0t(f(), i, bundle));
    }

    public final synchronized int f() {
        int i;
        i = this.d;
        this.d = i + 1;
        return i;
    }

    public final synchronized nkm g(dxs dxsVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(dxsVar.toString()));
            }
            if (!this.c.g(dxsVar)) {
                brs brsVar = new brs(this, null);
                this.c = brsVar;
                brsVar.g(dxsVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return dxsVar.b.a();
    }
}
