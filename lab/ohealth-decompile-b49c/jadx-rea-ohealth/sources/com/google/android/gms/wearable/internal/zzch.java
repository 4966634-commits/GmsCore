package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.RemoteException;
import com.google.android.gms.wearable.ChannelApi;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzch implements zzf {
    final /* synthetic */ String zza;
    final /* synthetic */ IntentFilter[] zzb;

    public zzch(String str, IntentFilter[] intentFilterArr) {
        this.zza = str;
        this.zzb = intentFilterArr;
    }

    @Override // com.google.android.gms.wearable.internal.zzf
    public final /* bridge */ /* synthetic */ void zza(zzpx zzpxVar, ea1 ea1Var, Object obj, twa twaVar) throws RemoteException {
        zzpxVar.zzA(ea1Var, (ChannelApi.ChannelListener) obj, twaVar, this.zza, this.zzb);
    }
}
