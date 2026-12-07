package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class a extends zzdn.a {
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ zzdn q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(zzdn zzdnVar, String str, String str2, Object obj, boolean z) {
        super(zzdnVar);
        this.m = str;
        this.n = str2;
        this.o = obj;
        this.p = z;
        this.q = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(this.q.i)).setUserProperty(this.m, this.n, ObjectWrapper.wrap(this.o), this.p, this.i);
    }
}
