package com.google.android.gms.common.internal.service;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.oplus.aiunit.vision.ea1;

/* loaded from: classes3.dex */
final class zad extends zaa {
    private final ea1 zaa;

    public zad(ea1 ea1Var) {
        this.zaa = ea1Var;
    }

    @Override // com.google.android.gms.common.internal.service.zaa, com.google.android.gms.common.internal.service.zak
    public final void zab(int i) throws RemoteException {
        this.zaa.setResult(new Status(i));
    }
}
