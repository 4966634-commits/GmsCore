package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.PendingIntent;
import androidx.annotation.MainThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class yfq implements Runnable {
    public final pfq i;
    public final /* synthetic */ dgq j;

    public yfq(dgq dgqVar, pfq pfqVar) {
        Objects.requireNonNull(dgqVar);
        this.j = dgqVar;
        this.i = pfqVar;
    }

    @Override // java.lang.Runnable
    @MainThread
    public final void run() {
        dgq dgqVar = this.j;
        if (dgqVar.j) {
            pfq pfqVar = this.i;
            ConnectionResult connectionResultB = pfqVar.b();
            if (connectionResultB.hasResolution()) {
                dgqVar.i.startActivityForResult(GoogleApiActivity.a(dgqVar.b(), (PendingIntent) ise.l(connectionResultB.getResolution()), pfqVar.a(), false), 1);
                return;
            }
            Activity activityB = dgqVar.b();
            int errorCode = connectionResultB.getErrorCode();
            com.google.android.gms.common.a aVar = dgqVar.m;
            if (aVar.b(activityB, errorCode, null) != null) {
                aVar.q(dgqVar.b(), dgqVar.i, connectionResultB.getErrorCode(), 2, dgqVar);
            } else if (connectionResultB.getErrorCode() != 18) {
                dgqVar.s(connectionResultB, pfqVar.a());
            } else {
                aVar.u(dgqVar.b().getApplicationContext(), new tfq(this, aVar.t(dgqVar.b(), dgqVar)));
            }
        }
    }
}
