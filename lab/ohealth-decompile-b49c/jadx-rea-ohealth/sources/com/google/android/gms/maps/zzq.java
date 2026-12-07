package com.google.android.gms.maps;

import android.graphics.Bitmap;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.a;
import com.google.android.gms.maps.internal.zzbv;

/* loaded from: classes3.dex */
final class zzq extends zzbv {
    final /* synthetic */ a.z zza;

    public zzq(a aVar, a.z zVar) {
        this.zza = zVar;
    }

    @Override // com.google.android.gms.maps.internal.zzbw
    public final void zzb(Bitmap bitmap) throws RemoteException {
        this.zza.a(bitmap);
    }

    @Override // com.google.android.gms.maps.internal.zzbw
    public final void zzc(IObjectWrapper iObjectWrapper) throws RemoteException {
        this.zza.a((Bitmap) ObjectWrapper.unwrap(iObjectWrapper));
    }
}
