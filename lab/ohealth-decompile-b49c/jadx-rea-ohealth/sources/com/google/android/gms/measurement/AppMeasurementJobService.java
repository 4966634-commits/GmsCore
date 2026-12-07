package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.lis;
import com.oplus.aiunit.vision.whs;

@TargetApi(24)
/* loaded from: classes3.dex */
public final class AppMeasurementJobService extends JobService implements lis {
    public whs<AppMeasurementJobService> i;

    @Override // com.oplus.aiunit.vision.lis
    public final void a(@NonNull Intent intent) {
    }

    @Override // com.oplus.aiunit.vision.lis
    @TargetApi(24)
    public final void b(@NonNull JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }

    public final whs<AppMeasurementJobService> c() {
        if (this.i == null) {
            this.i = new whs<>(this);
        }
        return this.i;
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

    @Override // android.app.job.JobService
    public final boolean onStartJob(@NonNull JobParameters jobParameters) {
        return c().g(jobParameters);
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(@NonNull JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    @MainThread
    public final boolean onUnbind(@NonNull Intent intent) {
        return c().k(intent);
    }

    @Override // com.oplus.aiunit.vision.lis
    public final boolean zza(int i) {
        throw new UnsupportedOperationException();
    }
}
