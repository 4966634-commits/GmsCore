package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzdn;
import com.oplus.aiunit.vision.ise;

/* loaded from: classes3.dex */
public final class w extends zzdn.a {
    public final /* synthetic */ Bundle m;
    public final /* synthetic */ Activity n;
    public final /* synthetic */ zzdn.b o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(zzdn.b bVar, Bundle bundle, Activity activity) {
        super(zzdn.this);
        this.m = bundle;
        this.n = activity;
        this.o = bVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdn.a
    public final void a() throws RemoteException {
        Bundle bundle;
        if (this.m != null) {
            bundle = new Bundle();
            if (this.m.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.m.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        ((zzdc) ise.l(zzdn.this.i)).onActivityCreated(ObjectWrapper.wrap(this.n), bundle, this.j);
    }
}
