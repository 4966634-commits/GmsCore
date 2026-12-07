package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import androidx.annotation.BinderThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.google.android.gms.common.internal.zav;
import com.google.android.gms.signin.internal.zac;
import com.google.android.gms.signin.internal.zak;
import com.oplus.aiunit.vision.eeq;
import com.oplus.aiunit.vision.ise;
import com.oplus.aiunit.vision.m93;
import com.oplus.aiunit.vision.seq;
import com.oplus.aiunit.vision.xdq;
import com.oplus.aiunit.vision.ydq;
import com.oplus.aiunit.vision.zdq;
import java.util.Set;

/* loaded from: classes3.dex */
public final class zacm extends zac implements c.a, c.b {
    private static final a.AbstractC0197a zaa = eeq.c;
    private final Context zab;
    private final Handler zac;
    private final a.AbstractC0197a zad;
    private final Set zae;
    private final m93 zaf;
    private seq zag;
    private zdq zah;

    @WorkerThread
    public zacm(Context context, Handler handler, @NonNull m93 m93Var) {
        a.AbstractC0197a abstractC0197a = zaa;
        this.zab = context;
        this.zac = handler;
        this.zaf = (m93) ise.m(m93Var, "ClientSettings must not be null");
        this.zae = m93Var.g();
        this.zad = abstractC0197a;
    }

    @Override // com.oplus.aiunit.vision.kx3
    @WorkerThread
    public final void onConnected(@Nullable Bundle bundle) {
        this.zag.b(this);
    }

    @Override // com.oplus.aiunit.vision.mfd
    @WorkerThread
    public final void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        this.zah.c(connectionResult);
    }

    @Override // com.oplus.aiunit.vision.kx3
    @WorkerThread
    public final void onConnectionSuspended(int i) {
        this.zah.zab(i);
    }

    @Override // com.google.android.gms.signin.internal.zac, com.google.android.gms.signin.internal.zae
    @BinderThread
    public final void zab(zak zakVar) {
        this.zac.post(new ydq(this, zakVar));
    }

    @WorkerThread
    public final void zac(zdq zdqVar) {
        seq seqVar = this.zag;
        if (seqVar != null) {
            seqVar.disconnect();
        }
        m93 m93Var = this.zaf;
        m93Var.k(Integer.valueOf(System.identityHashCode(this)));
        a.AbstractC0197a abstractC0197a = this.zad;
        Context context = this.zab;
        Handler handler = this.zac;
        this.zag = (seq) abstractC0197a.buildClient(context, handler.getLooper(), m93Var, (m93) m93Var.i(), (c.a) this, (c.b) this);
        this.zah = zdqVar;
        Set set = this.zae;
        if (set == null || set.isEmpty()) {
            handler.post(new xdq(this));
        } else {
            this.zag.a();
        }
    }

    public final void zad() {
        seq seqVar = this.zag;
        if (seqVar != null) {
            seqVar.disconnect();
        }
    }

    public final /* synthetic */ void zae(zak zakVar) {
        ConnectionResult connectionResultZaa = zakVar.zaa();
        if (connectionResultZaa.isSuccess()) {
            zav zavVar = (zav) ise.l(zakVar.zab());
            ConnectionResult connectionResultZab = zavVar.zab();
            if (!connectionResultZab.isSuccess()) {
                String strValueOf = String.valueOf(connectionResultZab);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                this.zah.c(connectionResultZab);
                this.zag.disconnect();
                return;
            }
            this.zah.b(zavVar.zaa(), this.zae);
        } else {
            this.zah.c(connectionResultZaa);
        }
        this.zag.disconnect();
    }

    public final /* synthetic */ zdq zaf() {
        return this.zah;
    }
}
