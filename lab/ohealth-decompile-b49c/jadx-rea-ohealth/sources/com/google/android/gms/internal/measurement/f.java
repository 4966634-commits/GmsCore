package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class f extends zzdn.a {
    public final /* synthetic */ Activity m;
    public final /* synthetic */ String n;
    public final /* synthetic */ String o;
    public final /* synthetic */ zzdn p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(zzdn zzdnVar, Activity activity, String str, String str2) {
        super(zzdnVar);
        this.m = activity;
        this.n = str;
        this.o = str2;
        this.p = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(this.p.i)).setCurrentScreen(ObjectWrapper.wrap(this.m), this.n, this.o, this.i);
    }
}
