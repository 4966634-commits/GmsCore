package com.google.android.gms.wearable.internal;

import android.annotation.SuppressLint;
import android.util.Log;
import com.google.android.gms.wearable.ConnectionInfo;
import com.google.android.gms.wearable.ConnectionManager;

/* loaded from: classes3.dex */
final class zzfc extends zzjz {
    private final ConnectionManager.ConnectionCallback zza;

    public zzfc(ConnectionManager.ConnectionCallback connectionCallback) {
        this.zza = connectionCallback;
    }

    @Override // com.google.android.gms.wearable.internal.zzka
    @SuppressLint({"LogConditional"})
    public final void zzb(zzey zzeyVar) {
        Log.d("ConnectionManager", "onConnectionUpdate: ".concat(String.valueOf(zzeyVar)));
        int iZzc = zzeyVar.zzc();
        if (iZzc == 1) {
            ConnectionManager.ConnectionCallback connectionCallback = this.zza;
            com.google.android.gms.wearable.zzn zznVarZzc = ConnectionInfo.zzc();
            zznVarZzc.zzb(zzeyVar.zza());
            zznVarZzc.zza(zzeyVar.zzb());
            connectionCallback.onAvailable(zznVarZzc.zzc());
            return;
        }
        if (iZzc == 2) {
            this.zza.onUnavailable();
            return;
        }
        if (iZzc != 3) {
            int iZzc2 = zzeyVar.zzc();
            StringBuilder sb = new StringBuilder(String.valueOf(iZzc2).length() + 46);
            sb.append("onConnectionUpdate: unknown connection state: ");
            sb.append(iZzc2);
            Log.e("ConnectionManager", sb.toString());
            return;
        }
        ConnectionManager.ConnectionCallback connectionCallback2 = this.zza;
        com.google.android.gms.wearable.zzn zznVarZzc2 = ConnectionInfo.zzc();
        zznVarZzc2.zzb(zzeyVar.zza());
        zznVarZzc2.zza(zzeyVar.zzb());
        connectionCallback2.onLost(zznVarZzc2.zzc());
    }
}
