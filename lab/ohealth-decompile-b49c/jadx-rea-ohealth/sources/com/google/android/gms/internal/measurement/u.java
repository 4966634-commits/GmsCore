package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class u extends zzdn.a {
    public final /* synthetic */ zzdn.zzd m;
    public final /* synthetic */ zzdn n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(zzdn zzdnVar, zzdn.zzd zzdVar) {
        super(zzdnVar);
        this.m = zzdVar;
        this.n = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(this.n.i)).unregisterOnMeasurementEventListener(this.m);
    }
}
