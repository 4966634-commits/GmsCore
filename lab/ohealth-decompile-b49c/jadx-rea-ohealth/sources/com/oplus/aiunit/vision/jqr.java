package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;

/* loaded from: classes3.dex */
public final class jqr {
    public final a a;

    public interface a {
        void a(Context context, Intent intent);
    }

    public jqr(a aVar) {
        ise.l(aVar);
        this.a = aVar;
    }

    @MainThread
    public final void a(Context context, Intent intent) {
        nkr nkrVarZzj = bur.a(context, null, null).zzj();
        if (intent == null) {
            nkrVarZzj.G().a("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        nkrVarZzj.F().b("Local receiver got", action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                nkrVarZzj.G().a("Install Referrer Broadcasts are deprecated");
            }
        } else {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            nkrVarZzj.F().a("Starting wakeful intent.");
            this.a.a(context, className);
        }
    }
}
