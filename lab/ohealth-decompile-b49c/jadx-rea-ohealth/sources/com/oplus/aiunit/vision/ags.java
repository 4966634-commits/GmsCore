package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.a;
import com.google.android.gms.measurement.internal.zzfp;
import com.google.android.gms.measurement.internal.zzfr;

/* loaded from: classes3.dex */
public final class ags implements ServiceConnection, a.InterfaceC0201a, a.b {
    public volatile boolean i;
    public volatile rkr j;
    public final /* synthetic */ xcs k;

    public ags(xcs xcsVar) {
        this.k = xcsVar;
    }

    @WorkerThread
    public final void a() {
        this.k.i();
        Context contextZza = this.k.zza();
        synchronized (this) {
            try {
                if (this.i) {
                    this.k.zzj().F().a("Connection attempt already in progress");
                    return;
                }
                if (this.j != null && (this.j.isConnecting() || this.j.isConnected())) {
                    this.k.zzj().F().a("Already awaiting connection attempt");
                    return;
                }
                this.j = new rkr(contextZza, Looper.getMainLooper(), this, this);
                this.k.zzj().F().a("Connecting to remote service");
                this.i = true;
                ise.l(this.j);
                this.j.checkAvailabilityAndConnect();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @WorkerThread
    public final void b(Intent intent) {
        this.k.i();
        Context contextZza = this.k.zza();
        vy3 vy3VarB = vy3.b();
        synchronized (this) {
            try {
                if (this.i) {
                    this.k.zzj().F().a("Connection attempt already in progress");
                    return;
                }
                this.k.zzj().F().a("Using local app measurement service");
                this.i = true;
                vy3VarB.a(contextZza, intent, this.k.c, 129);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @WorkerThread
    public final void d() {
        if (this.j != null && (this.j.isConnected() || this.j.isConnecting())) {
            this.j.disconnect();
        }
        this.j = null;
    }

    @Override // com.google.android.gms.common.internal.a.InterfaceC0201a
    @MainThread
    public final void onConnected(Bundle bundle) {
        ise.e("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                ise.l(this.j);
                this.k.zzl().y(new mhs(this, this.j.getService()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.j = null;
                this.i = false;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.a.b
    @MainThread
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) throws IllegalStateException {
        ise.e("MeasurementServiceConnection.onConnectionFailed");
        nkr nkrVarZ = this.k.a.z();
        if (nkrVarZ != null) {
            nkrVarZ.G().b("Service connection failed", connectionResult);
        }
        synchronized (this) {
            this.i = false;
            this.j = null;
        }
        this.k.zzl().y(new ths(this));
    }

    @Override // com.google.android.gms.common.internal.a.InterfaceC0201a
    @MainThread
    public final void onConnectionSuspended(int i) throws IllegalStateException {
        ise.e("MeasurementServiceConnection.onConnectionSuspended");
        this.k.zzj().A().a("Service connection suspended");
        this.k.zzl().y(new ihs(this));
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ise.e("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.i = false;
                this.k.zzj().B().a("Service connected with null binder");
                return;
            }
            zzfp zzfrVar = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    zzfrVar = iInterfaceQueryLocalInterface instanceof zzfp ? (zzfp) iInterfaceQueryLocalInterface : new zzfr(iBinder);
                    this.k.zzj().F().a("Bound to IMeasurementService interface");
                } else {
                    this.k.zzj().B().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.k.zzj().B().a("Service connect failed to get IMeasurementService");
            }
            if (zzfrVar == null) {
                this.i = false;
                try {
                    vy3.b().c(this.k.zza(), this.k.c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.k.zzl().y(new mgs(this, zzfrVar));
            }
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) throws IllegalStateException {
        ise.e("MeasurementServiceConnection.onServiceDisconnected");
        this.k.zzj().A().a("Service disconnected");
        this.k.zzl().y(new igs(this, componentName));
    }
}
