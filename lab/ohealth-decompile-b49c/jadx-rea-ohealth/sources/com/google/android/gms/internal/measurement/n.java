package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class n extends zzdn.a {
    public final /* synthetic */ String n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ zzdn r;
    public final /* synthetic */ int m = 5;
    public final /* synthetic */ Object p = null;
    public final /* synthetic */ Object q = null;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(zzdn zzdnVar, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(false);
        this.n = str;
        this.o = obj;
        this.r = zzdnVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        ((zzdc) ise.l(this.r.i)).logHealthData(this.m, this.n, ObjectWrapper.wrap(this.o), ObjectWrapper.wrap(null), ObjectWrapper.wrap(null));
    }
}
