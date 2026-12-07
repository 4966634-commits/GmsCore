package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class p extends zzdn.a {
    public final /* synthetic */ String m;
    public final /* synthetic */ zzda n;
    public final /* synthetic */ zzdn o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(zzdn zzdnVar, String str, zzda zzdaVar) {
        super(zzdnVar);
        this.m = str;
        this.n = zzdaVar;
        this.o = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(this.o.i)).getMaxUserProperties(this.m, this.n);
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void b() {
        this.n.zza((Bundle) null);
    }
}
