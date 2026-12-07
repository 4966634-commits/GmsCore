package com.oplus.aiunit.vision;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.internal.measurement.zzby;
import com.google.android.gms.internal.measurement.zzbz;

/* loaded from: classes3.dex */
public final class gqr implements ServiceConnection {
    public final String i;
    public final /* synthetic */ rpr j;

    public gqr(rpr rprVar, String str) {
        this.j = rprVar;
        this.i = str;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.j.a.zzj().G().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            zzbz zzbzVarZza = zzby.zza(iBinder);
            if (zzbzVarZza == null) {
                this.j.a.zzj().G().a("Install Referrer Service implementation was not found");
            } else {
                this.j.a.zzj().F().a("Install Referrer Service connected");
                this.j.a.zzl().y(new aqr(this, zzbzVarZza, this));
            }
        } catch (RuntimeException e) {
            this.j.a.zzj().G().b("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        this.j.a.zzj().F().a("Install Referrer Service disconnected");
    }
}
