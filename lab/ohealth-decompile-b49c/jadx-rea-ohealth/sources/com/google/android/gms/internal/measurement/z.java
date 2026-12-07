package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class z extends zzdn.a {
    public final /* synthetic */ Activity m;
    public final /* synthetic */ zzda n;
    public final /* synthetic */ zzdn.b o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(zzdn.b bVar, Activity activity, zzda zzdaVar) {
        super(zzdn.this);
        this.m = activity;
        this.n = zzdaVar;
        this.o = bVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(zzdn.this.i)).onActivitySaveInstanceState(ObjectWrapper.wrap(this.m), this.n, this.j);
    }
}
