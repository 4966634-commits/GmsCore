package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class k extends zzdn.a {
    public final /* synthetic */ zzda m;
    public final /* synthetic */ zzdn n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(zzdn zzdnVar, zzda zzdaVar) {
        super(zzdnVar);
        this.m = zzdaVar;
        this.n = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(this.n.i)).getCachedAppInstanceId(this.m);
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void b() {
        this.m.zza((Bundle) null);
    }
}
