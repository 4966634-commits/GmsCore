package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class d extends zzdn.a {
    public final /* synthetic */ Bundle m;
    public final /* synthetic */ zzdn n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(zzdn zzdnVar, Bundle bundle) {
        super(zzdnVar);
        this.m = bundle;
        this.n = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(this.n.i)).setConditionalUserProperty(this.m, this.i);
    }
}
