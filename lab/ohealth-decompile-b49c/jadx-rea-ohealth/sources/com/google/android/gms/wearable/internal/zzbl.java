package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.RemoteException;
import com.google.android.gms.wearable.ChannelApi;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzbl implements zzf {
    final /* synthetic */ IntentFilter[] zza;

    public zzbl(IntentFilter[] intentFilterArr) {
        this.zza = intentFilterArr;
    }

    @Override // com.google.android.gms.wearable.internal.zzf
    public final /* synthetic */ void zza(zzpx zzpxVar, ea1 ea1Var, Object obj, twa twaVar) throws RemoteException {
        zzpxVar.zzA(ea1Var, (ChannelApi.ChannelListener) obj, twaVar, null, this.zza);
    }
}
