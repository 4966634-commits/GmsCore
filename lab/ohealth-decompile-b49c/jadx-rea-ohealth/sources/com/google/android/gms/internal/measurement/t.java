package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class t extends zzdn.a {
    public final /* synthetic */ Long m;
    public final /* synthetic */ String n;
    public final /* synthetic */ String o;
    public final /* synthetic */ Bundle p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ zzdn s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(zzdn zzdnVar, Long l, String str, String str2, Bundle bundle, boolean z, boolean z2) {
        super(zzdnVar);
        this.m = l;
        this.n = str;
        this.o = str2;
        this.p = bundle;
        this.q = z;
        this.r = z2;
        this.s = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        Long l = this.m;
        ((zzdc) ise.l(this.s.i)).logEvent(this.n, this.o, this.p, this.q, this.r, l == null ? this.i : l.longValue());
    }
}
