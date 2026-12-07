package com.oplus.aiunit.vision;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class xcq implements Runnable {
    public final /* synthetic */ ConnectionResult i;
    public final /* synthetic */ ycq j;

    public xcq(ycq ycqVar, ConnectionResult connectionResult) {
        this.i = connectionResult;
        Objects.requireNonNull(ycqVar);
        this.j = ycqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ycq ycqVar = this.j;
        vcq vcqVar = (vcq) ycqVar.f.d().get(ycqVar.f());
        if (vcqVar == null) {
            return;
        }
        if (!this.i.isSuccess()) {
            vcqVar.q(this.i, null);
            return;
        }
        ycqVar.g(true);
        if (ycqVar.e().requiresSignIn()) {
            ycqVar.d();
            return;
        }
        try {
            ycqVar.e().getRemoteService(null, ycqVar.e().getScopesForConnectionlessNonSignIn());
        } catch (SecurityException e) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
            this.j.e().disconnect("Failed to get service from broker.");
            vcqVar.q(new ConnectionResult(10), null);
        }
    }
}
