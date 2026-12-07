package com.oplus.aiunit.vision;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes3.dex */
public final class vjs {
    public final /* synthetic */ wis a;

    public vjs(wis wisVar) {
        this.a = wisVar;
    }

    @WorkerThread
    public final void a() {
        this.a.i();
        if (this.a.e().u(this.a.zzb().currentTimeMillis())) {
            this.a.e().n.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.a.zzj().F().a("Detected application was in foreground");
                c(this.a.zzb().currentTimeMillis(), false);
            }
        }
    }

    @WorkerThread
    public final void b(long j, boolean z) {
        this.a.i();
        this.a.B();
        if (this.a.e().u(j)) {
            this.a.e().n.a(true);
            this.a.k().D();
        }
        this.a.e().r.b(j);
        if (this.a.e().n.b()) {
            c(j, z);
        }
    }

    @VisibleForTesting
    @WorkerThread
    public final void c(long j, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        this.a.i();
        if (this.a.a.k()) {
            this.a.e().r.b(j);
            this.a.zzj().F().b("Session started, time", Long.valueOf(this.a.zzb().elapsedRealtime()));
            long j2 = j / 1000;
            this.a.m().e0("auto", "_sid", Long.valueOf(j2), j);
            this.a.e().s.b(j2);
            this.a.e().n.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j2);
            this.a.m().Y("auto", "_s", j, bundle);
            String strA = this.a.e().x.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strA);
            this.a.m().Y("auto", "_ssr", j, bundle2);
        }
    }
}
