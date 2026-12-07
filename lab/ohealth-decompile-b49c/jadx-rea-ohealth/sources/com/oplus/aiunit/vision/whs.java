package com.oplus.aiunit.vision;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.measurement.internal.zzhn;
import com.heytap.accessory.constant.Constants;
import com.oplus.aiunit.vision.lis;

/* loaded from: classes3.dex */
public final class whs<T extends Context & lis> {
    public final T a;

    public whs(T t) {
        ise.l(t);
        this.a = t;
    }

    @MainThread
    public final int a(final Intent intent, int i, final int i2) throws IllegalStateException {
        final nkr nkrVarZzj = bur.a(this.a, null, null).zzj();
        if (intent == null) {
            nkrVarZzj.G().a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        nkrVarZzj.F().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            f(new Runnable() { // from class: com.oplus.aiunit.vision.eis
                @Override // java.lang.Runnable
                public final void run() {
                    this.i.d(i2, nkrVarZzj, intent);
                }
            });
        }
        return 2;
    }

    @MainThread
    public final IBinder b(Intent intent) {
        if (intent == null) {
            j().B().a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzhn(com.google.android.gms.measurement.internal.n.e(this.a));
        }
        j().G().b("onBind received unknown action", action);
        return null;
    }

    @MainThread
    public final void c() {
        bur.a(this.a, null, null).zzj().F().a("Local AppMeasurementService is starting up");
    }

    public final /* synthetic */ void d(int i, nkr nkrVar, Intent intent) {
        if (this.a.zza(i)) {
            nkrVar.F().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            j().F().a("Completed wakeful intent.");
            this.a.a(intent);
        }
    }

    public final /* synthetic */ void e(nkr nkrVar, JobParameters jobParameters) {
        nkrVar.F().a("AppMeasurementJobService processed last upload request.");
        this.a.b(jobParameters, false);
    }

    public final void f(Runnable runnable) throws IllegalStateException {
        com.google.android.gms.measurement.internal.n nVarE = com.google.android.gms.measurement.internal.n.e(this.a);
        nVarE.zzl().y(new pis(this, nVarE, runnable));
    }

    @TargetApi(24)
    @MainThread
    public final boolean g(final JobParameters jobParameters) throws IllegalStateException {
        final nkr nkrVarZzj = bur.a(this.a, null, null).zzj();
        String string = jobParameters.getExtras().getString(Constants.EXTRA_INTENT_ACTION);
        nkrVarZzj.F().b("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        f(new Runnable() { // from class: com.oplus.aiunit.vision.jis
            @Override // java.lang.Runnable
            public final void run() {
                this.i.e(nkrVarZzj, jobParameters);
            }
        });
        return true;
    }

    @MainThread
    public final void h() {
        bur.a(this.a, null, null).zzj().F().a("Local AppMeasurementService is shutting down");
    }

    @MainThread
    public final void i(Intent intent) {
        if (intent == null) {
            j().B().a("onRebind called with null intent");
        } else {
            j().F().b("onRebind called. action", intent.getAction());
        }
    }

    public final nkr j() {
        return bur.a(this.a, null, null).zzj();
    }

    @MainThread
    public final boolean k(Intent intent) {
        if (intent == null) {
            j().B().a("onUnbind called with null intent");
            return true;
        }
        j().F().b("onUnbind called for intent. action", intent.getAction());
        return true;
    }
}
