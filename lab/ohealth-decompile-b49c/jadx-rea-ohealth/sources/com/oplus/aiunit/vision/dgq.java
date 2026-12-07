package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.ConnectionResult;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public abstract class dgq extends sta implements DialogInterface.OnCancelListener {
    public volatile boolean j;
    public final AtomicReference k;
    public final Handler l;
    public final com.google.android.gms.common.a m;

    @VisibleForTesting
    public dgq(vta vtaVar, com.google.android.gms.common.a aVar) {
        super(vtaVar);
        this.k = new AtomicReference(null);
        this.l = new xfq(Looper.getMainLooper());
        this.m = aVar;
    }

    public static final int n(@Nullable pfq pfqVar) {
        if (pfqVar == null) {
            return -1;
        }
        return pfqVar.a();
    }

    @Override // com.oplus.aiunit.vision.sta
    public final void e(int i, int i2, @Nullable Intent intent) {
        pfq pfqVar = (pfq) this.k.get();
        if (i != 1) {
            if (i == 2) {
                int iG = this.m.g(b());
                if (iG == 0) {
                    r();
                    return;
                } else {
                    if (pfqVar == null) {
                        return;
                    }
                    if (pfqVar.b().getErrorCode() == 18 && iG == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            r();
            return;
        } else if (i2 == 0) {
            if (pfqVar != null) {
                s(new ConnectionResult(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, pfqVar.b().toString()), n(pfqVar));
                return;
            }
            return;
        }
        if (pfqVar != null) {
            s(pfqVar.b(), pfqVar.a());
        }
    }

    @Override // com.oplus.aiunit.vision.sta
    public final void f(@Nullable Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.k.set(bundle.getBoolean("resolving_error", false) ? new pfq(new ConnectionResult(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.oplus.aiunit.vision.sta
    public final void i(Bundle bundle) {
        super.i(bundle);
        pfq pfqVar = (pfq) this.k.get();
        if (pfqVar == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", pfqVar.a());
        bundle.putInt("failed_status", pfqVar.b().getErrorCode());
        bundle.putParcelable("failed_resolution", pfqVar.b().getResolution());
    }

    @Override // com.oplus.aiunit.vision.sta
    public void j() {
        super.j();
        this.j = true;
    }

    @Override // com.oplus.aiunit.vision.sta
    public void k() {
        super.k();
        this.j = false;
    }

    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void r() {
        this.k.set(null);
        p();
    }

    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void s(ConnectionResult connectionResult, int i) {
        this.k.set(null);
        o(connectionResult, i);
    }

    public abstract void o(ConnectionResult connectionResult, int i);

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        s(new ConnectionResult(13, null), n((pfq) this.k.get()));
    }

    public abstract void p();

    public final void q(ConnectionResult connectionResult, int i) {
        pfq pfqVar = new pfq(connectionResult, i);
        if (qxe.a(this.k, null, pfqVar)) {
            this.l.post(new yfq(this, pfqVar));
        }
    }
}
