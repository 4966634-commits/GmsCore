package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class o extends zzdn.a {
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ zzda p;
    public final /* synthetic */ zzdn q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(zzdn zzdnVar, String str, String str2, boolean z, zzda zzdaVar) {
        super(zzdnVar);
        this.m = str;
        this.n = str2;
        this.o = z;
        this.p = zzdaVar;
        this.q = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(this.q.i)).getUserProperties(this.m, this.n, this.o, this.p);
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void b() {
        this.p.zza((Bundle) null);
    }
}
