package com.oplus.aiunit.vision;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;

/* loaded from: classes3.dex */
public class pnr extends BroadcastReceiver {
    public final com.google.android.gms.measurement.internal.n a;
    public boolean b;
    public boolean c;

    public pnr(com.google.android.gms.measurement.internal.n nVar) {
        ise.l(nVar);
        this.a = nVar;
    }

    @WorkerThread
    public final void b() {
        this.a.q0();
        this.a.zzl().i();
        if (this.b) {
            return;
        }
        this.a.zza().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.c = this.a.g0().v();
        this.a.zzj().F().b("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.c));
        this.b = true;
    }

    @WorkerThread
    public final void c() {
        this.a.q0();
        this.a.zzl().i();
        this.a.zzl().i();
        if (this.b) {
            this.a.zzj().F().a("Unregistering connectivity change receiver");
            this.b = false;
            this.c = false;
            try {
                this.a.zza().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.a.zzj().B().b("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public void onReceive(Context context, Intent intent) throws IllegalStateException {
        this.a.q0();
        String action = intent.getAction();
        this.a.zzj().F().b("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            this.a.zzj().G().b("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zV = this.a.g0().v();
        if (this.c != zV) {
            this.c = zV;
            this.a.zzl().y(new gor(this, zV));
        }
    }
}
