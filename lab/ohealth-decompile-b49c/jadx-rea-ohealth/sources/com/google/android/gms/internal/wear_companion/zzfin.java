package com.google.android.gms.internal.wear_companion;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
final class zzfin implements ServiceConnection {
    final /* synthetic */ zzfio zza;

    public zzfin(zzfio zzfioVar) {
        this.zza = zzfioVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzfio zzfioVar = this.zza;
        synchronized (zzfioVar) {
            OdsaLog.d("Connected to service");
            zzfioVar.zze = zzjsc.zzb(iBinder);
            zzfioVar.zzb.sendEmptyMessage(3);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzfio zzfioVar = this.zza;
        synchronized (zzfioVar) {
            OdsaLog.d("Disconnected from service");
            zzfioVar.zzl();
            zzfioVar.zze = null;
            zzfioVar.zzb.sendEmptyMessage(4);
        }
    }
}
