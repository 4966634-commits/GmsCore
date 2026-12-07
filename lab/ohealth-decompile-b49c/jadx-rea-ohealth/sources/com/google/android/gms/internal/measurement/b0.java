package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class b0 extends zzdn.a {
    public final /* synthetic */ Activity m;
    public final /* synthetic */ zzdn.b n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(zzdn.b bVar, Activity activity) {
        super(zzdn.this);
        this.m = activity;
        this.n = bVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(zzdn.this.i)).onActivityDestroyed(ObjectWrapper.wrap(this.m), this.j);
    }
}
