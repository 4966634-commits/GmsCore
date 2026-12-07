package com.google.android.gms.internal.wear_companion;

import android.net.ConnectivityManager;
import android.net.Network;
import com.google.android.libraries.wear.companion.odsa.log.OdsaLog;

/* loaded from: classes3.dex */
final class zzfff extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ int zza;
    final /* synthetic */ zzffh zzb;

    public zzfff(zzffh zzffhVar, int i) {
        this.zzb = zzffhVar;
        this.zza = i;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        zzffh zzffhVar = this.zzb;
        zzffhVar.zzh.zza();
        zzffhVar.zzi(network);
        zzffhVar.zzg.sendEmptyMessage(this.zza);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        OdsaLog.d("Network lost");
        this.zzb.zzh.zza();
        super.onLost(network);
    }
}
