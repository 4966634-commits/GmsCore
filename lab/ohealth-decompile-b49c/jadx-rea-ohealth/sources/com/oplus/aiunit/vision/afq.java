package com.oplus.aiunit.vision;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public final class afq extends gdq {
    public final okm b;
    public final nlm c;
    public final e7l d;

    public afq(int i, okm okmVar, nlm nlmVar, e7l e7lVar) {
        super(i);
        this.c = nlmVar;
        this.b = okmVar;
        this.d = e7lVar;
        if (i == 2 && okmVar.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final void a(@NonNull Status status) {
        this.c.d(this.d.a(status));
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final void b(@NonNull Exception exc) {
        this.c.d(exc);
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final void c(@NonNull ybq ybqVar, boolean z) {
        ybqVar.b(this.c, z);
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final void d(vcq vcqVar) throws DeadObjectException {
        try {
            this.b.b(vcqVar.t(), this.c);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(gfq.e(e2));
        } catch (RuntimeException e3) {
            this.c.d(e3);
        }
    }

    @Override // com.oplus.aiunit.vision.gdq
    @Nullable
    public final Feature[] f(vcq vcqVar) {
        return this.b.d();
    }

    @Override // com.oplus.aiunit.vision.gdq
    public final boolean g(vcq vcqVar) {
        return this.b.c();
    }
}
