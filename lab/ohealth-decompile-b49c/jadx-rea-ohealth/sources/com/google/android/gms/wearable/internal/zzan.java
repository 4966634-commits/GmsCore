package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.RemoteException;
import com.google.android.gms.wearable.CapabilityApi;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzan implements zzf {
    final /* synthetic */ IntentFilter[] zza;

    public zzan(IntentFilter[] intentFilterArr) {
        this.zza = intentFilterArr;
    }

    @Override // com.google.android.gms.wearable.internal.zzf
    public final /* synthetic */ void zza(zzpx zzpxVar, ea1 ea1Var, Object obj, twa twaVar) throws RemoteException {
        zzpxVar.zzz(ea1Var, (CapabilityApi.CapabilityListener) obj, twaVar, this.zza);
    }
}
