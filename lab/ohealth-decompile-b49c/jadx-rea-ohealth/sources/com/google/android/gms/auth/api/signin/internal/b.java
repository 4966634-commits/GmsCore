package com.google.android.gms.auth.api.signin.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import com.oplus.aiunit.vision.hls;
import com.oplus.aiunit.vision.ngr;
import com.oplus.aiunit.vision.p2h;

/* loaded from: classes3.dex */
public final class b extends hls<Status> {
    public b(c cVar) {
        super(cVar);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ p2h createFailedResult(Status status) {
        return status;
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final /* synthetic */ void doExecute(a.b bVar) throws RemoteException {
        ngr ngrVar = (ngr) bVar;
        ((zzt) ngrVar.getService()).zze(new zzo(this), ngrVar.c());
    }
}
