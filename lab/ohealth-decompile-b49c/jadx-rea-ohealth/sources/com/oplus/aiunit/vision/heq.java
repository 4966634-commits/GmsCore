package com.oplus.aiunit.vision;

import android.os.DeadObjectException;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* loaded from: classes3.dex */
public abstract class heq extends gdq {
    public final nlm b;

    public heq(int i, nlm nlmVar) {
        super(i);
        this.b = nlmVar;
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final void a(@NonNull Status status) {
        this.b.d(new ApiException(status));
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final void b(@NonNull Exception exc) {
        this.b.d(exc);
    }

    @Override // com.oplus.aiunit.vision.gfq
    public final void d(vcq vcqVar) throws DeadObjectException {
        try {
            h(vcqVar);
        } catch (DeadObjectException e) {
            a(gfq.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(gfq.e(e2));
        } catch (RuntimeException e3) {
            this.b.d(e3);
        }
    }

    public abstract void h(vcq vcqVar) throws RemoteException;
}
