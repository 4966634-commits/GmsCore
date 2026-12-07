package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class g extends zzdn.a {
    public final /* synthetic */ String m;
    public final /* synthetic */ zzdn n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(zzdn zzdnVar, String str) {
        super(zzdnVar);
        this.m = str;
        this.n = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(this.n.i)).beginAdUnitExposure(this.m, this.j);
    }
}
