package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IGoogleMapDelegate;
import com.google.android.gms.maps.internal.zzas;
import com.oplus.aiunit.vision.yfd;

/* loaded from: classes3.dex */
final class zzau extends zzas {
    final /* synthetic */ yfd zza;

    public zzau(i iVar, yfd yfdVar) {
        this.zza = yfdVar;
    }

    @Override // com.google.android.gms.maps.internal.zzat
    public final void zzb(IGoogleMapDelegate iGoogleMapDelegate) throws RemoteException {
        this.zza.b(new a(iGoogleMapDelegate));
    }
}
