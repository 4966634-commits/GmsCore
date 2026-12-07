package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate;
import com.google.android.gms.maps.internal.zzbs;
import com.oplus.aiunit.vision.ogd;

/* loaded from: classes3.dex */
final class zzar extends zzbs {
    final /* synthetic */ ogd zza;

    public zzar(h hVar, ogd ogdVar) {
        this.zza = ogdVar;
    }

    @Override // com.google.android.gms.maps.internal.zzbt
    public final void zzb(IStreetViewPanoramaDelegate iStreetViewPanoramaDelegate) throws RemoteException {
        this.zza.a(new d(iStreetViewPanoramaDelegate));
    }
}
