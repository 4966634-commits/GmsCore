package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.bur;
import com.oplus.aiunit.vision.cuq;
import com.oplus.aiunit.vision.srs;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class zzo extends BroadcastReceiver {
    public final bur a;

    public zzo(bur burVar) {
        this.a = burVar;
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public final void onReceive(Context context, Intent intent) throws IllegalStateException {
        if (intent == null) {
            this.a.zzj().G().a("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            this.a.zzj().G().a("App receiver called with null action");
            return;
        }
        if (!action.equals("com.google.android.gms.measurement.TRIGGERS_AVAILABLE")) {
            this.a.zzj().G().a("App receiver called with unknown action");
            return;
        }
        final bur burVar = this.a;
        if (srs.a() && burVar.u().A(null, cuq.D0)) {
            burVar.zzj().F().a("App receiver notified triggers are available");
            burVar.zzl().y(new Runnable() { // from class: com.oplus.aiunit.vision.nts
                @Override // java.lang.Runnable
                public final void run() {
                    bur burVar2 = burVar;
                    if (!burVar2.G().S0()) {
                        burVar2.zzj().G().a("registerTrigger called but app not eligible");
                        return;
                    }
                    final com.google.android.gms.measurement.internal.h hVarC = burVar2.C();
                    Objects.requireNonNull(hVarC);
                    new Thread(new Runnable() { // from class: com.oplus.aiunit.vision.rvs
                        @Override // java.lang.Runnable
                        public final void run() throws IllegalStateException {
                            hVarC.x0();
                        }
                    }).start();
                }
            });
        }
    }
}
