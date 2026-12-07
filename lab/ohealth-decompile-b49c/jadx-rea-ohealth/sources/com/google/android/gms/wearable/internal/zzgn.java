package com.google.android.gms.wearable.internal;

import android.content.IntentFilter;
import android.os.RemoteException;
import com.google.android.gms.wearable.DataApi;
import com.oplus.aiunit.vision.ea1;
import com.oplus.aiunit.vision.twa;

/* loaded from: classes3.dex */
final class zzgn implements zzf {
    final /* synthetic */ IntentFilter[] zza;

    public zzgn(IntentFilter[] intentFilterArr) {
        this.zza = intentFilterArr;
    }

    @Override // com.google.android.gms.wearable.internal.zzf
    public final /* synthetic */ void zza(zzpx zzpxVar, ea1 ea1Var, Object obj, twa twaVar) throws RemoteException {
        zzpxVar.zzu(ea1Var, (DataApi.DataListener) obj, twaVar, this.zza);
    }
}
