package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.zzaf;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class los implements ServiceConnection, kvs {
    public final Map i;
    public int j;
    public boolean k;

    @Nullable
    public IBinder l;
    public final zks m;
    public ComponentName n;
    public final /* synthetic */ yts o;

    public los(yts ytsVar, zks zksVar) {
        Objects.requireNonNull(ytsVar);
        this.o = ytsVar;
        this.m = zksVar;
        this.i = new HashMap();
        this.j = 2;
    }

    public final void a(String str) {
        zks zksVar = this.m;
        yts ytsVar = this.o;
        ytsVar.k().removeMessages(1, zksVar);
        ytsVar.l().c(ytsVar.j(), this);
        this.k = false;
        this.j = 2;
    }

    public final void b(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.i.put(serviceConnection, serviceConnection2);
    }

    public final void c(ServiceConnection serviceConnection, String str) {
        this.i.remove(serviceConnection);
    }

    public final boolean d() {
        return this.k;
    }

    public final int e() {
        return this.j;
    }

    public final boolean f(ServiceConnection serviceConnection) {
        return this.i.containsKey(serviceConnection);
    }

    public final boolean g() {
        return this.i.isEmpty();
    }

    @Nullable
    public final IBinder h() {
        return this.l;
    }

    public final ComponentName i() {
        return this.n;
    }

    public final /* synthetic */ ConnectionResult j(String str, Executor executor) throws RemoteException {
        try {
            Intent intentA = ylq.a(this.o.j(), this.m);
            this.j = 3;
            StrictMode.VmPolicy vmPolicyA = g5r.a();
            try {
                yts ytsVar = this.o;
                vy3 vy3VarL = ytsVar.l();
                Context contextJ = ytsVar.j();
                zks zksVar = this.m;
                boolean zD = vy3VarL.d(contextJ, str, intentA, this, 4225, executor);
                this.k = zD;
                if (zD) {
                    ytsVar.k().sendMessageDelayed(ytsVar.k().obtainMessage(1, zksVar), ytsVar.m());
                    ConnectionResult connectionResult = ConnectionResult.RESULT_SUCCESS;
                    StrictMode.setVmPolicy(vmPolicyA);
                    return connectionResult;
                }
                this.j = 2;
                try {
                    ytsVar.l().c(ytsVar.j(), this);
                } catch (IllegalArgumentException unused) {
                }
                ConnectionResult connectionResult2 = new ConnectionResult(16);
                StrictMode.setVmPolicy(vmPolicyA);
                return connectionResult2;
            } catch (Throwable th) {
                StrictMode.setVmPolicy(vmPolicyA);
                throw th;
            }
        } catch (zzaf e) {
            return e.zza;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        yts ytsVar = this.o;
        synchronized (ytsVar.i()) {
            try {
                ytsVar.k().removeMessages(1, this.m);
                this.l = iBinder;
                this.n = componentName;
                Iterator it = this.i.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.j = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        yts ytsVar = this.o;
        synchronized (ytsVar.i()) {
            try {
                ytsVar.k().removeMessages(1, this.m);
                this.l = null;
                this.n = componentName;
                Iterator it = this.i.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.j = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
