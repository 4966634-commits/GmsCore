package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.oplus.aiunit.vision.lis;
import com.oplus.aiunit.vision.whs;

/* loaded from: classes3.dex */
public final class AppMeasurementService extends Service implements lis {
    public whs<AppMeasurementService> i;

    private final whs<AppMeasurementService> c() {
        if (this.i == null) {
            this.i = new whs<>(this);
        }
        return this.i;
    }

    @Override // com.oplus.aiunit.vision.lis
    public final void a(@NonNull Intent intent) {
        WakefulBroadcastReceiver.completeWakefulIntent(intent);
    }

    @Override // com.oplus.aiunit.vision.lis
    public final void b(@NonNull JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // android.app.Service
    @Nullable
    @MainThread
    public final IBinder onBind(@NonNull Intent intent) {
        return c().b(intent);
    }

    @Override // android.app.Service
    @MainThread
    public final void onCreate() {
        super.onCreate();
        c().c();
    }

    @Override // android.app.Service
    @MainThread
    public final void onDestroy() {
        c().h();
        super.onDestroy();
    }

    @Override // android.app.Service
    @MainThread
    public final void onRebind(@NonNull Intent intent) {
        c().i(intent);
    }

    @Override // android.app.Service
    @MainThread
    public final int onStartCommand(@NonNull Intent intent, int i, int i2) {
        return c().a(intent, i, i2);
    }

    @Override // android.app.Service
    @MainThread
    public final boolean onUnbind(@NonNull Intent intent) {
        return c().k(intent);
    }

    @Override // com.oplus.aiunit.vision.lis
    public final boolean zza(int i) {
        return stopSelfResult(i);
    }
}
