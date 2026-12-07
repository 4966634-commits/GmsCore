package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class e extends zzdn.a {
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;
    public final /* synthetic */ zzda o;
    public final /* synthetic */ zzdn p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(zzdn zzdnVar, String str, String str2, zzda zzdaVar) {
        super(zzdnVar);
        this.m = str;
        this.n = str2;
        this.o = zzdaVar;
        this.p = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(this.p.i)).getConditionalUserProperties(this.m, this.n, this.o);
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void b() {
        this.o.zza((Bundle) null);
    }
}
